package com.android.systemui.navigationbar.gestural;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.MathUtils;
import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.navigationbar.gestural.EdgePanelParams;
import java.util.Set;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackPanel extends View {
    public Set allAnimatedFloat;
    public AnimatedFloat arrowAlpha;
    public Paint arrowBackgroundPaint;
    public RectF arrowBackgroundRect;
    public AnimatedFloat arrowHeight;
    public AnimatedFloat arrowLength;
    public Paint arrowPaint;
    public Path arrowPath;
    public boolean arrowsPointLeft;
    public AnimatedFloat backgroundAlpha;
    public AnimatedFloat backgroundEdgeCornerRadius;
    public AnimatedFloat backgroundFarCornerRadius;
    public AnimatedFloat backgroundHeight;
    public AnimatedFloat backgroundWidth;
    public AnimatedFloat horizontalTranslation;
    public boolean isLeftPanel;
    public LatencyTracker latencyTracker;
    public AnimatedFloat scale;
    public AnimatedFloat scalePivotX;
    public boolean trackingBackArrowLatency;
    public boolean triggerLongSwipe;
    public AnimatedFloat verticalTranslation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimatedFloat {
        public final SpringAnimation animation;
        public float pos;
        public float restingPosition;

        public /* synthetic */ AnimatedFloat(BackPanel backPanel, Float f, Float f2, int i) {
            this((i & 2) != 0 ? null : f, (i & 4) != 0 ? null : f2, (Float) null);
        }

        public static void stretchTo$default(AnimatedFloat animatedFloat, float f, Float f2, int i) {
            if ((i & 2) != 0) {
                f2 = null;
            }
            SpringAnimation springAnimation = animatedFloat.animation;
            if (f2 != null) {
                float fFloatValue = f2.floatValue();
                springAnimation.cancel();
                springAnimation.mVelocity = fFloatValue;
            }
            springAnimation.animateToFinalPosition(animatedFloat.restingPosition + f);
        }

        public final void setSpring(SpringForce springForce) {
            SpringAnimation springAnimation = this.animation;
            springAnimation.cancel();
            springAnimation.mSpring = springForce;
        }

        public final void snapTo(float f) {
            SpringAnimation springAnimation = this.animation;
            springAnimation.cancel();
            this.restingPosition = f;
            springAnimation.mSpring.mFinalPosition = f;
            if (this.pos == f) {
                return;
            }
            this.pos = f;
            BackPanel.this.invalidate();
        }

        public final void snapToRestingPosition() {
            snapTo(this.restingPosition);
        }

        public final void stretchBy(float f, Float f2) {
            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            float f3 = this.restingPosition;
            this.animation.animateToFinalPosition(f3 + ((fFloatValue - f3) * f));
        }

        public final void updateRestingPosition(Float f, boolean z) {
            if (f == null) {
                return;
            }
            float fFloatValue = f.floatValue();
            this.restingPosition = fFloatValue;
            if (z) {
                this.animation.animateToFinalPosition(fFloatValue);
            } else {
                snapTo(fFloatValue);
            }
        }

        public AnimatedFloat(Float f, Float f2, Float f3) {
            SpringAnimation springAnimation = new SpringAnimation(this, new BackPanel$AnimatedFloat$floatProp$1());
            springAnimation.mSpring = new SpringForce();
            if (f2 != null) {
                springAnimation.mMinValue = f2.floatValue();
            }
            if (f3 != null) {
                springAnimation.mMaxValue = f3.floatValue();
            }
            if (f != null) {
                springAnimation.setMinimumVisibleChange(f.floatValue());
            }
            this.animation = springAnimation;
        }
    }

    public static void setSpring$default(BackPanel backPanel, SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4, SpringForce springForce5, SpringForce springForce6, SpringForce springForce7, SpringForce springForce8, SpringForce springForce9, SpringForce springForce10, int i) {
        if ((i & 1) != 0) {
            springForce = null;
        }
        if ((i & 2) != 0) {
            springForce2 = null;
        }
        if ((i & 4) != 0) {
            springForce3 = null;
        }
        if ((i & 8) != 0) {
            springForce4 = null;
        }
        if ((i & 16) != 0) {
            springForce5 = null;
        }
        if ((i & 64) != 0) {
            springForce6 = null;
        }
        if ((i & 128) != 0) {
            springForce7 = null;
        }
        if ((i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
            springForce8 = null;
        }
        if ((i & 512) != 0) {
            springForce9 = null;
        }
        if ((i & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
            springForce10 = null;
        }
        if (springForce4 != null) {
            backPanel.arrowLength.setSpring(springForce4);
        }
        if (springForce5 != null) {
            backPanel.arrowHeight.setSpring(springForce5);
        }
        if (springForce6 != null) {
            backPanel.backgroundAlpha.setSpring(springForce6);
        }
        if (springForce7 != null) {
            backPanel.backgroundFarCornerRadius.setSpring(springForce7);
        }
        if (springForce8 != null) {
            backPanel.backgroundEdgeCornerRadius.setSpring(springForce8);
        }
        if (springForce3 != null) {
            backPanel.scale.setSpring(springForce3);
        }
        if (springForce9 != null) {
            backPanel.backgroundWidth.setSpring(springForce9);
        }
        if (springForce10 != null) {
            backPanel.backgroundHeight.setSpring(springForce10);
        }
        if (springForce != null) {
            backPanel.horizontalTranslation.setSpring(springForce);
        }
        if (springForce2 != null) {
            backPanel.verticalTranslation.setSpring(springForce2);
        } else {
            backPanel.getClass();
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.backgroundEdgeCornerRadius.pos;
        float f2 = this.backgroundFarCornerRadius.pos;
        float f3 = 2;
        float f4 = this.backgroundHeight.pos / f3;
        int width = getWidth();
        float f5 = this.backgroundWidth.pos;
        float f6 = this.scalePivotX.pos;
        canvas.save();
        if (!this.isLeftPanel) {
            canvas.scale(-1.0f, 1.0f, width / 2.0f, 0.0f);
        }
        canvas.translate(this.horizontalTranslation.pos, (getHeight() * 0.5f) + this.verticalTranslation.pos);
        float f7 = this.scale.pos;
        canvas.scale(f7, f7, f6, 0.0f);
        RectF rectF = this.arrowBackgroundRect;
        rectF.left = 0.0f;
        rectF.top = -f4;
        rectF.right = f5;
        rectF.bottom = f4;
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f2, f2, f, f}, Path.Direction.CW);
        Paint paint = this.arrowBackgroundPaint;
        float f8 = 255;
        paint.setAlpha((int) (this.backgroundAlpha.pos * f8));
        canvas.drawPath(path, paint);
        float f9 = this.arrowLength.pos;
        float f10 = this.arrowHeight.pos;
        canvas.translate((f5 - f9) / f3, 0.0f);
        if (!(this.arrowsPointLeft ^ this.isLeftPanel)) {
            canvas.scale(-1.0f, 1.0f, 0.0f, 0.0f);
            canvas.translate(-f9, 0.0f);
        }
        this.arrowPath.reset();
        float f11 = -f10;
        this.arrowPath.moveTo(f9, f11);
        this.arrowPath.lineTo(0.0f, 0.0f);
        this.arrowPath.lineTo(f9, f10);
        this.arrowPath.moveTo(f9, f11);
        if (this.triggerLongSwipe) {
            Path path2 = this.arrowPath;
            path2.addPath(path2, this.arrowPaint.getStrokeWidth() * 2.0f * (-1), 0.0f);
        }
        Path path3 = this.arrowPath;
        Paint paint2 = this.arrowPaint;
        paint2.setAlpha((int) (MathUtils.min(this.arrowAlpha.pos, this.backgroundAlpha.pos) * f8));
        if (this.isLeftPanel) {
            canvas.scale(-1.0f, 1.0f, f9 / 2.0f, f10 / 2.0f);
        }
        canvas.drawPath(path3, paint2);
        canvas.restore();
        if (this.trackingBackArrowLatency) {
            this.latencyTracker.onActionEnd(15);
            this.trackingBackArrowLatency = false;
        }
    }

    public final void popOffEdge(float f) {
        AnimatedFloat.stretchTo$default(this.scale, 0.0f, Float.valueOf((-0.8f) * f), 4);
        AnimatedFloat.stretchTo$default(this.horizontalTranslation, 0.0f, Float.valueOf(f * 200.0f), 4);
    }

    public final void setStretch(float f, float f2, float f3, float f4, float f5, float f6, float f7, EdgePanelParams.BackIndicatorDimens backIndicatorDimens) {
        this.horizontalTranslation.stretchBy(f, backIndicatorDimens.horizontalTranslation);
        AnimatedFloat animatedFloat = this.arrowLength;
        EdgePanelParams.ArrowDimens arrowDimens = backIndicatorDimens.arrowDimens;
        animatedFloat.stretchBy(f2, arrowDimens.length);
        this.arrowHeight.stretchBy(f2, arrowDimens.height);
        this.arrowAlpha.stretchBy(f3, Float.valueOf(arrowDimens.alpha));
        AnimatedFloat animatedFloat2 = this.backgroundAlpha;
        EdgePanelParams.BackgroundDimens backgroundDimens = backIndicatorDimens.backgroundDimens;
        animatedFloat2.stretchBy(1.0f, Float.valueOf(backgroundDimens.alpha));
        this.backgroundWidth.stretchBy(f4, backgroundDimens.width);
        this.backgroundHeight.stretchBy(f5, Float.valueOf(backgroundDimens.height));
        this.backgroundEdgeCornerRadius.stretchBy(f6, Float.valueOf(backgroundDimens.edgeCornerRadius));
        this.backgroundFarCornerRadius.stretchBy(f7, Float.valueOf(backgroundDimens.farCornerRadius));
    }
}
