package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.KeyguardIndication;
import com.android.systemui.shared.R$styleable;
import com.android.systemui.shared.shadow.DoubleShadowIconDrawable;
import com.android.systemui.shared.shadow.DoubleShadowTextHelper;
import com.android.systemui.shared.shadow.DoubleShadowTextView$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.KeyguardIndicationController$$ExternalSyntheticLambda7;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class KeyguardIndicationTextView extends TextView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public DoubleShadowTextHelper.ShadowInfo mAmbientShadowInfo;
    public boolean mAnimationsEnabled;
    public DoubleShadowTextHelper.ShadowInfo mKeyShadowInfo;
    public KeyguardIndication mKeyguardIndicationInfo;
    public Animator mLastAnimator;
    public CharSequence mMessage;

    public KeyguardIndicationTextView(Context context) {
        this(context, (AttributeSet) null, 0, 14, 0);
        this.mAnimationsEnabled = true;
    }

    public final AnimatorSet getOutAnimator() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(!this.mAnimationsEnabled ? 0L : 167L);
        objectAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_LINEAR_IN);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.KeyguardIndicationTextView.3
            public boolean mCancelled = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.mCancelled = true;
                KeyguardIndicationTextView.this.setAlpha(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                boolean z;
                super.onAnimationEnd(animator);
                if (this.mCancelled) {
                    return;
                }
                KeyguardIndicationTextView keyguardIndicationTextView = KeyguardIndicationTextView.this;
                int i = KeyguardIndicationTextView.$r8$clinit;
                KeyguardIndication keyguardIndication = keyguardIndicationTextView.mKeyguardIndicationInfo;
                if (keyguardIndication != null) {
                    if (keyguardIndication.mBackground != null) {
                        keyguardIndicationTextView.setTextAppearance(R.style.TextAppearance_Keyguard_BottomArea_Button);
                    } else if (ColorUtils.calculateLuminance(keyguardIndication.mTextColor.getDefaultColor()) > 0.5d) {
                        keyguardIndicationTextView.setTextAppearance(R.style.TextAppearance_Keyguard_BottomArea_DoubleShadow);
                    } else {
                        keyguardIndicationTextView.setTextAppearance(R.style.TextAppearance_Keyguard_BottomArea);
                    }
                    keyguardIndicationTextView.setBackground(keyguardIndicationTextView.mKeyguardIndicationInfo.mBackground);
                    keyguardIndicationTextView.setTextColor(keyguardIndicationTextView.mKeyguardIndicationInfo.mTextColor);
                    keyguardIndicationTextView.setOnClickListener(keyguardIndicationTextView.mKeyguardIndicationInfo.mOnClickListener);
                    keyguardIndicationTextView.setClickable(keyguardIndicationTextView.mKeyguardIndicationInfo.mOnClickListener != null);
                    keyguardIndicationTextView.mKeyguardIndicationInfo.getClass();
                    keyguardIndicationTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                    z = keyguardIndicationTextView.mKeyguardIndicationInfo.mForceAccessibilityLiveRegionAssertive;
                } else {
                    z = false;
                }
                if (!z) {
                    keyguardIndicationTextView.setAccessibilityLiveRegion(0);
                }
                keyguardIndicationTextView.setText(keyguardIndicationTextView.mMessage);
                if (z) {
                    keyguardIndicationTextView.setAccessibilityLiveRegion(2);
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.TRANSLATION_Y, 0.0f, -((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.keyguard_indication_y_translation));
        objectAnimatorOfFloat2.setDuration(this.mAnimationsEnabled ? 167L : 0L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        DoubleShadowTextHelper.ShadowInfo shadowInfo = this.mKeyShadowInfo;
        if (shadowInfo == null) {
            shadowInfo = null;
        }
        DoubleShadowTextHelper.ShadowInfo shadowInfo2 = this.mAmbientShadowInfo;
        DoubleShadowTextHelper.ShadowInfo shadowInfo3 = shadowInfo2 != null ? shadowInfo2 : null;
        DoubleShadowTextView$$ExternalSyntheticLambda0 doubleShadowTextView$$ExternalSyntheticLambda0 = new DoubleShadowTextView$$ExternalSyntheticLambda0();
        doubleShadowTextView$$ExternalSyntheticLambda0.f$0 = this;
        doubleShadowTextView$$ExternalSyntheticLambda0.f$1 = canvas;
        VarHandle.storeStoreFence();
        DoubleShadowTextHelper.applyShadows(shadowInfo, shadowInfo3, this, canvas, doubleShadowTextView$$ExternalSyntheticLambda0);
    }

    public void setAnimationsEnabled(boolean z) {
        this.mAnimationsEnabled = z;
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(int i) {
        super.setTextAppearance(i);
        updateShadowDrawables(getContext().obtainStyledAttributes(i, R$styleable.DoubleShadowTextView));
    }

    public final void switchIndication(CharSequence charSequence, KeyguardIndication keyguardIndication, final KeyguardIndicationController$$ExternalSyntheticLambda7 keyguardIndicationController$$ExternalSyntheticLambda7) {
        this.mMessage = charSequence;
        this.mKeyguardIndicationInfo = keyguardIndication;
        AnimatorSet animatorSet = new AnimatorSet();
        final int i = 1;
        if (TextUtils.isEmpty(this.mMessage)) {
            Animator outAnimator = getOutAnimator();
            outAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.KeyguardIndicationTextView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    switch (i) {
                        case 2:
                            super.onAnimationCancel(animator);
                            ((KeyguardIndicationTextView) keyguardIndicationController$$ExternalSyntheticLambda7).setTranslationY(0.0f);
                            ((KeyguardIndicationTextView) keyguardIndicationController$$ExternalSyntheticLambda7).setAlpha(1.0f);
                            break;
                        default:
                            super.onAnimationCancel(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 0:
                            super.onAnimationEnd(animator);
                            Runnable runnable = (Runnable) keyguardIndicationController$$ExternalSyntheticLambda7;
                            if (runnable != null) {
                                runnable.run();
                            }
                            break;
                        case 1:
                            super.onAnimationEnd(animator);
                            Runnable runnable2 = (Runnable) keyguardIndicationController$$ExternalSyntheticLambda7;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }
            });
            animatorSet.play(outAnimator);
        } else {
            AnimatorSet animatorSet2 = new AnimatorSet();
            final int i2 = 0;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat.setStartDelay(!this.mAnimationsEnabled ? 0L : 150L);
            objectAnimatorOfFloat.setDuration(!this.mAnimationsEnabled ? 0L : 317L);
            objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
            final int i3 = 2;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.TRANSLATION_Y, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.keyguard_indication_y_translation), 0.0f);
            objectAnimatorOfFloat2.setDuration(this.mAnimationsEnabled ? 600L : 0L);
            objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.KeyguardIndicationTextView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    switch (i3) {
                        case 2:
                            super.onAnimationCancel(animator);
                            ((KeyguardIndicationTextView) this).setTranslationY(0.0f);
                            ((KeyguardIndicationTextView) this).setAlpha(1.0f);
                            break;
                        default:
                            super.onAnimationCancel(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i3) {
                        case 0:
                            super.onAnimationEnd(animator);
                            Runnable runnable = (Runnable) this;
                            if (runnable != null) {
                                runnable.run();
                            }
                            break;
                        case 1:
                            super.onAnimationEnd(animator);
                            Runnable runnable2 = (Runnable) this;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }
            });
            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.KeyguardIndicationTextView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    switch (i2) {
                        case 2:
                            super.onAnimationCancel(animator);
                            ((KeyguardIndicationTextView) keyguardIndicationController$$ExternalSyntheticLambda7).setTranslationY(0.0f);
                            ((KeyguardIndicationTextView) keyguardIndicationController$$ExternalSyntheticLambda7).setAlpha(1.0f);
                            break;
                        default:
                            super.onAnimationCancel(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i2) {
                        case 0:
                            super.onAnimationEnd(animator);
                            Runnable runnable = (Runnable) keyguardIndicationController$$ExternalSyntheticLambda7;
                            if (runnable != null) {
                                runnable.run();
                            }
                            break;
                        case 1:
                            super.onAnimationEnd(animator);
                            Runnable runnable2 = (Runnable) keyguardIndicationController$$ExternalSyntheticLambda7;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }
            });
            animatorSet.playSequentially(getOutAnimator(), animatorSet2);
        }
        Animator animator = this.mLastAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.mLastAnimator = animatorSet;
        animatorSet.start();
    }

    public final void updateShadowDrawables(TypedArray typedArray) {
        try {
            this.mKeyShadowInfo = new DoubleShadowTextHelper.ShadowInfo(typedArray.getDimension(7, 0.0f), typedArray.getDimension(8, 0.0f), typedArray.getDimension(9, 0.0f), typedArray.getFloat(6, 0.0f));
            this.mAmbientShadowInfo = new DoubleShadowTextHelper.ShadowInfo(typedArray.getDimension(1, 0.0f), typedArray.getDimension(2, 0.0f), typedArray.getDimension(3, 0.0f), typedArray.getFloat(0, 0.0f));
            int dimensionPixelSize = typedArray.getDimensionPixelSize(5, 0);
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(4, 0);
            typedArray.recycle();
            Drawable[] drawableArr = new Drawable[4];
            drawableArr[0] = null;
            drawableArr[1] = null;
            drawableArr[2] = null;
            drawableArr[3] = null;
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            int length = compoundDrawablesRelative.length;
            for (int i = 0; i < length; i++) {
                Drawable drawable = compoundDrawablesRelative[i];
                if (drawable != null) {
                    DoubleShadowTextHelper.ShadowInfo shadowInfo = this.mKeyShadowInfo;
                    if (shadowInfo == null) {
                        shadowInfo = null;
                    }
                    DoubleShadowTextHelper.ShadowInfo shadowInfo2 = this.mAmbientShadowInfo;
                    if (shadowInfo2 == null) {
                        shadowInfo2 = null;
                    }
                    drawableArr[i] = new DoubleShadowIconDrawable(shadowInfo, shadowInfo2, drawable, dimensionPixelSize, dimensionPixelSize2);
                }
            }
            setCompoundDrawablesRelative(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
        } catch (Throwable th) {
            typedArray.recycle();
            throw th;
        }
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        this.mAnimationsEnabled = true;
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
        this.mAnimationsEnabled = true;
    }

    public /* synthetic */ KeyguardIndicationTextView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0, false);
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet, int i, int i2, boolean z) {
        super(context, attributeSet, i, i2);
        updateShadowDrawables(context.obtainStyledAttributes(attributeSet, R$styleable.DoubleShadowTextView, i, i2));
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, false);
        this.mAnimationsEnabled = true;
    }
}
