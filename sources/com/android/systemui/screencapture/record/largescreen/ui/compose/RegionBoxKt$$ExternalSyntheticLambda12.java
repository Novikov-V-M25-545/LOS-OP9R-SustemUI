package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda12 implements Function1 {
    public /* synthetic */ long f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        DrawScope drawScope = (DrawScope) obj;
        float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(Dp.m739constructorimpl(6));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32));
        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
        float f = fMo58toPx0680j_4 / 2;
        float f2 = fIntBitsToFloat - f;
        androidPathPath.moveTo(f2, f);
        androidPathPath.lineTo(f, f);
        androidPathPath.lineTo(f, f2);
        DrawScope.m496drawPathLG529CI$default(drawScope, androidPathPath, j, new Stroke(fMo58toPx0680j_4, 0.0f, 1, 1, null, 18), 52);
        return Unit.INSTANCE;
    }
}
