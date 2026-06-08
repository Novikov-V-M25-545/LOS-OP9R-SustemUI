package com.android.systemui.keyguard.ui.binder;

import android.widget.ImageView;
import androidx.core.animation.Animator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ ImageView $view$inlined;

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd$1(Animator animator) {
        this.$view$inlined.setTranslationX(0.0f);
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel() {
    }
}
