package com.android.systemui.screenshot;

import android.animation.Animator;
import com.android.systemui.screenshot.ScreenshotController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ ScreenshotController.AnonymousClass4.AnonymousClass1 $onAnimationComplete$inlined;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$onAnimationComplete$inlined.run();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
