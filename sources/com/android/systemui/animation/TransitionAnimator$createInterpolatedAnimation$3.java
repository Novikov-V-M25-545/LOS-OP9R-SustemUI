package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionAnimator$createInterpolatedAnimation$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionAnimator.Controller $controller;
    public /* synthetic */ boolean $drawHole;
    public /* synthetic */ Ref$IntRef $endBottom;
    public /* synthetic */ Ref$FloatRef $endBottomCornerRadius;
    public /* synthetic */ Ref$FloatRef $endCenterX;
    public /* synthetic */ Ref$IntRef $endLeft;
    public /* synthetic */ Ref$IntRef $endRight;
    public /* synthetic */ Ref$ObjectRef $endState;
    public /* synthetic */ Ref$IntRef $endTop;
    public /* synthetic */ Ref$FloatRef $endTopCornerRadius;
    public /* synthetic */ Ref$IntRef $endWidth;
    public /* synthetic */ boolean $moveBackgroundLayerWhenAppVisibilityChanges;
    public /* synthetic */ Ref$BooleanRef $movedBackgroundLayer;
    public /* synthetic */ View $openingWindowSyncView;
    public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
    public /* synthetic */ Function0 $shouldFadeWindowBackgroundLayer;
    public /* synthetic */ int $startBottom;
    public /* synthetic */ float $startBottomCornerRadius;
    public /* synthetic */ float $startCenterX;
    public /* synthetic */ int $startTop;
    public /* synthetic */ float $startTopCornerRadius;
    public /* synthetic */ int $startWidth;
    public /* synthetic */ TransitionAnimator.State $state;
    public /* synthetic */ View $transitionContainer;
    public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
    public /* synthetic */ GradientDrawable $windowBackgroundLayer;
    public /* synthetic */ TransitionAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View transitionContainer;
        Ref$ObjectRef ref$ObjectRef = this.$endState;
        Ref$IntRef ref$IntRef = this.$endTop;
        Ref$IntRef ref$IntRef2 = this.$endBottom;
        Ref$IntRef ref$IntRef3 = this.$endLeft;
        Ref$IntRef ref$IntRef4 = this.$endRight;
        Ref$FloatRef ref$FloatRef = this.$endTopCornerRadius;
        Ref$FloatRef ref$FloatRef2 = this.$endBottomCornerRadius;
        Ref$FloatRef ref$FloatRef3 = this.$endCenterX;
        Ref$IntRef ref$IntRef5 = this.$endWidth;
        int i = ref$IntRef.element;
        TransitionAnimator.State state = (TransitionAnimator.State) ref$ObjectRef.element;
        int i2 = state.top;
        if (i != i2 || ref$IntRef2.element != state.bottom || ref$IntRef3.element != state.left || ref$IntRef4.element != state.right || ref$FloatRef.element != state.topCornerRadius || ref$FloatRef2.element != state.bottomCornerRadius) {
            ref$IntRef.element = i2;
            ref$IntRef2.element = state.bottom;
            ref$IntRef3.element = state.left;
            int i3 = state.right;
            ref$IntRef4.element = i3;
            int i4 = ref$IntRef3.element;
            ref$FloatRef3.element = (i4 + i3) / 2.0f;
            ref$IntRef5.element = i3 - i4;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float interpolation = this.this$0.interpolators.positionInterpolator.getInterpolation(animatedFraction);
        float fLerp = MathUtils.lerp(this.$startCenterX, this.$endCenterX.element, this.this$0.interpolators.positionXInterpolator.getInterpolation(animatedFraction));
        float fLerp2 = MathUtils.lerp(this.$startWidth, this.$endWidth.element, interpolation) / 2.0f;
        this.$state.top = MathKt.roundToInt(MathUtils.lerp(this.$startTop, this.$endTop.element, interpolation));
        this.$state.bottom = MathKt.roundToInt(MathUtils.lerp(this.$startBottom, this.$endBottom.element, interpolation));
        this.$state.left = MathKt.roundToInt(fLerp - fLerp2);
        this.$state.right = MathKt.roundToInt(fLerp + fLerp2);
        this.$state.topCornerRadius = MathUtils.lerp(this.$startTopCornerRadius, this.$endTopCornerRadius.element, interpolation);
        this.$state.bottomCornerRadius = MathUtils.lerp(this.$startBottomCornerRadius, this.$endBottomCornerRadius.element, interpolation);
        this.$state.visible = TransitionAnimator.checkVisibility(this.this$0.timings, animatedFraction, this.$controller.isLaunching());
        Ref$BooleanRef ref$BooleanRef = this.$movedBackgroundLayer;
        if (!ref$BooleanRef.element) {
            ref$BooleanRef.element = TransitionAnimator.maybeMoveBackgroundLayer(this.$controller, this.$state, this.$windowBackgroundLayer, this.$transitionContainer, this.$transitionContainerOverlay, this.$openingWindowSyncView, this.$openingWindowSyncViewOverlay, this.$moveBackgroundLayerWhenAppVisibilityChanges);
        }
        if (this.$movedBackgroundLayer.element) {
            transitionContainer = this.$openingWindowSyncView;
            transitionContainer.getClass();
        } else {
            transitionContainer = this.$controller.getTransitionContainer();
        }
        this.this$0.applyStateToWindowBackgroundLayer(this.$windowBackgroundLayer, this.$state, animatedFraction, transitionContainer, this.$shouldFadeWindowBackgroundLayer, this.$drawHole, this.$controller.isLaunching(), false);
        this.$controller.onTransitionAnimationProgress(this.$state, interpolation, animatedFraction);
    }
}
