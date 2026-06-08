package com.android.wm.shell.back;

import android.view.SurfaceControl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.back.BackAnimationRunner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationRunner$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BackAnimationRunner f$0;
    public /* synthetic */ BackAnimationRunner.RemoteAnimationFinishedStub f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BackAnimationRunner backAnimationRunner = this.f$0;
        BackAnimationRunner.RemoteAnimationFinishedStub remoteAnimationFinishedStub = this.f$1;
        BackAnimationRunner.RemoteAnimationFinishedStub remoteAnimationFinishedStub2 = backAnimationRunner.mRemoteCallback;
        if (remoteAnimationFinishedStub2 == null || remoteAnimationFinishedStub == remoteAnimationFinishedStub2) {
            if (backAnimationRunner.shouldMonitorCUJ(backAnimationRunner.mApps)) {
                InteractionJankMonitor.getInstance().end(backAnimationRunner.mCujType);
            }
            backAnimationRunner.mFinishedCallback.run();
            for (int length = backAnimationRunner.mApps.length - 1; length >= 0; length--) {
                SurfaceControl surfaceControl = backAnimationRunner.mApps[length].leash;
                if (surfaceControl != null && surfaceControl.isValid()) {
                    surfaceControl.release();
                }
            }
            backAnimationRunner.mApps = null;
            backAnimationRunner.mFinishedCallback = null;
            backAnimationRunner.mRemoteCallback = null;
        }
    }
}
