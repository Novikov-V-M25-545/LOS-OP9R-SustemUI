package com.android.keyguard;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import com.android.app.animation.Interpolators;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class BouncerKeyguardMessageArea extends KeyguardMessageArea {
    public final int DEFAULT_COLOR;
    public final long HIDE_DURATION_MILLIS;
    public final long SHOW_DURATION_MILLIS;
    public final AnimatorSet animatorSet;
    public ColorStateList mDefaultColorState;
    public ColorStateList mNextMessageColorState;
    public CharSequence textAboutToShow;

    public BouncerKeyguardMessageArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.DEFAULT_COLOR = -1;
        this.mNextMessageColorState = ColorStateList.valueOf(-1);
        this.animatorSet = new AnimatorSet();
        this.SHOW_DURATION_MILLIS = 150L;
        this.HIDE_DURATION_MILLIS = 200L;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.mStyleResId, new int[]{R.attr.textColor});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        this.mDefaultColorState = colorStateList;
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void onThemeChanged() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.mStyleResId, new int[]{R.attr.textColor});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(getContext().getColor(R.color.materialColorOnTertiaryFixed));
        }
        this.mDefaultColorState = colorStateList;
        update();
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void setMessage(final CharSequence charSequence, final boolean z) {
        if ((!Intrinsics.areEqual(charSequence, this.textAboutToShow) || charSequence == null) && !Intrinsics.areEqual(charSequence, getText())) {
            if (!z) {
                super.setMessage(charSequence, z);
                return;
            }
            this.textAboutToShow = charSequence;
            if (this.animatorSet.isRunning()) {
                this.animatorSet.cancel();
                this.textAboutToShow = null;
            }
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<BouncerKeyguardMessageArea, Float>) property, 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(this.HIDE_DURATION_MILLIS);
            objectAnimatorOfFloat.setInterpolator(Interpolators.STANDARD_ACCELERATE);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.keyguard.BouncerKeyguardMessageArea.setMessage.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    BouncerKeyguardMessageArea.super.setMessage(charSequence, z);
                }
            });
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<BouncerKeyguardMessageArea, Float>) property, 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(this.SHOW_DURATION_MILLIS);
            objectAnimatorOfFloat2.setInterpolator(Interpolators.STANDARD_DECELERATE);
            objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.keyguard.BouncerKeyguardMessageArea.setMessage.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    BouncerKeyguardMessageArea.this.textAboutToShow = null;
                }
            });
            this.animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.animatorSet.start();
        }
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void setNextMessageColor(ColorStateList colorStateList) {
        this.mNextMessageColorState = colorStateList;
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void updateTextColor() {
        ColorStateList colorStateList = this.mDefaultColorState;
        ColorStateList colorStateList2 = this.mNextMessageColorState;
        if (colorStateList2 != null) {
            int defaultColor = colorStateList2.getDefaultColor();
            int i = this.DEFAULT_COLOR;
            if (defaultColor != i) {
                colorStateList = this.mNextMessageColorState;
                ColorStateList colorStateListValueOf = this.mDefaultColorState;
                if (colorStateListValueOf == null) {
                    colorStateListValueOf = ColorStateList.valueOf(i);
                }
                this.mNextMessageColorState = colorStateListValueOf;
            }
        }
        setTextColor(colorStateList);
    }
}
