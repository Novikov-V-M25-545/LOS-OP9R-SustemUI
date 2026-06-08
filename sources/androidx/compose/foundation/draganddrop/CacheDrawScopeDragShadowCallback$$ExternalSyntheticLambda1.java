package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ CacheDrawScopeDragShadowCallback f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GraphicsLayer graphicsLayer = this.f$0.graphicsLayer;
        graphicsLayer.getClass();
        GraphicsLayerKt.drawLayer((ContentDrawScope) obj, graphicsLayer);
        return Unit.INSTANCE;
    }
}
