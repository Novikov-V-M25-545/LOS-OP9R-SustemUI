package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ResizeableItemFrameViewModel f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ SolidColor f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$1;
        Function0 function0 = this.f$2;
        float f2 = this.f$3;
        float f3 = this.f$4;
        SolidColor solidColor = this.f$5;
        DrawScope drawScope = (DrawScope) obj;
        float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(f);
        float floatValue = resizeableItemFrameViewModel.topDragState.offset$delegate.getFloatValue();
        Float fValueOf = Float.valueOf(floatValue);
        if ((Float.floatToRawIntBits(floatValue) & Integer.MAX_VALUE) >= 2139095040) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        float floatValue2 = resizeableItemFrameViewModel.bottomDragState.offset$delegate.getFloatValue();
        Float fValueOf2 = (Float.floatToRawIntBits(floatValue2) & Integer.MAX_VALUE) < 2139095040 ? Float.valueOf(floatValue2) : null;
        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        float fFloatValue3 = ((Number) function0.invoke()).floatValue();
        float f4 = -fMo58toPx0680j_4;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue + f4)) & 4294967295L) | (((long) Float.floatToRawIntBits(f4)) << 32);
        float f5 = fMo58toPx0680j_4 * 2;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) + f5)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) + (-fFloatValue) + fFloatValue2 + f5)) & 4294967295L);
        float fMo58toPx0680j_42 = drawScope.mo58toPx0680j_4(f2);
        DrawScope.m499drawRoundRectZuiqVtQ$default(drawScope, solidColor, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) & 4294967295L), fFloatValue3, new Stroke(drawScope.mo58toPx0680j_4(f3), 0.0f, 0, 0, null, 30), 192);
        return Unit.INSTANCE;
    }
}
