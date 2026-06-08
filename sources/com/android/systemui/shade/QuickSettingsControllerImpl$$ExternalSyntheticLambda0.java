package com.android.systemui.shade;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ QuickSettingsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        int i4 = this.f$4;
        boolean z = this.f$5;
        quickSettingsControllerImpl.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        quickSettingsControllerImpl.applyClippingImmediately(z, (int) MathUtils.lerp(i, quickSettingsControllerImpl.mClippingAnimationEndBounds.left, animatedFraction), (int) MathUtils.lerp(i2, quickSettingsControllerImpl.mClippingAnimationEndBounds.top, animatedFraction), (int) MathUtils.lerp(i3, quickSettingsControllerImpl.mClippingAnimationEndBounds.right, animatedFraction), (int) MathUtils.lerp(i4, quickSettingsControllerImpl.mClippingAnimationEndBounds.bottom, animatedFraction));
    }
}
