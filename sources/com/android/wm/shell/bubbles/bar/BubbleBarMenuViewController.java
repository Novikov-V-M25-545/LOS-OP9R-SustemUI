package com.android.wm.shell.bubbles.bar;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleBarMenuViewController {
    public Bubble mBubble;
    public Context mContext;
    public BubbleBarHandleView mHandleView;
    public BubbleBarExpandedView.AnonymousClass4 mListener;
    public ValueAnimator mMenuAnimator;
    public BubbleBarMenuView mMenuView;
    public BubbleBarExpandedView mRootView;
    public View mScrimView;

    public final void animateTransition(final Runnable runnable, boolean z) {
        if (this.mMenuView == null) {
            return;
        }
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = this.mMenuAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) this.mMenuAnimator.getAnimatedValue()).floatValue();
            this.mMenuAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.EMPHASIZED);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                BubbleBarMenuViewController.this.mMenuAnimator = null;
                runnable.run();
            }
        });
        this.mMenuAnimator = valueAnimatorOfFloat;
        int width = this.mMenuView.getWidth();
        BubbleBarHandleView bubbleBarHandleView = this.mHandleView;
        int i = (int) bubbleBarHandleView.mHandleWidth;
        int i2 = (int) bubbleBarHandleView.mHandleHeight;
        float f = ((width - i) * 0.4f) + i;
        float height = (this.mMenuView.mBubbleSectionView.getHeight() * f) / this.mMenuView.getWidth();
        int color = this.mContext.getColor(R.color.materialColorSurfaceVariant);
        float width2 = f / this.mMenuView.getWidth();
        float f2 = f - ((int) bubbleBarHandleView.mHandleWidth);
        BubbleBarMenuViewController$$ExternalSyntheticLambda10 bubbleBarMenuViewController$$ExternalSyntheticLambda10 = new BubbleBarMenuViewController$$ExternalSyntheticLambda10();
        bubbleBarMenuViewController$$ExternalSyntheticLambda10.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda10.f$1 = f2;
        bubbleBarMenuViewController$$ExternalSyntheticLambda10.f$2 = height - i2;
        bubbleBarMenuViewController$$ExternalSyntheticLambda10.f$3 = color;
        bubbleBarMenuViewController$$ExternalSyntheticLambda10.f$4 = width2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(bubbleBarMenuViewController$$ExternalSyntheticLambda10);
        valueAnimatorOfFloat.start();
    }

    public final void hideMenu(boolean z) {
        if (this.mMenuView == null || this.mScrimView == null) {
            return;
        }
        BubbleBarMenuViewController$$ExternalSyntheticLambda1 bubbleBarMenuViewController$$ExternalSyntheticLambda1 = new BubbleBarMenuViewController$$ExternalSyntheticLambda1();
        bubbleBarMenuViewController$$ExternalSyntheticLambda1.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        runOnMenuIsMeasured(bubbleBarMenuViewController$$ExternalSyntheticLambda1);
    }

    public final void runOnMenuIsMeasured(Runnable runnable) {
        if (this.mMenuView.getWidth() != 0 && this.mMenuView.getHeight() != 0) {
            runnable.run();
            return;
        }
        BubbleBarMenuView bubbleBarMenuView = this.mMenuView;
        BubbleBarMenuViewController$$ExternalSyntheticLambda4 bubbleBarMenuViewController$$ExternalSyntheticLambda4 = new BubbleBarMenuViewController$$ExternalSyntheticLambda4();
        bubbleBarMenuViewController$$ExternalSyntheticLambda4.f$0 = this;
        bubbleBarMenuViewController$$ExternalSyntheticLambda4.f$1 = runnable;
        VarHandle.storeStoreFence();
        bubbleBarMenuView.post(bubbleBarMenuViewController$$ExternalSyntheticLambda4);
    }
}
