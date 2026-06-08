package com.android.wm.shell.bubbles.bar;

import android.animation.ValueAnimator;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda10 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BubbleBarMenuViewController f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ float f$4;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BubbleBarMenuViewController bubbleBarMenuViewController = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        int i = this.f$3;
        float f3 = this.f$4;
        BubbleBarHandleView bubbleBarHandleView = bubbleBarMenuViewController.mHandleView;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        boolean z = fFloatValue <= 0.4f;
        bubbleBarHandleView.setVisibility(z ? 0 : 8);
        bubbleBarMenuViewController.mMenuView.setVisibility(z ? 8 : 0);
        if (z) {
            float f4 = fFloatValue / 0.4f;
            float f5 = (f * f4) + bubbleBarHandleView.mHandleWidth;
            float f6 = f2 * f4;
            float f7 = bubbleBarHandleView.mHandleHeight + f6;
            int iIntValue = ((Integer) bubbleBarHandleView.mArgbEvaluator.evaluate(f4, Integer.valueOf(bubbleBarHandleView.mHandleColor), Integer.valueOf(i))).intValue();
            bubbleBarHandleView.mCurrentHandleHeight = f7;
            bubbleBarHandleView.mCurrentHandleWidth = f5;
            bubbleBarHandleView.mHandlePaint.setColor(iIntValue);
            bubbleBarHandleView.invalidate();
            bubbleBarHandleView.setTranslationY(f6 / 2.0f);
            return;
        }
        bubbleBarMenuViewController.mMenuView.setTranslationY((bubbleBarHandleView.getHeight() - bubbleBarHandleView.getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_height)) / 2);
        bubbleBarMenuViewController.mMenuView.setPivotY(0.0f);
        bubbleBarMenuViewController.mMenuView.setPivotX(r1.getWidth() / 2.0f);
        float f8 = (fFloatValue - 0.4f) / 0.6f;
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(1.0f, f3, f8, f3);
        BubbleBarMenuView bubbleBarMenuView = bubbleBarMenuViewController.mMenuView;
        int dimensionPixelSize = bubbleBarMenuView.getResources().getDimensionPixelSize(R.dimen.bubble_manage_menu_elevation);
        bubbleBarMenuView.setScaleX(fM);
        bubbleBarMenuView.setScaleY(fM);
        bubbleBarMenuView.mBubbleIconView.setAlpha(f8);
        bubbleBarMenuView.mBubbleTitleView.setAlpha(f8);
        bubbleBarMenuView.mBubbleDismissIconView.setAlpha(f8);
        float f9 = dimensionPixelSize;
        bubbleBarMenuView.mBubbleSectionView.setElevation(f9 * f8);
        float fMax = Math.max(0.0f, (f8 - 0.33333334f) * 2.0f);
        float fMax2 = Math.max(0.0f, (f8 - 0.6666667f) * 3.0f);
        bubbleBarMenuView.mActionsSectionView.setAlpha(fMax);
        bubbleBarMenuView.mActionsSectionView.setElevation(f9 * fMax);
        for (int childCount = bubbleBarMenuView.mActionsSectionView.getChildCount() - 1; childCount >= 0; childCount--) {
            bubbleBarMenuView.mActionsSectionView.getChildAt(childCount).setAlpha(fMax2);
        }
    }
}
