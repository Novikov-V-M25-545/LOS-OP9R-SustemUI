package androidx.compose.foundation;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BorderModifierNode$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ BlendModeColorFilter f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rect = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        long j = this.f$2;
        BlendModeColorFilter blendModeColorFilter = this.f$3;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        float f = rect.left;
        float f2 = rect.top;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        canvasDrawScope.drawContext.transform.translate(f, f2);
        try {
            layoutNodeDrawScope.mo476drawImageAZ2fEMs((AndroidImageBitmap) ref$ObjectRef.element, 0L, j, (328 & 16) != 0 ? j : 0L, (328 & 32) != 0 ? 1.0f : 0.0f, blendModeColorFilter, (328 & 512) != 0 ? 1 : 0);
            canvasDrawScope.drawContext.transform.translate(-f, -f2);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            canvasDrawScope.drawContext.transform.translate(-f, -f2);
            throw th;
        }
    }
}
