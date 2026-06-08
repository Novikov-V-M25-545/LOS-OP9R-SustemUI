package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewHierarchyAnimator$Companion$animateRemoval$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View $rootView;
    public /* synthetic */ float[] $startAlphas;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int childCount = ((ViewGroup) this.$rootView).getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((ViewGroup) this.$rootView).getChildAt(i).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue() * this.$startAlphas[i]);
        }
    }
}
