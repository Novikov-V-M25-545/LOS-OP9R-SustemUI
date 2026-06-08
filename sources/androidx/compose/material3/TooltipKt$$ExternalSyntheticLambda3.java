package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Density f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fMin;
        Function1 function1 = this.f$0;
        Density density = this.f$1;
        MutableState mutableState = this.f$2;
        long j = this.f$3;
        int i = this.f$4;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(((Constraints) obj3).value);
        int i2 = placeableMo549measureBRTryo0.width;
        int i3 = placeableMo549measureBRTryo0.height;
        float f = i2;
        float f2 = i3;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) function1.invoke(measureScope);
        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
        if (layoutCoordinates != null) {
            int iMo52roundToPx0680j_4 = density.mo52roundToPx0680j_4(DpSize.m745getHeightD9Ej5fM(j));
            int iMo52roundToPx0680j_42 = density.mo52roundToPx0680j_4(DpSize.m746getWidthD9Ej5fM(j));
            int iMo52roundToPx0680j_43 = density.mo52roundToPx0680j_4(TooltipKt.SpacingBetweenTooltipAndAnchor);
            Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
            boolean z = (rectBoundsInWindow.top - f2) - ((float) iMo52roundToPx0680j_43) < 0.0f;
            if (z) {
                f2 = 0.0f;
            }
            float f3 = rectBoundsInWindow.left;
            float f4 = rectBoundsInWindow.right;
            float f5 = 2;
            float f6 = (f3 + f4) / f5;
            float f7 = i;
            if (f < f7) {
                float f8 = f / f5;
                if (f6 - f8 < 0.0f) {
                    fMin = Math.max(f - f7, -f3);
                } else if (f6 + f8 > f7) {
                    fMin = Math.min(f - f4, 0.0f);
                } else {
                    f6 = f8;
                }
                f6 = fMin + f6;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
            if (z) {
                int i4 = (int) (jFloatToRawIntBits >> 32);
                int i5 = (int) (jFloatToRawIntBits & 4294967295L);
                androidPathPath.moveTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                float f9 = iMo52roundToPx0680j_42 / 2;
                androidPathPath.lineTo(Float.intBitsToFloat(i4) + f9, Float.intBitsToFloat(i5));
                androidPathPath.lineTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5) - iMo52roundToPx0680j_4);
                androidPathPath.lineTo(Float.intBitsToFloat(i4) - f9, Float.intBitsToFloat(i5));
                androidPathPath.close();
            } else {
                int i6 = (int) (jFloatToRawIntBits >> 32);
                int i7 = (int) (jFloatToRawIntBits & 4294967295L);
                androidPathPath.moveTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                float f10 = iMo52roundToPx0680j_42 / 2;
                androidPathPath.lineTo(Float.intBitsToFloat(i6) + f10, Float.intBitsToFloat(i7));
                androidPathPath.lineTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7) + iMo52roundToPx0680j_4);
                androidPathPath.lineTo(Float.intBitsToFloat(i6) - f10, Float.intBitsToFloat(i7));
                androidPathPath.close();
            }
            mutableState.setValue(androidPathPath);
        }
        TooltipKt$$ExternalSyntheticLambda4 tooltipKt$$ExternalSyntheticLambda4 = new TooltipKt$$ExternalSyntheticLambda4(0);
        tooltipKt$$ExternalSyntheticLambda4.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i2, i3, null, tooltipKt$$ExternalSyntheticLambda4, 4, null);
    }
}
