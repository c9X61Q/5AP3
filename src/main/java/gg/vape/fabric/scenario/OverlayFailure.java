package gg.vape.fabric.scenario;

import java.util.concurrent.atomic.AtomicInteger;

public final class OverlayFailure {
    private static final AtomicInteger seen = new AtomicInteger();

    private OverlayFailure() {
    }

    public static int count() {
        return seen.get();
    }

    public static void report(Throwable error) {
        int count = seen.incrementAndGet();
        if (count > 3) {
            return;
        }
        System.err.println("[VapeInAll] render overlay failed (" + count + "): " + error);
        StackTraceElement[] frames = error.getStackTrace();
        for (int i = 0; i < frames.length && i < 18; i++) {
            System.err.println("    at " + frames[i]);
        }
    }
}
