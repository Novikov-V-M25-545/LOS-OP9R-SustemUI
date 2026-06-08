package androidx.compose.material3;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DividerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        long j = this.f$1;
        DrawScope drawScope = (DrawScope) obj;
        float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(f);
        float f2 = 2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(drawScope.mo58toPx0680j_4(f) / f2)) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32));
        DrawScope.m494drawLineNGM6Ib0$default(drawScope, j, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(drawScope.mo58toPx0680j_4(f) / f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fMo58toPx0680j_4, 0.0f, 496);
        return Unit.INSTANCE;
    }
}
