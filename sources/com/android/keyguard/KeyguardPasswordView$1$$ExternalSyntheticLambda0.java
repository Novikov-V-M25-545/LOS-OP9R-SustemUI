package com.android.keyguard;

import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.view.WindowInsetsAnimationController;
import com.android.keyguard.KeyguardPasswordView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPasswordView$1$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardPasswordView.AnonymousClass1 f$0;
    public /* synthetic */ WindowInsetsAnimationController f$1;
    public /* synthetic */ ValueAnimator f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardPasswordView.AnonymousClass1 anonymousClass1 = this.f$0;
        WindowInsetsAnimationController windowInsetsAnimationController = this.f$1;
        ValueAnimator valueAnimator2 = this.f$2;
        anonymousClass1.getClass();
        if (windowInsetsAnimationController.isCancelled()) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float animatedFraction = valueAnimator2.getAnimatedFraction();
        Insets insetsAdd = Insets.add(windowInsetsAnimationController.getShownStateInsets(), Insets.of(0, 0, 0, (int) (((-r2.bottom) / 4) * animatedFraction)));
        KeyguardSecurityContainer$$ExternalSyntheticLambda4 keyguardSecurityContainer$$ExternalSyntheticLambda4 = anonymousClass1.this$0.mDisappearAnimationListener;
        if (keyguardSecurityContainer$$ExternalSyntheticLambda4 != null) {
            keyguardSecurityContainer$$ExternalSyntheticLambda4.f$0.setTranslationY(-r3);
        }
        windowInsetsAnimationController.setInsetsAndAlpha(insetsAdd, fFloatValue, animatedFraction);
        anonymousClass1.this$0.setAlpha(fFloatValue);
    }
}
