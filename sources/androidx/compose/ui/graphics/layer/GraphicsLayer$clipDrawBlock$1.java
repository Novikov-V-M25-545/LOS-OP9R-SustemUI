package androidx.compose.ui.graphics.layer;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayer$clipDrawBlock$1 extends Lambda implements Function1 {
    final /* synthetic */ GraphicsLayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphicsLayer$clipDrawBlock$1(GraphicsLayer graphicsLayer) {
        super(1);
        this.this$0 = graphicsLayer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DrawScope drawScope = (DrawScope) obj;
        GraphicsLayer graphicsLayer = this.this$0;
        AndroidPath androidPath = graphicsLayer.outlinePath;
        if (graphicsLayer.usePathForClip && graphicsLayer.clip && androidPath != null) {
            CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
            long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.transform.m487clipPathmtrdDE(androidPath);
                graphicsLayer.drawWithChildTracking(drawScope);
            } finally {
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            }
        } else {
            graphicsLayer.drawWithChildTracking(drawScope);
        }
        return Unit.INSTANCE;
    }
}
