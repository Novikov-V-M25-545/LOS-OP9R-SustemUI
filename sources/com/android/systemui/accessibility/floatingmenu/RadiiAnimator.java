package com.android.systemui.accessibility.floatingmenu;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.MathUtils;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RadiiAnimator {
    public ValueAnimator mAnimationDriver;
    public float[] mEndValues;
    public float[] mStartValues;

    public float[] evaluate(float f) {
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = MathUtils.lerp(this.mStartValues[i], this.mEndValues[i], f);
        }
        return fArr;
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.floatingmenu.RadiiAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ RadiiAnimator this$0;
        public /* synthetic */ MenuAnimationController.AnonymousClass1 val$animationListener;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            MenuAnimationController.AnonymousClass1 anonymousClass1 = this.val$animationListener;
            RadiiAnimator radiiAnimator = this.this$0;
            ((GradientDrawable) ((InstantInsetLayerDrawable) anonymousClass1.this$0.mMenuView.getBackground()).getDrawable(0)).setCornerRadii(radiiAnimator.evaluate(radiiAnimator.mAnimationDriver.getAnimatedFraction()));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.val$animationListener.getClass();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            MenuAnimationController.AnonymousClass1 anonymousClass1 = this.val$animationListener;
            ((GradientDrawable) ((InstantInsetLayerDrawable) anonymousClass1.this$0.mMenuView.getBackground()).getDrawable(0)).setCornerRadii(this.this$0.evaluate(0.0f));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
