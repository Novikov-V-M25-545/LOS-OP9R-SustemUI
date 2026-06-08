package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda20 implements Function1 {
    public /* synthetic */ Constraints f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Constraints constraints = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        Placeable placeable = this.f$3;
        float fM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(constraints.value) / 2.0f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Constraints.m726getMaxWidthimpl(constraints.value) - fM725getMaxHeightimpl)) << 32) | (((long) Float.floatToRawIntBits(fM725getMaxHeightimpl)) & 4294967295L);
        double dFloatValue = ((Number) function0.invoke()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) + (((float) Math.cos(dFloatValue)) * fM725getMaxHeightimpl);
        long jM384plusMKHz9U = Offset.m384plusMKHz9U((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) + (fM725getMaxHeightimpl * ((float) Math.sin(dFloatValue))))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), ((Offset) function02.invoke()).packedValue);
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeable, MathKt.roundToInt(Float.intBitsToFloat((int) (jM384plusMKHz9U >> 32))) - (placeable.width / 2), MathKt.roundToInt(Float.intBitsToFloat((int) (jM384plusMKHz9U & 4294967295L))) - (placeable.height / 2), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
