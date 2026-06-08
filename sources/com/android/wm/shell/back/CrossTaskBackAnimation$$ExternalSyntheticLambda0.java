package com.android.wm.shell.back;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CrossTaskBackAnimation$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ CrossTaskBackAnimation f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        CrossTaskBackAnimation crossTaskBackAnimation = this.f$0;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float fMapRange = CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mEnteringStartRect.left, crossTaskBackAnimation.mStartTaskRect.left);
        float fMapRange2 = CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mEnteringStartRect.top, crossTaskBackAnimation.mStartTaskRect.top);
        crossTaskBackAnimation.mEnteringCurrentRect.set(fMapRange, fMapRange2, CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mEnteringStartRect.width(), crossTaskBackAnimation.mStartTaskRect.width()) + fMapRange, CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mEnteringStartRect.height(), crossTaskBackAnimation.mStartTaskRect.height()) + fMapRange2);
        crossTaskBackAnimation.applyFlingScale(crossTaskBackAnimation.mEnteringCurrentRect);
        crossTaskBackAnimation.applyTransform(crossTaskBackAnimation.mEnteringTarget.leash, crossTaskBackAnimation.mEnteringCurrentRect, crossTaskBackAnimation.mCornerRadius);
        Rect rect = crossTaskBackAnimation.mStartTaskRect;
        Rect rect2 = crossTaskBackAnimation.mStartTaskRect;
        float fMapRange3 = CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mClosingStartRect.left, ((rect.width() * 0.19999999f) / 2.0f) + rect.left);
        float fMapRange4 = CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mClosingStartRect.top, ((rect2.height() * 0.19999999f) / 2.0f) + rect2.top);
        float fMapRange5 = CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mClosingStartRect.width(), crossTaskBackAnimation.mStartTaskRect.width() * 0.8f);
        float fMapRange6 = CrossTaskBackAnimation.mapRange(animatedFraction, crossTaskBackAnimation.mClosingStartRect.height(), crossTaskBackAnimation.mStartTaskRect.height() * 0.8f);
        SurfaceControl surfaceControl = crossTaskBackAnimation.mClosingTarget.leash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            crossTaskBackAnimation.mTransaction.setLayer(crossTaskBackAnimation.mClosingTarget.leash, 0);
        }
        crossTaskBackAnimation.mClosingCurrentRect.set(fMapRange3, fMapRange4, fMapRange5 + fMapRange3, fMapRange6 + fMapRange4);
        crossTaskBackAnimation.applyFlingScale(crossTaskBackAnimation.mClosingCurrentRect);
        crossTaskBackAnimation.applyTransform(crossTaskBackAnimation.mClosingTarget.leash, crossTaskBackAnimation.mClosingCurrentRect, crossTaskBackAnimation.mCornerRadius);
        if (animatedFraction > 0.8f) {
            crossTaskBackAnimation.mBackground.mCustomizer.customizeStatusBarAppearance(null);
        }
        crossTaskBackAnimation.applyTransaction$1();
    }
}
