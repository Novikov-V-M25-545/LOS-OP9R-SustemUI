package com.android.systemui.util.animation;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.MathUtils;
import com.android.app.animation.Interpolators;
import com.android.systemui.media.controls.ui.controller.MediaViewController$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TransitionLayoutController {
    public TransitionViewState animationStartState;
    public ValueAnimator animator;
    public int currentHeight;
    public TransitionViewState currentState;
    public int currentWidth;
    public boolean isGutsAnimation;
    public MediaViewController$$ExternalSyntheticLambda0 sizeChangedListener;
    public TransitionViewState state;
    public TransitionLayout transitionLayout;

    public static TransitionViewState getGoneState(TransitionViewState transitionViewState, DisappearParameters disappearParameters, float f, TransitionViewState transitionViewState2) {
        disappearParameters.getClass();
        float fConstrain = MathUtils.constrain(MathUtils.map(0.0f, disappearParameters.disappearEnd, 0.0f, 1.0f, f), 0.0f, 1.0f);
        TransitionViewState transitionViewStateCopy = transitionViewState.copy(transitionViewState2);
        float f2 = transitionViewState.width;
        transitionViewStateCopy.width = (int) MathUtils.lerp(f2, disappearParameters.disappearSize.x * f2, fConstrain);
        float f3 = transitionViewState.height;
        transitionViewStateCopy.height = (int) MathUtils.lerp(f3, disappearParameters.disappearSize.y * f3, fConstrain);
        PointF pointF = transitionViewStateCopy.translation;
        float f4 = transitionViewState.width - transitionViewStateCopy.width;
        PointF pointF2 = disappearParameters.gonePivot;
        float f5 = f4 * pointF2.x;
        pointF.x = f5;
        float f6 = (transitionViewState.height - r0) * pointF2.y;
        pointF.y = f6;
        PointF pointF3 = transitionViewStateCopy.contentTranslation;
        PointF pointF4 = disappearParameters.contentTranslationFraction;
        pointF3.x = (pointF4.x - 1.0f) * f5;
        pointF3.y = (pointF4.y - 1.0f) * f6;
        transitionViewStateCopy.alpha = MathUtils.constrain(MathUtils.map(disappearParameters.fadeStartPosition, 1.0f, 1.0f, 0.0f, fConstrain), 0.0f, 1.0f);
        return transitionViewStateCopy;
    }

    public final void applyStateToLayout(TransitionViewState transitionViewState) {
        TransitionLayout transitionLayout = this.transitionLayout;
        if (transitionLayout != null) {
            transitionLayout.currentState = transitionViewState;
            transitionLayout.applyCurrentState();
        }
        int i = this.currentHeight;
        int i2 = transitionViewState.height;
        if (i == i2 && this.currentWidth == transitionViewState.width) {
            return;
        }
        this.currentHeight = i2;
        int i3 = transitionViewState.width;
        this.currentWidth = i3;
        MediaViewController$$ExternalSyntheticLambda0 mediaViewController$$ExternalSyntheticLambda0 = this.sizeChangedListener;
        if (mediaViewController$$ExternalSyntheticLambda0 != null) {
            mediaViewController$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i3), Integer.valueOf(this.currentHeight));
        }
    }

    public final TransitionViewState getInterpolatedState(TransitionViewState transitionViewState, TransitionViewState transitionViewState2, float f, TransitionViewState transitionViewState3) {
        WidgetState widgetState;
        TransitionLayout transitionLayout;
        int i;
        int i2;
        float fLerp;
        float fLerp2;
        float fLerp3;
        float f2;
        int i3;
        float f3;
        boolean z;
        boolean z2;
        float f4;
        float fLerp4;
        float map;
        TransitionLayoutController transitionLayoutController = this;
        TransitionViewState transitionViewState4 = transitionViewState3 == null ? new TransitionViewState() : transitionViewState3;
        TransitionLayout transitionLayout2 = transitionLayoutController.transitionLayout;
        if (transitionLayout2 == null) {
            return transitionViewState4;
        }
        int childCount = transitionLayout2.getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            int id = transitionLayout2.getChildAt(i4).getId();
            WidgetState widgetState2 = (WidgetState) transitionViewState4.widgetStates.get(Integer.valueOf(id));
            if (widgetState2 == null) {
                widgetState2 = new WidgetState(511);
            }
            WidgetState widgetState3 = (WidgetState) transitionViewState.widgetStates.get(Integer.valueOf(id));
            if (widgetState3 == null || (widgetState = (WidgetState) transitionViewState2.widgetStates.get(Integer.valueOf(id))) == null) {
                transitionLayout = transitionLayout2;
                i3 = childCount;
            } else {
                boolean z3 = widgetState3.gone;
                if (z3 != widgetState.gone) {
                    fLerp = 1.0f;
                    if (z3) {
                        i = widgetState.measureWidth;
                        i2 = widgetState.measureHeight;
                        if (transitionLayoutController.isGutsAnimation) {
                            transitionLayout = transitionLayout2;
                            map = MathUtils.map(0.286f, 1.0f, 0.0f, 1.0f, f);
                            f4 = 1.0f;
                            z2 = f < 0.286f;
                            fLerp4 = widgetState3.x;
                            fLerp3 = widgetState3.y;
                            f2 = map;
                            widgetState2.gone = z2;
                            fLerp2 = fLerp4;
                            i3 = childCount;
                            f3 = f4;
                        } else {
                            transitionLayout = transitionLayout2;
                            float map2 = MathUtils.map(0.8f, 1.0f, 0.0f, 1.0f, f);
                            z = f < 0.8f;
                            float f5 = widgetState.scale;
                            fLerp = MathUtils.lerp(f5 * 0.8f, f5, f);
                            z2 = z;
                            fLerp4 = MathUtils.lerp(widgetState3.x - (i / 2.0f), widgetState.x, f);
                            f4 = 1.0f;
                            fLerp3 = MathUtils.lerp(widgetState3.y - (i2 / 2.0f), widgetState.y, f);
                            f2 = map2;
                            widgetState2.gone = z2;
                            fLerp2 = fLerp4;
                            i3 = childCount;
                            f3 = f4;
                        }
                    } else {
                        transitionLayout = transitionLayout2;
                        i = widgetState3.measureWidth;
                        i2 = widgetState3.measureHeight;
                        if (transitionLayoutController.isGutsAnimation) {
                            fLerp = 1.0f;
                            map = MathUtils.map(0.0f, 0.355f, 0.0f, 1.0f, f);
                            z = f > 0.355f;
                            float f6 = widgetState.x;
                            fLerp3 = widgetState.y;
                            z2 = z;
                            f4 = 0.0f;
                            fLerp4 = f6;
                            f2 = map;
                            widgetState2.gone = z2;
                            fLerp2 = fLerp4;
                            i3 = childCount;
                            f3 = f4;
                        } else {
                            float map3 = MathUtils.map(0.0f, 0.19999999f, 0.0f, 1.0f, f);
                            z = f > 0.19999999f;
                            float f7 = widgetState3.scale;
                            float fLerp5 = MathUtils.lerp(f7, f7 * 0.8f, f);
                            z2 = z;
                            f4 = 0.0f;
                            fLerp4 = MathUtils.lerp(widgetState3.x, widgetState.x - (i / 2.0f), f);
                            fLerp3 = MathUtils.lerp(widgetState3.y, widgetState.y - (i2 / 2.0f), f);
                            f2 = map3;
                            fLerp = fLerp5;
                            widgetState2.gone = z2;
                            fLerp2 = fLerp4;
                            i3 = childCount;
                            f3 = f4;
                        }
                    }
                } else {
                    transitionLayout = transitionLayout2;
                    widgetState2.gone = z3;
                    i = widgetState.measureWidth;
                    i2 = widgetState.measureHeight;
                    fLerp = MathUtils.lerp(widgetState3.scale, widgetState.scale, f);
                    fLerp2 = MathUtils.lerp(widgetState3.x, widgetState.x, f);
                    fLerp3 = MathUtils.lerp(widgetState3.y, widgetState.y, f);
                    f2 = f;
                    i3 = childCount;
                    f3 = f2;
                }
                widgetState2.x = fLerp2;
                widgetState2.y = fLerp3;
                widgetState2.alpha = MathUtils.lerp(widgetState3.alpha, widgetState.alpha, f2);
                widgetState2.width = (int) MathUtils.lerp(widgetState3.width, widgetState.width, f3);
                widgetState2.height = (int) MathUtils.lerp(widgetState3.height, widgetState.height, f3);
                widgetState2.scale = fLerp;
                widgetState2.measureWidth = i;
                widgetState2.measureHeight = i2;
                transitionViewState4.widgetStates.put(Integer.valueOf(id), widgetState2);
            }
            i4++;
            transitionLayoutController = this;
            childCount = i3;
            transitionLayout2 = transitionLayout;
        }
        transitionViewState4.width = (int) MathUtils.lerp(transitionViewState.width, transitionViewState2.width, f);
        transitionViewState4.height = (int) MathUtils.lerp(transitionViewState.height, transitionViewState2.height, f);
        if (f == 0.0f) {
            transitionViewState4.measureWidth = transitionViewState.measureWidth;
            transitionViewState4.measureHeight = transitionViewState.measureHeight;
        } else {
            transitionViewState4.measureWidth = transitionViewState2.measureWidth;
            transitionViewState4.measureHeight = transitionViewState2.measureHeight;
        }
        transitionViewState4.translation.x = MathUtils.lerp(transitionViewState.translation.x, transitionViewState2.translation.x, f);
        transitionViewState4.translation.y = MathUtils.lerp(transitionViewState.translation.y, transitionViewState2.translation.y, f);
        transitionViewState4.alpha = MathUtils.lerp(transitionViewState.alpha, transitionViewState2.alpha, f);
        transitionViewState4.contentTranslation.x = MathUtils.lerp(transitionViewState.contentTranslation.x, transitionViewState2.contentTranslation.x, f);
        transitionViewState4.contentTranslation.y = MathUtils.lerp(transitionViewState.contentTranslation.y, transitionViewState2.contentTranslation.y, f);
        return transitionViewState4;
    }

    public final void setMeasureState(TransitionViewState transitionViewState) {
        TransitionLayout transitionLayout = this.transitionLayout;
        if (transitionLayout != null) {
            int i = transitionViewState.measureWidth;
            int i2 = transitionViewState.measureHeight;
            if (i == transitionLayout.desiredMeasureWidth && i2 == transitionLayout.desiredMeasureHeight) {
                return;
            }
            transitionLayout.desiredMeasureWidth = i;
            transitionLayout.desiredMeasureHeight = i2;
            if (transitionLayout.isInLayout()) {
                transitionLayout.forceLayout();
            } else {
                transitionLayout.requestLayout();
            }
        }
    }

    public final void setState(TransitionViewState transitionViewState, boolean z, boolean z2, long j, long j2, boolean z3) {
        this.isGutsAnimation = z3;
        boolean z4 = z2 && this.currentState.width != 0;
        this.state = transitionViewState.copy(null);
        if (z || this.transitionLayout == null) {
            this.animator.cancel();
            applyStateToLayout(this.state);
            this.currentState = transitionViewState.copy(this.currentState);
        } else {
            if (!z4) {
                if (this.animator.isRunning()) {
                    return;
                }
                applyStateToLayout(this.state);
                this.currentState = transitionViewState.copy(this.currentState);
                return;
            }
            this.animationStartState = this.currentState.copy(null);
            this.animator.setDuration(j);
            this.animator.setStartDelay(j2);
            this.animator.setInterpolator(this.isGutsAnimation ? Interpolators.LINEAR : Interpolators.FAST_OUT_SLOW_IN);
            this.animator.start();
        }
    }
}
