package com.android.systemui.unfold.progress;

import android.os.Looper;
import android.view.Choreographer;
import androidx.dynamicanimation.animation.FrameCallbackScheduler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldFrameCallbackScheduler implements FrameCallbackScheduler {
    public Choreographer choreographer;
    public Looper looper;

    /* JADX INFO: renamed from: com.android.systemui.unfold.progress.UnfoldFrameCallbackScheduler$postFrameCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Choreographer.FrameCallback {
        public /* synthetic */ Runnable $frameCallback;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            this.$frameCallback.run();
        }
    }

    @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
    public final boolean isCurrentThread() {
        return this.looper.isCurrentThread();
    }

    @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
    public final void postFrameCallback(Runnable runnable) {
        Choreographer choreographer = this.choreographer;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$frameCallback = runnable;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(anonymousClass1);
    }
}
