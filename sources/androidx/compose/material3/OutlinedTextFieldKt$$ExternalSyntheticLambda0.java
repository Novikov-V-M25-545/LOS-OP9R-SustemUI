package androidx.compose.material3;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ PaddingValues f$1;
    public /* synthetic */ Alignment.Horizontal f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        PaddingValues paddingValues = this.f$1;
        Alignment.Horizontal horizontal = this.f$2;
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        long j = ((Size) function0.invoke()).packedValue;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > 0.0f) {
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            float fMo58toPx0680j_4 = layoutNodeDrawScope.mo58toPx0680j_4(OutlinedTextFieldKt.OutlinedTextFieldInnerPadding);
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            float fAlign = horizontal.align(MathKt.roundToInt(fIntBitsToFloat), MathKt.roundToInt((Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32)) - r10) - layoutNodeDrawScope.mo58toPx0680j_4(paddingValues.mo114calculateRightPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()))), layoutNodeDrawScope.getLayoutDirection()) + layoutNodeDrawScope.mo58toPx0680j_4(paddingValues.mo113calculateLeftPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection()));
            float f = 2;
            float f2 = fIntBitsToFloat / f;
            float f3 = fAlign + f2;
            float f4 = (f3 - f2) - fMo58toPx0680j_4;
            float f5 = f4 < 0.0f ? 0.0f : f4;
            float f6 = f3 + f2 + fMo58toPx0680j_4;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32));
            float f7 = f6 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f6;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & j));
            float f8 = (-fIntBitsToFloat3) / f;
            float f9 = fIntBitsToFloat3 / f;
            CanvasDrawScope$drawContext$1 drawContext = layoutNodeDrawScope.getDrawContext();
            long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.transform.m488clipRectN_I0leg(f5, f8, f7, f9, 0);
                layoutNodeDrawScope.drawContent();
            } finally {
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            }
        } else {
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        }
        return Unit.INSTANCE;
    }
}
