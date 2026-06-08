package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.WindowManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda6 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ AuthContainerView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AuthContainerView authContainerView = this.f$0;
        if (authContainerView.mWindowManager == null || authContainerView.getViewRootImpl() == null) {
            Log.w("AuthContainerView", "skip updateViewLayout() for dim animation.");
            return;
        }
        WindowManager.LayoutParams layoutParams = authContainerView.getViewRootImpl().mWindowAttributes;
        layoutParams.dimAmount = (1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5f;
        authContainerView.mWindowManager.updateViewLayout(authContainerView, layoutParams);
    }
}
