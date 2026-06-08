package com.android.systemui.dreams;

import android.animation.Animator;
import com.android.systemui.log.core.Logger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayAnimationsController this$0;

    public /* synthetic */ DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                Logger.d$default(this.this$0.logger, "Dream overlay entry animations canceled.", null, 2, null);
                break;
            case 2:
                break;
            default:
                Logger.d$default(this.this$0.logger, "Dream overlay exit animations canceled.", null, 2, null);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                dreamOverlayAnimationsController.mAnimator = null;
                DreamOverlayStateController dreamOverlayStateController = dreamOverlayAnimationsController.mOverlayStateController;
                dreamOverlayStateController.getClass();
                dreamOverlayStateController.modifyState(1, 8);
                Logger.d$default(this.this$0.logger, "Dream overlay exit animations finished.", null, 2, null);
                break;
            case 2:
                DreamOverlayAnimationsController dreamOverlayAnimationsController2 = this.this$0;
                dreamOverlayAnimationsController2.mAnimator = null;
                dreamOverlayAnimationsController2.mOverlayStateController.modifyState(2, 4);
                Logger.d$default(this.this$0.logger, "Dream overlay entry animations finished.", null, 2, null);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.$r8$classId;
    }

    private final void onAnimationCancel$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(Animator animator) {
    }
}
