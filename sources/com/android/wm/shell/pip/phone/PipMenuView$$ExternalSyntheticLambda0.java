package com.android.wm.shell.pip.phone;

import android.animation.AnimatorSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipMenuView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((PipMenuView) obj).hideMenu$1();
                break;
            case 1:
                PipMenuView pipMenuView = (PipMenuView) obj;
                AnimatorSet animatorSet = pipMenuView.mMenuContainerAnimator;
                if (animatorSet != null) {
                    animatorSet.setStartDelay(30L);
                    pipMenuView.setVisibility(0);
                    pipMenuView.mMenuContainerAnimator.start();
                    break;
                }
                break;
            case 2:
                PipMenuView pipMenuView2 = (PipMenuView) obj;
                pipMenuView2.hideMenu$1();
                pipMenuView2.mController.mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(0));
                pipMenuView2.mAllowTouches = true;
                break;
            default:
                ((PhonePipMenuController) obj).mListeners.forEach(new PhonePipMenuController$$ExternalSyntheticLambda2(2));
                break;
        }
    }
}
