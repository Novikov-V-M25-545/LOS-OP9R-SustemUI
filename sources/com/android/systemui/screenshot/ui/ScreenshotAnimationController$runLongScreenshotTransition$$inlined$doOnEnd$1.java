package com.android.systemui.screenshot.ui;

import android.animation.Animator;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$$ExternalSyntheticLambda1;
import com.android.systemui.screenshot.scroll.LongScreenshotActivity$$ExternalSyntheticLambda4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ Object $onTransitionEnd$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                ((LongScreenshotActivity$$ExternalSyntheticLambda4) this.$onTransitionEnd$inlined).run();
                break;
            default:
                ((ScreenshotShelfViewProxy$$ExternalSyntheticLambda1) this.$onTransitionEnd$inlined).invoke();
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

    private final void onAnimationCancel$com$android$systemui$screenshot$ui$ScreenshotAnimationController$getEntranceAnimation$lambda$6$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ui$ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ui$ScreenshotAnimationController$getEntranceAnimation$lambda$6$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ui$ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$screenshot$ui$ScreenshotAnimationController$getEntranceAnimation$lambda$6$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$screenshot$ui$ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }
}
