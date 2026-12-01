package gg.vape.ui.font;

import gg.vape.Vape;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;

/**
 * Exposes the TTFs packaged in the mod jar as files on disk, because the font
 * pipeline reads faces through {@code java.io.File} rather than streams.
 */
public final class BundledFonts {
    private static final File CACHE = new File(System.getProperty("java.io.tmpdir"), "vapeinall-fonts");

    private BundledFonts() {
    }

    public static File materialise(String resourceName) {
        File target = new File(CACHE, resourceName);
        if (target.isFile() && target.length() > 1024) {
            return target;
        }
        byte[] data = Vape.readResource(resourceName);
        if (data == null || data.length == 0) {
            return null;
        }
        try {
            CACHE.mkdirs();
            try (OutputStream stream = Files.newOutputStream(target.toPath())) {
                stream.write(data);
            }
            return target;
        }
        catch (Exception error) {
            return null;
        }
    }

    /** Resolves a bundled family name such as "bahnschrift" to a shipped face. */
    public static File forFamily(String family) {
        String name = family == null ? "" : family.toLowerCase();
        String bundled;
        if (name.contains("bold") || name.contains("bd")) {
            bundled = "proximabd.ttf";
        } else if (name.contains("bahnschrift") || name.contains("arial") || name.contains("proxima")) {
            bundled = "proxima.ttf";
        } else {
            bundled = "poppins_rg.ttf";
        }
        return materialise(bundled);
    }

    static byte[] read(File file) {
        try (java.io.FileInputStream stream = new java.io.FileInputStream(file)) {
            byte[] buffer = new byte[(int) file.length()];
            int read = stream.read(buffer);
            if (read <= 0) {
                return null;
            }
            if (read == buffer.length) {
                return buffer;
            }
            byte[] trimmed = new byte[read];
            System.arraycopy(buffer, 0, trimmed, 0, read);
            return trimmed;
        }
        catch (Exception error) {
            return null;
        }
    }
}
