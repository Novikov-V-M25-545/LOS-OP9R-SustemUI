package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import org.lineageos.internal.statusbar.NetworkTraffic;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneStatusBarTransitions extends BarTransitions {
    public View mBattery;
    public Animator mCurrentAnimation;
    public float mIconAlphaWhenOpaque;
    public boolean mIsHeadsUp;
    public NetworkTraffic mNetworkTrafficCenter;
    public NetworkTraffic mNetworkTrafficEnd;
    public NetworkTraffic mNetworkTrafficStart;
    public View mStartSide;
    public View mStatusIcons;

    public static ObjectAnimator animateTransitionTo(View view, float f) {
        return ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f);
    }

    public final void applyMode(int i, boolean z) {
        NetworkTraffic networkTraffic = this.mNetworkTrafficEnd;
        NetworkTraffic networkTraffic2 = this.mNetworkTrafficCenter;
        NetworkTraffic networkTraffic3 = this.mNetworkTrafficStart;
        if (this.mStartSide == null) {
            return;
        }
        float iconAlphaBasedOnOpacity = 0.0f;
        float iconAlphaBasedOnOpacity2 = this.mIsHeadsUp ? getIconAlphaBasedOnOpacity(i) : (i == 3 || i == 6) ? 0.0f : getIconAlphaBasedOnOpacity(i);
        if (i != 3 && i != 6) {
            iconAlphaBasedOnOpacity = getIconAlphaBasedOnOpacity(i);
        }
        float iconAlphaBasedOnOpacity3 = (i == 3 || i == 6) ? 0.5f : getIconAlphaBasedOnOpacity(i);
        Animator animator = this.mCurrentAnimation;
        if (animator != null) {
            animator.cancel();
        }
        if (!z) {
            this.mStartSide.setAlpha(iconAlphaBasedOnOpacity2);
            this.mStatusIcons.setAlpha(iconAlphaBasedOnOpacity);
            networkTraffic3.setAlpha(iconAlphaBasedOnOpacity);
            networkTraffic2.setAlpha(iconAlphaBasedOnOpacity);
            networkTraffic.setAlpha(iconAlphaBasedOnOpacity);
            this.mBattery.setAlpha(iconAlphaBasedOnOpacity3);
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animateTransitionTo(this.mStartSide, iconAlphaBasedOnOpacity2), animateTransitionTo(this.mStatusIcons, iconAlphaBasedOnOpacity), animateTransitionTo(networkTraffic3, iconAlphaBasedOnOpacity), animateTransitionTo(networkTraffic2, iconAlphaBasedOnOpacity), animateTransitionTo(networkTraffic, iconAlphaBasedOnOpacity), animateTransitionTo(this.mBattery, iconAlphaBasedOnOpacity3));
        if (i == 3 || i == 6) {
            animatorSet.setDuration(1500L);
        }
        animatorSet.start();
        this.mCurrentAnimation = animatorSet;
    }

    public final float getIconAlphaBasedOnOpacity(int i) {
        if (i == 1 || i == 2 || i == 0 || i == 6) {
            return 1.0f;
        }
        return this.mIconAlphaWhenOpaque;
    }

    @Override // com.android.systemui.shared.statusbar.phone.BarTransitions
    public final void onTransition(int i, int i2, boolean z) {
        applyModeBackground(i2, z);
        applyMode(i2, z);
    }
}
