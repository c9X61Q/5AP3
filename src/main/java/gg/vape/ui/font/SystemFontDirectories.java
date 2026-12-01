package gg.vape.ui.font;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * The product layer only knew how to enumerate Windows font directories.
 * Under Fabric on Linux/macOS those paths do not exist, so font discovery
 * yielded an empty string list and every glyph rasteriser was handed a
 * zero-length TTF buffer. This collects the real per-OS font locations and
 * falls back to the font files shipped inside the mod jar.
 */
public final class SystemFontDirectories {
    private static volatile boolean collected;

    private SystemFontDirectories() {
    }

    public static void ensureCollected() {
        if (collected) {
            return;
        }
        synchronized (SystemFontDirectories.class) {
            if (collected) {
                return;
            }
            collected = true;
            FontManager.y.clear();
            FontManager.y.addAll(discover());
        }
    }

    private static List<String> discover() {
        Set<String> found = new LinkedHashSet<>();
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (os.contains("win")) {
            addDirectory(found, System.getenv("LOCALAPPDATA") + "\\Microsoft\\Windows\\Fonts");
            addDirectory(found, System.getenv("SystemRoot") + "\\Fonts");
        } else if (os.contains("mac")) {
            addDirectory(found, "/System/Library/Fonts");
            addDirectory(found, "/Library/Fonts");
            addDirectory(found, System.getProperty("user.home") + "/Library/Fonts");
        } else {
            addDirectory(found, "/usr/share/fonts");
            addDirectory(found, "/usr/local/share/fonts");
            addDirectory(found, System.getProperty("user.home") + "/.fonts");
            addDirectory(found, System.getProperty("user.home") + "/.local/share/fonts");
        }
        // Bundled faces guarantee a usable buffer even on a bare container.
        for (String bundled : new String[]{"proxima.ttf", "proximabd.ttf", "poppins_rg.ttf", "noto.ttf"}) {
            File extracted = BundledFonts.materialise(bundled);
            if (extracted != null) {
                found.add(extracted.getAbsolutePath());
            }
        }
        return new ArrayList<>(found);
    }

    private static void addDirectory(Set<String> into, String path) {
        if (path == null || path.contains("null")) {
            return;
        }
        collect(into, new File(path), 0);
    }

    private static void collect(Set<String> into, File directory, int depth) {
        if (depth > 6 || directory == null) {
            return;
        }
        File[] entries = directory.listFiles();
        if (entries == null) {
            return;
        }
        for (File entry : entries) {
            if (entry.isDirectory()) {
                collect(into, entry, depth + 1);
                continue;
            }
            String name = entry.getName().toLowerCase(Locale.ROOT);
            if (name.endsWith(".ttf") || name.endsWith(".otf")) {
                into.add(entry.getAbsolutePath());
            }
        }
    }
}
