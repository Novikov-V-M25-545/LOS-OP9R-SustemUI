package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.android.systemui.util.Assert;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UiThreadContext {
    public Choreographer choreographer;
    public Executor executor;
    public Handler handler;
    public Looper looper;

    public final void isCurrentThread() {
        Looper looper = this.looper;
        Looper looper2 = Assert.sMainLooper;
        if (looper.isCurrentThread()) {
            return;
        }
        Thread thread = Assert.sTestThread;
        if (thread == null || thread != Thread.currentThread()) {
            throw new IllegalStateException("Called on wrong thread thread. wanted " + looper.getThread().getName() + " but instead got Thread.currentThread()=" + Thread.currentThread().getName());
        }
    }
}
