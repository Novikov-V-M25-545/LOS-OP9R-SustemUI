package com.android.wm.shell.compatui;

import android.app.TaskInfo;
import android.util.Pair;
import android.widget.CheckBox;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RestartDialogWindowManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RestartDialogWindowManager f$0;

    public /* synthetic */ RestartDialogWindowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        RestartDialogWindowManager restartDialogWindowManager = this.f$0;
        switch (i) {
            case 0:
                RestartDialogLayout restartDialogLayout = restartDialogWindowManager.mLayout;
                if (restartDialogLayout != null) {
                    DialogAnimationController dialogAnimationController = restartDialogWindowManager.mAnimationController;
                    RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(1);
                    restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = restartDialogWindowManager;
                    VarHandle.storeStoreFence();
                    dialogAnimationController.startEnterAnimation(restartDialogLayout, restartDialogWindowManager$$ExternalSyntheticLambda0);
                    break;
                }
                break;
            case 1:
                RestartDialogLayout restartDialogLayout2 = restartDialogWindowManager.mLayout;
                if (restartDialogLayout2 != null) {
                    TaskInfo taskInfo = restartDialogWindowManager.mTaskInfo;
                    RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda02 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(2);
                    restartDialogWindowManager$$ExternalSyntheticLambda02.f$0 = restartDialogWindowManager;
                    VarHandle.storeStoreFence();
                    restartDialogLayout2.setDismissOnClickListener(restartDialogWindowManager$$ExternalSyntheticLambda02);
                    RestartDialogLayout restartDialogLayout3 = restartDialogWindowManager.mLayout;
                    RestartDialogWindowManager$$ExternalSyntheticLambda3 restartDialogWindowManager$$ExternalSyntheticLambda3 = new RestartDialogWindowManager$$ExternalSyntheticLambda3();
                    restartDialogWindowManager$$ExternalSyntheticLambda3.f$0 = restartDialogWindowManager;
                    restartDialogWindowManager$$ExternalSyntheticLambda3.f$1 = taskInfo;
                    VarHandle.storeStoreFence();
                    CheckBox checkBox = (CheckBox) restartDialogLayout3.findViewById(R.id.letterbox_restart_dialog_checkbox);
                    RestartDialogLayout$$ExternalSyntheticLambda2 restartDialogLayout$$ExternalSyntheticLambda2 = new RestartDialogLayout$$ExternalSyntheticLambda2();
                    restartDialogLayout$$ExternalSyntheticLambda2.f$0 = restartDialogWindowManager$$ExternalSyntheticLambda3;
                    restartDialogLayout$$ExternalSyntheticLambda2.f$1 = checkBox;
                    VarHandle.storeStoreFence();
                    restartDialogLayout3.findViewById(R.id.letterbox_restart_dialog_restart_button).setOnClickListener(restartDialogLayout$$ExternalSyntheticLambda2);
                    restartDialogWindowManager.mLayout.mDialogTitle.sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 2:
                RestartDialogLayout restartDialogLayout4 = restartDialogWindowManager.mLayout;
                if (restartDialogLayout4 != null) {
                    restartDialogLayout4.setDismissOnClickListener(null);
                    DialogAnimationController dialogAnimationController2 = restartDialogWindowManager.mAnimationController;
                    RestartDialogLayout restartDialogLayout5 = restartDialogWindowManager.mLayout;
                    RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda03 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(3);
                    restartDialogWindowManager$$ExternalSyntheticLambda03.f$0 = restartDialogWindowManager;
                    VarHandle.storeStoreFence();
                    dialogAnimationController2.startExitAnimation(restartDialogLayout5, restartDialogWindowManager$$ExternalSyntheticLambda03);
                    break;
                }
                break;
            case 3:
                int i2 = RestartDialogWindowManager.$r8$clinit;
                restartDialogWindowManager.release();
                restartDialogWindowManager.mOnDismissCallback.accept(Pair.create(restartDialogWindowManager.mTaskInfo, restartDialogWindowManager.mTaskListener));
                break;
            default:
                int i3 = RestartDialogWindowManager.$r8$clinit;
                restartDialogWindowManager.release();
                break;
        }
    }
}
