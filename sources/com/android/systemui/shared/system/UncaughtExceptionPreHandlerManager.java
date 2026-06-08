package com.android.systemui.shared.system;

import android.util.Log;
import java.lang.Thread;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UncaughtExceptionPreHandlerManager {
    public GlobalUncaughtExceptionHandler globalUncaughtExceptionPreHandler;
    public List handlers;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class GlobalUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
        public /* synthetic */ UncaughtExceptionPreHandlerManager this$0;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            Iterator it = ((CopyOnWriteArrayList) this.this$0.handlers).iterator();
            while (it.hasNext()) {
                try {
                    ((Thread.UncaughtExceptionHandler) it.next()).uncaughtException(thread, th);
                } catch (Exception e) {
                    Log.wtf("Uncaught exception pre-handler error", e);
                }
            }
        }
    }

    public final void registerHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.UncaughtExceptionHandler uncaughtExceptionPreHandler = Thread.getUncaughtExceptionPreHandler();
        GlobalUncaughtExceptionHandler globalUncaughtExceptionHandler = this.globalUncaughtExceptionPreHandler;
        if (!Intrinsics.areEqual(uncaughtExceptionPreHandler, globalUncaughtExceptionHandler)) {
            if (uncaughtExceptionPreHandler instanceof GlobalUncaughtExceptionHandler) {
                throw new IllegalStateException("Two UncaughtExceptionPreHandlerManagers created");
            }
            if (uncaughtExceptionPreHandler != null && !((CopyOnWriteArrayList) this.handlers).contains(uncaughtExceptionPreHandler)) {
                ((CopyOnWriteArrayList) this.handlers).add(uncaughtExceptionPreHandler);
            }
            Thread.setUncaughtExceptionPreHandler(globalUncaughtExceptionHandler);
        }
        if (((CopyOnWriteArrayList) this.handlers).contains(uncaughtExceptionHandler)) {
            return;
        }
        ((CopyOnWriteArrayList) this.handlers).add(uncaughtExceptionHandler);
    }
}
