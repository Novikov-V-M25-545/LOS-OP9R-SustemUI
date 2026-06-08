package com.android.wm.shell.back;

import android.os.IBinder;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.window.IBackAnimationFinishedCallback;
import com.android.wm.shell.back.BackAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BackAnimationController.AnonymousClass3 f$0;
    public /* synthetic */ RemoteAnimationTarget[] f$1;
    public /* synthetic */ IBackAnimationFinishedCallback f$2;
    public /* synthetic */ IBinder f$3;

    @Override // java.lang.Runnable
    public final void run() {
        BackAnimationController.AnonymousClass3 anonymousClass3 = this.f$0;
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.f$1;
        IBackAnimationFinishedCallback iBackAnimationFinishedCallback = this.f$2;
        IBinder iBinder = this.f$3;
        BackAnimationController backAnimationController = BackAnimationController.this;
        if (backAnimationController.mTrackingLatency) {
            backAnimationController.mLatencyTracker.onActionEnd(25);
            backAnimationController.mTrackingLatency = false;
        }
        if (!BackAnimationController.validateAnimationTargets(remoteAnimationTargetArr)) {
            Log.e("ShellBackPreview", "Invalid animation targets!");
            return;
        }
        BackAnimationController backAnimationController2 = BackAnimationController.this;
        backAnimationController2.mBackAnimationFinishedCallback = iBackAnimationFinishedCallback;
        backAnimationController2.mApps = remoteAnimationTargetArr;
        if (iBinder != null) {
            return;
        }
        backAnimationController2.startSystemAnimation();
        backAnimationController2.dispatchOnBackProgressed(backAnimationController2.mActiveCallback, backAnimationController2.mCurrentTracker.createProgressEvent());
        if (backAnimationController2.mCurrentTracker.isFinished()) {
            backAnimationController2.startPostCommitAnimation();
        }
    }
}
