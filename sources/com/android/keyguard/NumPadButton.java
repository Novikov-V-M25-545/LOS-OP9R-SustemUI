package com.android.keyguard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class NumPadButton extends AlphaOptimizedImageButton implements NumPadAnimationListener {
    public NumPadAnimator mAnimator;
    public int mDefaultDrawable;
    public int mDrawableForTransparentMode;
    public boolean mIsTransparentMode;
    public int mOrientation;
    public final int mStyleAttr;

    public NumPadButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDrawableForTransparentMode = 0;
        this.mDefaultDrawable = 0;
        this.mStyleAttr = attributeSet.getStyleAttribute();
        setupAnimator();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        this.mOrientation = configuration.orientation;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setTextEntryKey(true);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.onLayout(i5, i6);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        if (this.mAnimator == null || this.mOrientation == 2) {
            measuredWidth = (int) (measuredWidth * 0.66f);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredWidth);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        NumPadAnimator numPadAnimator;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            NumPadAnimator numPadAnimator2 = this.mAnimator;
            if (numPadAnimator2 != null) {
                numPadAnimator2.mExpandAnimatorSet.cancel();
                numPadAnimator2.mContractAnimatorSet.cancel();
                numPadAnimator2.mExpandAnimatorSet.start();
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (numPadAnimator = this.mAnimator) != null) {
            numPadAnimator.mExpandAnimatorSet.cancel();
            numPadAnimator.mContractAnimatorSet.cancel();
            numPadAnimator.mContractAnimatorSet.start();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void reloadColors() {
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.reloadColors(getContext());
        }
        ((VectorDrawable) getDrawable()).setTintList(ColorStateList.valueOf(getContext().getColor(this.mIsTransparentMode ? PinBouncerConstants.Color.actionWithAutoConfirm : PinBouncerConstants.Color.action)));
    }

    @Override // com.android.keyguard.NumPadAnimationListener
    public final void setProgress(float f) {
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.setProgress(f);
        }
    }

    public final void setupAnimator() {
        Drawable background = getBackground();
        if (background instanceof GradientDrawable) {
            this.mAnimator = new NumPadAnimator(getContext(), background.mutate(), this.mStyleAttr, null, getDrawable());
        } else {
            this.mAnimator = null;
        }
    }
}
