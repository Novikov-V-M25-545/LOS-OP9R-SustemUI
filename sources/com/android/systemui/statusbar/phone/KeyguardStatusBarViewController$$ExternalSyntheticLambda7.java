package com.android.systemui.statusbar.phone;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda7 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        keyguardStatusBarViewController.mKeyguardStatusBarAnimateAlpha = ((Float) ((ValueAnimator) animator).getAnimatedValue()).floatValue();
        keyguardStatusBarViewController.updateViewState();
    }
}
