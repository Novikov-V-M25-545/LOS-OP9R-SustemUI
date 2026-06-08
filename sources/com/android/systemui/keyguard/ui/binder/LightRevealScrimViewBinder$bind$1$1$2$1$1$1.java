package com.android.systemui.keyguard.ui.binder;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.LightRevealScrim;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LightRevealScrimViewBinder$bind$1$1$2$1$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ LightRevealScrim $revealScrim;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$revealScrim.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
