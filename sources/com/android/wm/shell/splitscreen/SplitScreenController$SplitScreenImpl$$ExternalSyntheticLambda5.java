package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ SplitScreenController.SplitScreenImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SplitScreenController.SplitScreenImpl splitScreenImpl = this.f$0;
        boolean z = this.f$1;
        StageCoordinator stageCoordinator = splitScreenImpl.this$0.mStageCoordinator;
        if (stageCoordinator.mMainStage.mIsActive) {
            stageCoordinator.grantFocusToPosition(z);
        }
    }
}
