package com.android.wm.shell.compatui;

import android.app.TaskInfo;
import android.content.SharedPreferences;
import android.util.Pair;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RestartDialogWindowManager$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ RestartDialogWindowManager f$0;
    public /* synthetic */ TaskInfo f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        RestartDialogWindowManager restartDialogWindowManager = this.f$0;
        TaskInfo taskInfo = this.f$1;
        Boolean bool = (Boolean) obj;
        RestartDialogLayout restartDialogLayout = restartDialogWindowManager.mLayout;
        if (restartDialogLayout != null) {
            restartDialogLayout.setDismissOnClickListener(null);
            DialogAnimationController dialogAnimationController = restartDialogWindowManager.mAnimationController;
            RestartDialogLayout restartDialogLayout2 = restartDialogWindowManager.mLayout;
            RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(4);
            restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = restartDialogWindowManager;
            VarHandle.storeStoreFence();
            dialogAnimationController.startExitAnimation(restartDialogLayout2, restartDialogWindowManager$$ExternalSyntheticLambda0);
        }
        if (bool.booleanValue()) {
            SharedPreferences.Editor editorEdit = restartDialogWindowManager.mCompatUIConfiguration.mCompatUISharedPreferences.edit();
            int i = taskInfo.userId;
            editorEdit.putBoolean(taskInfo.topActivity.getPackageName() + "@" + i, true).apply();
        }
        restartDialogWindowManager.mOnRestartCallback.accept(Pair.create(taskInfo, restartDialogWindowManager.mTaskListener));
    }
}
