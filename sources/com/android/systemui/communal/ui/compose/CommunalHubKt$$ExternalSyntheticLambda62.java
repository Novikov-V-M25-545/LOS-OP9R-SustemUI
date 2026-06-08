package com.android.systemui.communal.ui.compose;

import android.view.IWindowManager;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.util.DensityUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda62 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ SolidColor f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        SolidColor solidColor = this.f$1;
        float f2 = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        PaddingValuesImpl paddingValuesImpl = Dimensions.ButtonPadding;
        float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(Dp.m739constructorimpl(0));
        float f3 = -fMo58toPx0680j_4;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
        float f4 = fMo58toPx0680j_4 * 2;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) + f4;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) + f4)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        float fMo58toPx0680j_42 = drawScope.mo58toPx0680j_4(f);
        long jFloatToRawIntBits3 = Float.floatToRawIntBits(fMo58toPx0680j_42);
        long jFloatToRawIntBits4 = ((long) Float.floatToRawIntBits(fMo58toPx0680j_42)) & 4294967295L;
        IWindowManager iWindowManager = DensityUtils.windowManagerService;
        DrawScope.m499drawRoundRectZuiqVtQ$default(drawScope, solidColor, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits4 | (jFloatToRawIntBits3 << 32), f2, new Stroke(drawScope.mo58toPx0680j_4(DensityUtils.Companion.m960getAdjustedDpu2uoSUM(3)), 0.0f, 0, 0, null, 30), 192);
        return Unit.INSTANCE;
    }
}
