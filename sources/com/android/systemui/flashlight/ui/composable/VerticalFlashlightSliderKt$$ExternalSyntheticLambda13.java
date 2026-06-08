package com.android.systemui.flashlight.ui.composable;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.material3.SliderState;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderState f$0;

    public /* synthetic */ VerticalFlashlightSliderKt$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SliderState sliderState = this.f$0;
        switch (i) {
            case 0:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                float coercedValueAsFraction = sliderState.getCoercedValueAsFraction() * Float.intBitsToFloat((int) (layoutNodeDrawScope.canvasDrawScope.mo504getSizeNHjbRc() >> 32));
                float f = Specs.THUMB_CENTER_TO_GAP_OUTSIDE;
                float fMo58toPx0680j_4 = coercedValueAsFraction - layoutNodeDrawScope.mo58toPx0680j_4(f);
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L));
                float fMo58toPx0680j_42 = layoutNodeDrawScope.mo58toPx0680j_4(f) + (sliderState.getCoercedValueAsFraction() * Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)));
                CanvasDrawScope$drawContext$1 drawContext = layoutNodeDrawScope.getDrawContext();
                long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    drawContext.transform.m488clipRectN_I0leg(fMo58toPx0680j_4, 0.0f, fMo58toPx0680j_42, fIntBitsToFloat, 0);
                    layoutNodeDrawScope.drawContent();
                } finally {
                    SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
                }
                break;
            default:
                Float fValueOf = Float.valueOf((sliderState.getCoercedValueAsFraction() * (-0.88f)) + 1);
                VerticalFlashlightSliderMotionTestKeys.INSTANCE.getClass();
                ((MotionTestValuesProviderNode.AnonymousClass1) obj).exportAs(fValueOf, VerticalFlashlightSliderMotionTestKeys.TrackEndAlpha);
                break;
        }
        return Unit.INSTANCE;
    }
}
