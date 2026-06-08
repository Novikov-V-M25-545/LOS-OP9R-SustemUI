package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.math.MathUtils;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.progressindicator.DrawingDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeterminateDrawable extends DrawableWithAnimatedVisibilityChange {
    public static final AnonymousClass1 INDICATOR_LENGTH_IN_LEVEL = new AnonymousClass1();
    public final DrawingDelegate.ActiveIndicator activeIndicator;
    public ValueAnimator amplitudeAnimator;
    public TimeInterpolator amplitudeInterpolator;
    public TimeInterpolator amplitudeOffInterpolator;
    public TimeInterpolator amplitudeOnInterpolator;
    public final DrawingDelegate drawingDelegate;
    public boolean skipAnimationOnLevelChange;
    public final SpringAnimation springAnimation;
    public final SpringForce springForce;
    public float targetAmplitudeFraction;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.DeterminateDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((DeterminateDrawable) obj).activeIndicator.endFraction * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            DeterminateDrawable determinateDrawable = (DeterminateDrawable) obj;
            determinateDrawable.activeIndicator.endFraction = f / 10000.0f;
            determinateDrawable.invalidateSelf();
            int i = (int) f;
            if (determinateDrawable.baseSpec.hasWavyEffect(true)) {
                if (determinateDrawable.amplitudeAnimator == null) {
                    Context context = determinateDrawable.context;
                    TimeInterpolator timeInterpolator = AnimationUtils.LINEAR_INTERPOLATOR;
                    determinateDrawable.amplitudeOnInterpolator = MotionUtils.resolveThemeInterpolator(context, R.attr.motionEasingStandardInterpolator, timeInterpolator);
                    determinateDrawable.amplitudeOffInterpolator = MotionUtils.resolveThemeInterpolator(determinateDrawable.context, R.attr.motionEasingEmphasizedAccelerateInterpolator, timeInterpolator);
                    ValueAnimator valueAnimator = new ValueAnimator();
                    determinateDrawable.amplitudeAnimator = valueAnimator;
                    valueAnimator.setDuration(500L);
                    determinateDrawable.amplitudeAnimator.setFloatValues(0.0f, 1.0f);
                    determinateDrawable.amplitudeAnimator.setInterpolator(null);
                    ValueAnimator valueAnimator2 = determinateDrawable.amplitudeAnimator;
                    DeterminateDrawable$$ExternalSyntheticLambda1 determinateDrawable$$ExternalSyntheticLambda1 = new DeterminateDrawable$$ExternalSyntheticLambda1();
                    determinateDrawable$$ExternalSyntheticLambda1.f$0 = determinateDrawable;
                    VarHandle.storeStoreFence();
                    valueAnimator2.addUpdateListener(determinateDrawable$$ExternalSyntheticLambda1);
                }
                float f2 = i;
                float f3 = (f2 < 1000.0f || f2 > 9000.0f) ? 0.0f : 1.0f;
                if (f3 == determinateDrawable.targetAmplitudeFraction) {
                    if (determinateDrawable.amplitudeAnimator.isRunning()) {
                        return;
                    }
                    determinateDrawable.activeIndicator.amplitudeFraction = f3;
                    determinateDrawable.invalidateSelf();
                    return;
                }
                if (determinateDrawable.amplitudeAnimator.isRunning()) {
                    determinateDrawable.amplitudeAnimator.cancel();
                }
                determinateDrawable.targetAmplitudeFraction = f3;
                if (f3 == 1.0f) {
                    determinateDrawable.amplitudeInterpolator = determinateDrawable.amplitudeOnInterpolator;
                    determinateDrawable.amplitudeAnimator.start();
                } else {
                    determinateDrawable.amplitudeInterpolator = determinateDrawable.amplitudeOffInterpolator;
                    determinateDrawable.amplitudeAnimator.reverse();
                }
            }
        }
    }

    public DeterminateDrawable(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec, DrawingDelegate drawingDelegate) {
        super(context, baseProgressIndicatorSpec);
        this.skipAnimationOnLevelChange = false;
        this.drawingDelegate = drawingDelegate;
        DrawingDelegate.ActiveIndicator activeIndicator = new DrawingDelegate.ActiveIndicator();
        this.activeIndicator = activeIndicator;
        activeIndicator.isDeterminate = true;
        SpringForce springForce = new SpringForce();
        this.springForce = springForce;
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(this, INDICATOR_LENGTH_IN_LEVEL);
        this.springAnimation = springAnimation;
        springAnimation.mSpring = springForce;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        DeterminateDrawable$$ExternalSyntheticLambda0 determinateDrawable$$ExternalSyntheticLambda0 = new DeterminateDrawable$$ExternalSyntheticLambda0();
        determinateDrawable$$ExternalSyntheticLambda0.f$0 = this;
        determinateDrawable$$ExternalSyntheticLambda0.f$1 = baseProgressIndicatorSpec;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(determinateDrawable$$ExternalSyntheticLambda0);
        if (baseProgressIndicatorSpec.hasWavyEffect(true) && baseProgressIndicatorSpec.waveSpeed != 0) {
            valueAnimator.start();
        }
        if (this.growFraction != 1.0f) {
            this.growFraction = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.clipBounds)) {
            canvas.save();
            DrawingDelegate drawingDelegate = this.drawingDelegate;
            Rect bounds = getBounds();
            float growFraction = getGrowFraction();
            boolean zIsShowing = isShowing();
            boolean zIsHiding = isHiding();
            drawingDelegate.spec.validateSpec();
            drawingDelegate.adjustCanvas(canvas, bounds, growFraction, zIsShowing, zIsHiding);
            this.activeIndicator.phaseFraction = getPhaseFraction();
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setAntiAlias(true);
            DrawingDelegate.ActiveIndicator activeIndicator = this.activeIndicator;
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
            activeIndicator.color = baseProgressIndicatorSpec.indicatorColors[0];
            int iClamp = baseProgressIndicatorSpec.indicatorTrackGapSize;
            if (iClamp > 0) {
                if (!(this.drawingDelegate instanceof LinearDrawingDelegate)) {
                    iClamp = (int) ((MathUtils.clamp(activeIndicator.endFraction, 0.0f, 0.01f) * iClamp) / 0.01f);
                }
                this.drawingDelegate.fillTrack(canvas, this.paint, this.activeIndicator.endFraction, 1.0f, this.baseSpec.trackColor, this.totalAlpha, iClamp);
            } else {
                this.drawingDelegate.fillTrack(canvas, this.paint, 0.0f, 1.0f, baseProgressIndicatorSpec.trackColor, this.totalAlpha, 0);
            }
            this.drawingDelegate.fillIndicator(canvas, this.paint, this.activeIndicator, this.totalAlpha);
            this.drawingDelegate.drawStopIndicator(this.baseSpec.indicatorColors[0], this.totalAlpha, canvas, this.paint);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.drawingDelegate.getPreferredHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.drawingDelegate.getPreferredWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.springAnimation.skipToEnd();
        this.activeIndicator.endFraction = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        float f = i;
        float f2 = (f < 1000.0f || f > 9000.0f) ? 0.0f : 1.0f;
        if (this.skipAnimationOnLevelChange) {
            this.springAnimation.skipToEnd();
            this.activeIndicator.endFraction = f / 10000.0f;
            invalidateSelf();
            this.activeIndicator.amplitudeFraction = f2;
            invalidateSelf();
        } else {
            SpringAnimation springAnimation = this.springAnimation;
            springAnimation.mValue = this.activeIndicator.endFraction * 10000.0f;
            springAnimation.mStartValueIsSet = true;
            springAnimation.animateToFinalPosition(f);
        }
        return true;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public final boolean setVisibleInternal(boolean z, boolean z2, boolean z3) {
        boolean visibleInternal = super.setVisibleInternal(z, z2, z3);
        AnimatorDurationScaleProvider animatorDurationScaleProvider = this.animatorDurationScaleProvider;
        ContentResolver contentResolver = this.context.getContentResolver();
        animatorDurationScaleProvider.getClass();
        float systemAnimatorDurationScale = AnimatorDurationScaleProvider.getSystemAnimatorDurationScale(contentResolver);
        if (systemAnimatorDurationScale == 0.0f) {
            this.skipAnimationOnLevelChange = true;
            return visibleInternal;
        }
        this.skipAnimationOnLevelChange = false;
        this.springForce.setStiffness(50.0f / systemAnimatorDurationScale);
        return visibleInternal;
    }
}
