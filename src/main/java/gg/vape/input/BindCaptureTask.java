package gg.vape.input;

import gg.vape.input.BindCaptureThread;
import gg.vape.unmap.Bendable;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BindCaptureTask
implements Runnable {
    private static final AtomicInteger ACTIVE_CAPTURES = new AtomicInteger();
    private volatile BindCaptureThread captureThread;
    private Bendable bendable;

    @Override
    public synchronized void run() {
        if (this.captureThread == null) {
            this.captureThread = new BindCaptureThread(this, null);
            ACTIVE_CAPTURES.incrementAndGet();
            this.captureThread.start();
        }
    }

    public static boolean isAnyCaptureActive() {
        return ACTIVE_CAPTURES.get() > 0;
    }

    public BindCaptureTask(Bendable bendable) {
        this.bendable = bendable;
    }

    public void setBendable(Bendable bendable) {
        this.bendable = bendable;
    }

    public boolean isCapturing() {
        return this.captureThread != null;
    }

    public final void finishCapture() {
        synchronized (this) {
            if (this.captureThread == null) {
                return;
            }
            this.captureThread = null;
            ACTIVE_CAPTURES.decrementAndGet();
        }
        this.onCaptureComplete();
    }

    public final void cancelCapture() {
        BindCaptureThread thread;
        synchronized (this) {
            thread = this.captureThread;
            if (thread == null) {
                return;
            }
            this.captureThread = null;
            ACTIVE_CAPTURES.decrementAndGet();
        }
        thread.interrupt();
    }

    Bendable getBendable() {
        return this.bendable;
    }

    public abstract void onCaptureComplete();
}

