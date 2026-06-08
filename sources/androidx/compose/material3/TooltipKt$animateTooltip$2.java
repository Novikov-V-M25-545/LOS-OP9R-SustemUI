package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TooltipKt$animateTooltip$2 implements Function3 {
    public /* synthetic */ Transition $transition;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        Transition transition = this.$transition;
        composer.startReplaceGroup(-1498516085);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:886)");
        }
        FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composer);
        FiniteAnimationSpec finiteAnimationSpecValue2 = MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composer);
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        Object currentState = transition.getCurrentState();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.targetState$delegate;
        boolean zBooleanValue = ((Boolean) currentState).booleanValue();
        composer.startReplaceGroup(-1553362193);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:893)");
        }
        float f = zBooleanValue ? 1.0f : 0.8f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf = Float.valueOf(f);
        boolean zBooleanValue2 = ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
        composer.startReplaceGroup(-1553362193);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:893)");
        }
        float f2 = zBooleanValue2 ? 1.0f : 0.8f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf2 = Float.valueOf(f2);
        transition.getSegment();
        composer.startReplaceGroup(386845748);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:890)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transition, fValueOf, fValueOf2, finiteAnimationSpecValue, twoWayConverterImpl, composer, 196608);
        boolean zBooleanValue3 = ((Boolean) transition.getCurrentState()).booleanValue();
        composer.startReplaceGroup(2073045083);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:901)");
        }
        float f3 = zBooleanValue3 ? 1.0f : 0.0f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf3 = Float.valueOf(f3);
        boolean zBooleanValue4 = ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
        composer.startReplaceGroup(2073045083);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:901)");
        }
        float f4 = zBooleanValue4 ? 1.0f : 0.0f;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf4 = Float.valueOf(f4);
        transition.getSegment();
        composer.startReplaceGroup(-281714272);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:898)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Modifier modifierM446graphicsLayerAp8cVGQ$default = GraphicsLayerModifierKt.m446graphicsLayerAp8cVGQ$default(modifier, ((Number) transitionAnimationStateCreateTransitionAnimation.value$delegate.getValue()).floatValue(), ((Number) transitionAnimationStateCreateTransitionAnimation.value$delegate.getValue()).floatValue(), ((Number) TransitionKt.createTransitionAnimation(transition, fValueOf3, fValueOf4, finiteAnimationSpecValue2, twoWayConverterImpl, composer, 196608).value$delegate.getValue()).floatValue(), 0.0f, null, 131064);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM446graphicsLayerAp8cVGQ$default;
    }
}
