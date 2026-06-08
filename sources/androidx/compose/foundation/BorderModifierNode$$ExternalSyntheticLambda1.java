package androidx.compose.foundation;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BorderModifierNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SolidColor f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ Stroke f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        boolean z = this.f$0;
        SolidColor solidColor = this.f$1;
        long j2 = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        long j3 = this.f$5;
        long j4 = this.f$6;
        Stroke stroke = this.f$7;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        if (z) {
            DrawScope.m499drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor, 0L, 0L, j2, 0.0f, null, 246);
        } else if (Float.intBitsToFloat((int) (j2 >> 32)) < f) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)) - f2;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L)) - f2;
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
            long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                canvasDrawScope$drawContext$1.transform.m488clipRectN_I0leg(f2, f2, fIntBitsToFloat, fIntBitsToFloat2, 0);
                j = jM485getSizeNHjbRc;
            } catch (Throwable th) {
                th = th;
                j = jM485getSizeNHjbRc;
            }
            try {
                DrawScope.m499drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor, 0L, 0L, j2, 0.0f, null, 246);
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
            } catch (Throwable th2) {
                th = th2;
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                throw th;
            }
        } else {
            DrawScope.m499drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor, j3, j4, BorderKt.m36shrinkKibmq7A(f, j2), 0.0f, stroke, 208);
        }
        return Unit.INSTANCE;
    }
}
