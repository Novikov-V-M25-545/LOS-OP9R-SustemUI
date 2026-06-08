package com.android.wm.shell.pip;

import android.graphics.Rect;
import com.android.wm.shell.pip.PipAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ long f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        Rect rect = this.f$1;
        long j = this.f$2;
        PipAnimationController.PipTransitionAnimator pipAnimationCallback = pipTaskOrganizer.mPipAnimationController.getAnimator(pipTaskOrganizer.mTaskInfo, pipTaskOrganizer.mLeash, rect, 0.0f, 1.0f).setTransitionDirection(2).setPipAnimationCallback(pipTaskOrganizer.mPipAnimationCallback);
        pipAnimationCallback.mPipTransactionHandler = pipTaskOrganizer.mPipTransactionHandler;
        pipAnimationCallback.setDuration(j).start();
        pipTaskOrganizer.mPipTransitionState.setTransitionState(3);
    }
}
