package com.android.wm.shell.bubbles;

import android.animation.ValueAnimator;
import android.view.View;
import com.android.wm.shell.shared.bubbles.DismissView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda19 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ float f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BubbleStackView bubbleStackView = this.f$0;
        float f = this.f$1;
        bubbleStackView.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        DismissView dismissView = bubbleStackView.mDismissView;
        if (dismissView != null) {
            dismissView.setPivotX((dismissView.getRight() - bubbleStackView.mDismissView.getLeft()) / 2.0f);
            bubbleStackView.mDismissView.setPivotY((r1.getBottom() - bubbleStackView.mDismissView.getTop()) / 2.0f);
            float fMax = Math.max(fFloatValue, f);
            bubbleStackView.mDismissView.circle.setScaleX(fMax);
            bubbleStackView.mDismissView.circle.setScaleY(fMax);
        }
        View view = bubbleStackView.mViewBeingDismissed;
        if (view != null) {
            view.setAlpha(Math.max(fFloatValue, 0.7f));
        }
    }
}
