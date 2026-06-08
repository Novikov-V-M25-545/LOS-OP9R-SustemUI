package com.android.wm.shell.shared.bubbles;

import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DropTargetManager$startMorphAnimation$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $animator;
    public /* synthetic */ DragZone$DropTargetRect $dropTargetRect;
    public /* synthetic */ Rect $endRect;
    public /* synthetic */ float $startAlpha;
    public /* synthetic */ RectF $startRect;
    public /* synthetic */ DropTargetManager this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        float fFloatValue = ((Float) this.$animator.getAnimatedValue()).floatValue();
        DropTargetManager dropTargetManager = this.this$0;
        DropTargetView dropTargetView = dropTargetManager.dropTargetView;
        float f = this.$startAlpha;
        dropTargetView.setAlpha(((1 - f) * fFloatValue) + f);
        RectF rectF = dropTargetManager.morphRect;
        RectF rectF2 = this.$startRect;
        float f2 = rectF2.left;
        Rect rect = this.$endRect;
        rectF.left = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rect.left, f2, fFloatValue, f2);
        float f3 = rectF2.top;
        rectF.top = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rect.top, f3, fFloatValue, f3);
        float f4 = rectF2.right;
        rectF.right = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rect.right, f4, fFloatValue, f4);
        float f5 = rectF2.bottom;
        rectF.bottom = AndroidFlingSpline$$ExternalSyntheticOutline0.m(rect.bottom, f5, fFloatValue, f5);
        dropTargetView.cornerRadius = 0.0f;
        dropTargetView.rect.set(rectF);
        dropTargetView.invalidate();
    }
}
