package com.android.wm.shell.compatui;

import android.util.Pair;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LetterboxEduWindowManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LetterboxEduWindowManager f$0;

    public /* synthetic */ LetterboxEduWindowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 1;
        LetterboxEduWindowManager letterboxEduWindowManager = this.f$0;
        switch (i) {
            case 0:
                LetterboxEduDialogLayout letterboxEduDialogLayout = letterboxEduWindowManager.mLayout;
                if (letterboxEduDialogLayout != null) {
                    DialogAnimationController dialogAnimationController = letterboxEduWindowManager.mAnimationController;
                    LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda0 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(i2);
                    letterboxEduWindowManager$$ExternalSyntheticLambda0.f$0 = letterboxEduWindowManager;
                    VarHandle.storeStoreFence();
                    dialogAnimationController.startEnterAnimation(letterboxEduDialogLayout, letterboxEduWindowManager$$ExternalSyntheticLambda0);
                    break;
                }
                break;
            case 1:
                LetterboxEduDialogLayout letterboxEduDialogLayout2 = letterboxEduWindowManager.mLayout;
                if (letterboxEduDialogLayout2 != null) {
                    LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda02 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(2);
                    letterboxEduWindowManager$$ExternalSyntheticLambda02.f$0 = letterboxEduWindowManager;
                    VarHandle.storeStoreFence();
                    letterboxEduDialogLayout2.setDismissOnClickListener(letterboxEduWindowManager$$ExternalSyntheticLambda02);
                    letterboxEduWindowManager.mLayout.mDialogTitle.sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 2:
                if (letterboxEduWindowManager.mLayout != null) {
                    letterboxEduWindowManager.mCompatUIConfiguration.mLetterboxEduSharedPreferences.edit().putBoolean(String.valueOf(letterboxEduWindowManager.mUserId), true).apply();
                    letterboxEduWindowManager.mLayout.setDismissOnClickListener(null);
                    DialogAnimationController dialogAnimationController2 = letterboxEduWindowManager.mAnimationController;
                    LetterboxEduDialogLayout letterboxEduDialogLayout3 = letterboxEduWindowManager.mLayout;
                    LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda03 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(3);
                    letterboxEduWindowManager$$ExternalSyntheticLambda03.f$0 = letterboxEduWindowManager;
                    VarHandle.storeStoreFence();
                    dialogAnimationController2.startExitAnimation(letterboxEduDialogLayout3, letterboxEduWindowManager$$ExternalSyntheticLambda03);
                    break;
                }
                break;
            default:
                int i3 = LetterboxEduWindowManager.$r8$clinit;
                letterboxEduWindowManager.release();
                letterboxEduWindowManager.mOnDismissCallback.accept(Pair.create(letterboxEduWindowManager.mTaskInfo, letterboxEduWindowManager.mTaskListener));
                break;
        }
    }
}
