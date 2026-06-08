package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DrawableWithAnimatedVisibilityChange extends Drawable implements Animatable2Compat {
    public static final AnonymousClass3 GROW_FRACTION = new AnonymousClass3(Float.class, "growFraction");
    public List animationCallbacks;
    public final BaseProgressIndicatorSpec baseSpec;
    public final Context context;
    public float growFraction;
    public ValueAnimator hideAnimator;
    public boolean ignoreCallbacks;
    public float mockGrowFraction;
    public boolean mockHideAnimationRunning;
    public boolean mockShowAnimationRunning;
    public ValueAnimator showAnimator;
    public int totalAlpha;
    public float mockPhaseFraction = -1.0f;
    public final Paint paint = new Paint();
    public final Rect clipBounds = new Rect();
    public AnimatorDurationScaleProvider animatorDurationScaleProvider = new AnimatorDurationScaleProvider();

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends Property {
        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((DrawableWithAnimatedVisibilityChange) obj).getGrowFraction());
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = (DrawableWithAnimatedVisibilityChange) obj;
            float fFloatValue = ((Float) obj2).floatValue();
            if (drawableWithAnimatedVisibilityChange.growFraction != fFloatValue) {
                drawableWithAnimatedVisibilityChange.growFraction = fFloatValue;
                drawableWithAnimatedVisibilityChange.invalidateSelf();
            }
        }
    }

    public DrawableWithAnimatedVisibilityChange(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec) {
        this.context = context;
        this.baseSpec = baseProgressIndicatorSpec;
        setAlpha(255);
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void clearAnimationCallbacks() {
        this.animationCallbacks.clear();
        this.animationCallbacks = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.totalAlpha;
    }

    public final float getGrowFraction() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
        if (baseProgressIndicatorSpec.showAnimationBehavior == 0 && baseProgressIndicatorSpec.hideAnimationBehavior == 0) {
            return 1.0f;
        }
        return (this.mockHideAnimationRunning || this.mockShowAnimationRunning) ? this.mockGrowFraction : this.growFraction;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final float getPhaseFraction() {
        float f = this.mockPhaseFraction;
        if (f > 0.0f) {
            return f;
        }
        boolean z = this instanceof DeterminateDrawable;
        if (this.baseSpec.hasWavyEffect(z) && this.baseSpec.waveSpeed != 0) {
            AnimatorDurationScaleProvider animatorDurationScaleProvider = this.animatorDurationScaleProvider;
            ContentResolver contentResolver = this.context.getContentResolver();
            animatorDurationScaleProvider.getClass();
            float systemAnimatorDurationScale = AnimatorDurationScaleProvider.getSystemAnimatorDurationScale(contentResolver);
            if (systemAnimatorDurationScale > 0.0f) {
                float fUptimeMillis = (SystemClock.uptimeMillis() % ((long) r6)) / ((int) ((((z ? this.baseSpec.wavelengthDeterminate : this.baseSpec.wavelengthIndeterminate) * 1000.0f) / this.baseSpec.waveSpeed) * systemAnimatorDurationScale));
                return fUptimeMillis < 0.0f ? (fUptimeMillis % 1.0f) + 1.0f : fUptimeMillis;
            }
        }
        return 0.0f;
    }

    public final boolean isHiding() {
        ValueAnimator valueAnimator = this.hideAnimator;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.mockHideAnimationRunning;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return isShowing() || isHiding();
    }

    public final boolean isShowing() {
        ValueAnimator valueAnimator = this.showAnimator;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.mockShowAnimationRunning;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (this.animationCallbacks == null) {
            this.animationCallbacks = new ArrayList();
        }
        if (this.animationCallbacks.contains(animationCallback)) {
            return;
        }
        this.animationCallbacks.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.totalAlpha = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setMockHideAnimationRunning(boolean z, float f) {
        this.mockHideAnimationRunning = z;
        this.mockGrowFraction = f;
    }

    public void setMockPhaseFraction(float f) {
        this.mockPhaseFraction = f;
    }

    public void setMockShowAnimationRunning(boolean z, float f) {
        this.mockShowAnimationRunning = z;
        this.mockGrowFraction = f;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return setVisible(z, z2, true);
    }

    public boolean setVisibleInternal(boolean z, boolean z2, boolean z3) {
        byte b = 0;
        if (this.showAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, GROW_FRACTION, 0.0f, 1.0f);
            this.showAnimator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.showAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
            ValueAnimator valueAnimator = this.showAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.showAnimator = valueAnimator;
            final byte b2 = b == true ? 1 : 0;
            valueAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.1
                public final /* synthetic */ DrawableWithAnimatedVisibilityChange this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (b2) {
                        case 1:
                            super.onAnimationEnd(animator);
                            DrawableWithAnimatedVisibilityChange.super.setVisible(false, false);
                            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = this.this$0;
                            List list = drawableWithAnimatedVisibilityChange.animationCallbacks;
                            if (list != null && !drawableWithAnimatedVisibilityChange.ignoreCallbacks) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((Animatable2Compat.AnimationCallback) it.next()).onAnimationEnd(drawableWithAnimatedVisibilityChange);
                                }
                                break;
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    switch (b2) {
                        case 0:
                            super.onAnimationStart(animator);
                            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = this.this$0;
                            List list = drawableWithAnimatedVisibilityChange.animationCallbacks;
                            if (list != null && !drawableWithAnimatedVisibilityChange.ignoreCallbacks) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((Animatable2Compat.AnimationCallback) it.next()).onAnimationStart(drawableWithAnimatedVisibilityChange);
                                }
                                break;
                            }
                            break;
                        default:
                            super.onAnimationStart(animator);
                            break;
                    }
                }
            });
        }
        final int i = 1;
        if (this.hideAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, GROW_FRACTION, 1.0f, 0.0f);
            this.hideAnimator = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.hideAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
            ValueAnimator valueAnimator2 = this.hideAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.hideAnimator = valueAnimator2;
            valueAnimator2.addListener(new AnimatorListenerAdapter(this) { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.1
                public final /* synthetic */ DrawableWithAnimatedVisibilityChange this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 1:
                            super.onAnimationEnd(animator);
                            DrawableWithAnimatedVisibilityChange.super.setVisible(false, false);
                            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = this.this$0;
                            List list = drawableWithAnimatedVisibilityChange.animationCallbacks;
                            if (list != null && !drawableWithAnimatedVisibilityChange.ignoreCallbacks) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((Animatable2Compat.AnimationCallback) it.next()).onAnimationEnd(drawableWithAnimatedVisibilityChange);
                                }
                                break;
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    switch (i) {
                        case 0:
                            super.onAnimationStart(animator);
                            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = this.this$0;
                            List list = drawableWithAnimatedVisibilityChange.animationCallbacks;
                            if (list != null && !drawableWithAnimatedVisibilityChange.ignoreCallbacks) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((Animatable2Compat.AnimationCallback) it.next()).onAnimationStart(drawableWithAnimatedVisibilityChange);
                                }
                                break;
                            }
                            break;
                        default:
                            super.onAnimationStart(animator);
                            break;
                    }
                }
            });
        }
        if (isVisible() || z) {
            ValueAnimator valueAnimator3 = z ? this.showAnimator : this.hideAnimator;
            ValueAnimator valueAnimator4 = z ? this.hideAnimator : this.showAnimator;
            if (!z3) {
                if (valueAnimator4.isRunning()) {
                    ValueAnimator[] valueAnimatorArr = new ValueAnimator[1];
                    boolean z4 = this.ignoreCallbacks;
                    this.ignoreCallbacks = true;
                    valueAnimator4.cancel();
                    this.ignoreCallbacks = z4;
                }
                if (valueAnimator3.isRunning()) {
                    valueAnimator3.end();
                } else {
                    ValueAnimator[] valueAnimatorArr2 = new ValueAnimator[1];
                    boolean z5 = this.ignoreCallbacks;
                    this.ignoreCallbacks = true;
                    valueAnimator3.end();
                    this.ignoreCallbacks = z5;
                }
                return super.setVisible(z, false);
            }
            if (!valueAnimator3.isRunning()) {
                boolean z6 = !z || super.setVisible(z, false);
                if (!z ? this.baseSpec.hideAnimationBehavior != 0 : this.baseSpec.showAnimationBehavior != 0) {
                    ValueAnimator[] valueAnimatorArr3 = new ValueAnimator[1];
                    boolean z7 = this.ignoreCallbacks;
                    this.ignoreCallbacks = true;
                    valueAnimator3.end();
                    this.ignoreCallbacks = z7;
                    return z6;
                }
                if (z2 || !valueAnimator3.isPaused()) {
                    valueAnimator3.start();
                    return z6;
                }
                valueAnimator3.resume();
                return z6;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        setVisibleInternal(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        setVisibleInternal(false, true, false);
    }

    public final boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.animationCallbacks;
        if (list == null || !list.contains(animationCallback)) {
            return false;
        }
        this.animationCallbacks.remove(animationCallback);
        if (!this.animationCallbacks.isEmpty()) {
            return true;
        }
        this.animationCallbacks = null;
        return true;
    }

    public final boolean setVisible(boolean z, boolean z2, boolean z3) {
        AnimatorDurationScaleProvider animatorDurationScaleProvider = this.animatorDurationScaleProvider;
        ContentResolver contentResolver = this.context.getContentResolver();
        animatorDurationScaleProvider.getClass();
        return setVisibleInternal(z, z2, z3 && AnimatorDurationScaleProvider.getSystemAnimatorDurationScale(contentResolver) > 0.0f);
    }
}
