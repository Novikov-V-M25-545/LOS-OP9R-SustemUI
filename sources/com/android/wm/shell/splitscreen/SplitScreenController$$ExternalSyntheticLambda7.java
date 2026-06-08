package com.android.wm.shell.splitscreen;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController f$0;

    public /* synthetic */ SplitScreenController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.$r8$classId;
        SplitScreenController splitScreenController = this.f$0;
        switch (i2) {
            case 0:
                splitScreenController.onInit();
                break;
            case 1:
                StageCoordinator stageCoordinator = splitScreenController.mStageCoordinator;
                stageCoordinator.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7075086966267693690L, 0, null);
                }
                if (stageCoordinator.mBreakOnNextWake && (i = stageCoordinator.mLastActiveStage) != -1) {
                    stageCoordinator.dismissSplit(i, 3);
                    stageCoordinator.mBreakOnNextWake = false;
                    break;
                }
                break;
            case 2:
                splitScreenController.mStageCoordinator.recordLastActiveStage();
                break;
            default:
                splitScreenController.goToFullscreenFromSplit();
                break;
        }
    }
}
