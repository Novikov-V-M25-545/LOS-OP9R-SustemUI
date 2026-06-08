package com.android.keyguard;

import android.animation.ValueAnimator;
import com.android.keyguard.KeyguardSecurityContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ int f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        int i = this.f$1;
        if (userSwitcherViewMode.mUserSwitcherViewGroup != null) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            userSwitcherViewMode.mUserSwitcherViewGroup.setAlpha(fFloatValue);
            float f = i;
            userSwitcherViewMode.mUserSwitcherViewGroup.setTranslationY(f - (fFloatValue * f));
        }
    }
}
