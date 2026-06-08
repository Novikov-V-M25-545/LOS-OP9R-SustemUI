package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BrightnessSliderKt$BrightnessSlider$trackIcon$1$1 implements Function4 {
    public /* synthetic */ MutableState $painter$delegate;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DrawScope drawScope = (DrawScope) obj;
        long j = ((Offset) obj2).packedValue;
        long j2 = ((Color) obj3).value;
        float fFloatValue = ((Number) obj4).floatValue();
        float f = drawScope.getLayoutDirection() == LayoutDirection.Rtl ? -1.0f : 1.0f;
        MutableState mutableState = this.$painter$delegate;
        long jMo503getCenterF1C5BW0 = drawScope.mo503getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.transform.m490scale0AR0LA0(f, 1.0f, jMo503getCenterF1C5BW0);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - drawScope.mo58toPx0680j_4(Dimensions.IconPadding);
            long j3 = Dimensions.IconSize;
            float fIntBitsToFloat2 = fIntBitsToFloat - Float.intBitsToFloat((int) (drawScope.mo59toSizeXkaWNTQ(j3) >> 32));
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j & 4294967295L));
            drawScope.getDrawContext().transform.translate(fIntBitsToFloat2, fIntBitsToFloat3);
            try {
                Painter painter = (Painter) mutableState.getValue();
                long jMo59toSizeXkaWNTQ = drawScope.mo59toSizeXkaWNTQ(j3);
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j2), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
                blendModeColorFilter.color = j2;
                blendModeColorFilter.blendMode = 5;
                VarHandle.storeStoreFence();
                painter.m511drawx_KDEd0(drawScope, jMo59toSizeXkaWNTQ, fFloatValue, blendModeColorFilter);
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
                return Unit.INSTANCE;
            } finally {
                drawScope.getDrawContext().transform.translate(-fIntBitsToFloat2, -fIntBitsToFloat3);
            }
        } catch (Throwable th) {
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            throw th;
        }
    }
}
