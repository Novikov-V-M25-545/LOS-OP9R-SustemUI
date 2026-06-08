package com.android.wm.shell.bubbles.bar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BubbleBarCaptionView extends FrameLayout {
    public int mBackgroundColor;
    public final View mBackgroundView;
    public final BubbleBarHandleView mHandleView;

    public BubbleBarCaptionView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        View view = this.mBackgroundView;
        if (view == null || i == this.mBackgroundColor) {
            return;
        }
        view.setBackgroundColor(i);
        this.mBackgroundColor = i;
        if (this.mHandleView != null) {
            boolean z = ((double) Color.valueOf(i).luminance()) < 0.5d;
            BubbleBarHandleView bubbleBarHandleView = this.mHandleView;
            boolean zIsAttachedToWindow = isAttachedToWindow();
            int i2 = z ? bubbleBarHandleView.mHandleLightColor : bubbleBarHandleView.mHandleDarkColor;
            if (i2 == bubbleBarHandleView.mHandleColor) {
                return;
            }
            bubbleBarHandleView.mHandleColor = i2;
            ObjectAnimator objectAnimator = bubbleBarHandleView.mColorChangeAnim;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (!zIsAttachedToWindow) {
                bubbleBarHandleView.mHandlePaint.setColor(i2);
                bubbleBarHandleView.invalidate();
                return;
            }
            ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(bubbleBarHandleView, BubbleBarHandleView.HANDLE_COLOR, i2);
            bubbleBarHandleView.mColorChangeAnim = objectAnimatorOfArgb;
            objectAnimatorOfArgb.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarHandleView.2
                public AnonymousClass2() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    BubbleBarHandleView.this.mColorChangeAnim = null;
                }
            });
            bubbleBarHandleView.mColorChangeAnim.setDuration(120L);
            bubbleBarHandleView.mColorChangeAnim.start();
        }
    }

    public BubbleBarCaptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarCaptionView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarCaptionView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        View view = new View(context);
        this.mBackgroundView = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        BubbleBarHandleView bubbleBarHandleView = new BubbleBarHandleView(context, null, 0, 0);
        Paint paint = new Paint();
        bubbleBarHandleView.mHandlePaint = paint;
        bubbleBarHandleView.mArgbEvaluator = ArgbEvaluator.getInstance();
        paint.setFlags(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        float dimensionPixelSize = bubbleBarHandleView.getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_height);
        bubbleBarHandleView.mHandleHeight = dimensionPixelSize;
        float dimensionPixelSize2 = bubbleBarHandleView.getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_width);
        bubbleBarHandleView.mHandleWidth = dimensionPixelSize2;
        bubbleBarHandleView.mHandleLightColor = bubbleBarHandleView.getContext().getColor(R.color.bubble_bar_expanded_view_handle_light);
        bubbleBarHandleView.mHandleDarkColor = bubbleBarHandleView.getContext().getColor(R.color.bubble_bar_expanded_view_handle_dark);
        bubbleBarHandleView.mCurrentHandleHeight = dimensionPixelSize;
        bubbleBarHandleView.mCurrentHandleWidth = dimensionPixelSize2;
        bubbleBarHandleView.setContentDescription(bubbleBarHandleView.getResources().getString(R.string.handle_text));
        VarHandle.storeStoreFence();
        this.mHandleView = bubbleBarHandleView;
        bubbleBarHandleView.setId(R.id.bubble_bar_handle_view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_handle_width), -1);
        layoutParams.gravity = 49;
        addView(bubbleBarHandleView, layoutParams);
        setBackgroundColor((context.getResources().getConfiguration().uiMode & 48) == 32 ? DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT : -1);
        setElevation(1.0f);
    }
}
