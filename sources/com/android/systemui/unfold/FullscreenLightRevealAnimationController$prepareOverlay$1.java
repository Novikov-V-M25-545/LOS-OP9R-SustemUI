package com.android.systemui.unfold;

import android.os.Trace;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.WindowlessWindowManager;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FullscreenLightRevealAnimationController$prepareOverlay$1 implements WindowlessWindowManager.ResizeCompleteCallback {
    public /* synthetic */ ExecutorImpl $bgExecutor;
    public /* synthetic */ Runnable $onOverlayReady;

    /* JADX INFO: renamed from: com.android.systemui.unfold.FullscreenLightRevealAnimationController$prepareOverlay$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SurfaceControl.TransactionCommittedListener {
        public /* synthetic */ Runnable $onOverlayReady;

        @Override // android.view.SurfaceControl.TransactionCommittedListener
        public final void onTransactionCommitted() {
            Trace.endAsyncSection("FullscreenLightRevealAnimation#relayout", 0);
            this.$onOverlayReady.run();
        }
    }

    public final void finished(SurfaceControl.Transaction transaction) {
        long vsyncId = Choreographer.getSfInstance().getVsyncId();
        transaction.setFrameTimelineVsync(vsyncId).apply();
        SurfaceControl.Transaction frameTimelineVsync = transaction.setFrameTimelineVsync(vsyncId + 1);
        ExecutorImpl executorImpl = this.$bgExecutor;
        Runnable runnable = this.$onOverlayReady;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onOverlayReady = runnable;
        VarHandle.storeStoreFence();
        frameTimelineVsync.addTransactionCommittedListener(executorImpl, anonymousClass1).apply();
    }
}
