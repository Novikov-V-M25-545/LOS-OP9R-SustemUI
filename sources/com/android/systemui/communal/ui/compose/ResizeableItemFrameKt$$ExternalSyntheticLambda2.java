package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ AnchoredDraggableState f$0;
    public /* synthetic */ SolidColor f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnchoredDraggableState anchoredDraggableState = this.f$0;
        SolidColor solidColor = this.f$1;
        float f = this.f$2;
        Function0 function0 = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        if (anchoredDraggableState.getAnchors().size > 1) {
            float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(f);
            float f2 = 2;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) / f2;
            DrawScope.m491drawCircleV9BoPsw$default(drawScope, solidColor, fMo58toPx0680j_4, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) / f2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), ((Number) function0.invoke()).floatValue(), 112);
        }
        return Unit.INSTANCE;
    }
}
