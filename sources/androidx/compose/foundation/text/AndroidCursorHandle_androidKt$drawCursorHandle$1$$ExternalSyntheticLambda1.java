package androidx.compose.foundation.text;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidCursorHandle_androidKt$drawCursorHandle$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ AndroidImageBitmap f$1;
    public /* synthetic */ BlendModeColorFilter f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        AndroidImageBitmap androidImageBitmap = this.f$1;
        BlendModeColorFilter blendModeColorFilter = this.f$2;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
        long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = canvasDrawScope$drawContext$1.transform;
            canvasDrawScopeKt$asDrawTransform$1.translate(f, 0.0f);
            canvasDrawScopeKt$asDrawTransform$1.m489rotateUv8p0NA(45.0f, 0L);
            canvasDrawScope.m477drawImagegbVJVH8(androidImageBitmap, blendModeColorFilter);
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
            throw th;
        }
    }
}
