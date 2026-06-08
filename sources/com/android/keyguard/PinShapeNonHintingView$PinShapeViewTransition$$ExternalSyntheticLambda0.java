package com.android.keyguard;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ View f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = this.f$0;
        Rect rect2 = this.f$1;
        View view = this.f$2;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = (int) ((r2 - rect2.left) * fFloatValue);
        view.setLeftTopRightBottom(rect.left - i, rect.top, rect.right - i, rect.bottom);
    }
}
