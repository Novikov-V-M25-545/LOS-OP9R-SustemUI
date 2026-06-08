package com.android.systemui.media.taptotransfer.receiver;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttChipControllerReceiver$addViewToBounceAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $prevTranslationY;
    public /* synthetic */ float $translationYBy;
    public /* synthetic */ View $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.$view.setTranslationY((this.$translationYBy * fFloatValue) + this.$prevTranslationY);
    }
}
