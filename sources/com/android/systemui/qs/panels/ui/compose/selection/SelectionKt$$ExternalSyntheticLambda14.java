package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        long j = this.f$1;
        Function0 function0 = this.f$2;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        float fMo58toPx0680j_4 = layoutNodeDrawScope.mo58toPx0680j_4(f);
        SolidColor solidColor = new SolidColor(j);
        float fMo58toPx0680j_42 = layoutNodeDrawScope.mo58toPx0680j_4(CommonTileDefaults.InactiveCornerRadius);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) & 4294967295L);
        float f2 = fMo58toPx0680j_4 / 2;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)) - fMo58toPx0680j_4;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L)) - fMo58toPx0680j_4;
        DrawScope.m499drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor, jFloatToRawIntBits2, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), jFloatToRawIntBits, ((Number) function0.invoke()).floatValue(), new Stroke(fMo58toPx0680j_4, 0.0f, 0, 0, null, 30), 192);
        return Unit.INSTANCE;
    }
}
