package com.android.systemui.util;

import android.os.Looper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Assert {
    public static final Looper sMainLooper = Looper.getMainLooper();
    public static Thread sTestThread = null;

    public static void isMainThread() {
        Looper looper = sMainLooper;
        if (looper.isCurrentThread()) {
            return;
        }
        Thread thread = sTestThread;
        if (thread == null || thread != Thread.currentThread()) {
            throw new IllegalStateException("should be called from the main thread. sMainLooper.threadName=" + looper.getThread().getName() + " Thread.currentThread()=" + Thread.currentThread().getName());
        }
    }

    public static void isNotMainThread() {
        if (sMainLooper.isCurrentThread()) {
            Thread thread = sTestThread;
            if (thread == null || thread == Thread.currentThread()) {
                throw new IllegalStateException("should not be called from the main thread.");
            }
        }
    }

    public static void runWithCurrentThreadAsMainThread(Runnable runnable) {
        if (sMainLooper.isCurrentThread()) {
            runnable.run();
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = sTestThread;
        if (thread == threadCurrentThread) {
            runnable.run();
            return;
        }
        if (thread == null) {
            sTestThread = threadCurrentThread;
            runnable.run();
            sTestThread = null;
        } else {
            throw new AssertionError("Can't run with current thread (" + threadCurrentThread + ") as main thread; test thread is already set to " + thread);
        }
    }

    public static void setTestThread(Thread thread) {
        sTestThread = thread;
    }

    public static void setTestableLooper(Looper looper) {
        setTestThread(looper == null ? null : looper.getThread());
    }
}
