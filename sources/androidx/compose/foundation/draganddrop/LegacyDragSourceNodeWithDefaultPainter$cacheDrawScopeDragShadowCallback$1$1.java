package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class LegacyDragSourceNodeWithDefaultPainter$cacheDrawScopeDragShadowCallback$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        CacheDrawScopeDragShadowCallback cacheDrawScopeDragShadowCallback = (CacheDrawScopeDragShadowCallback) this.receiver;
        cacheDrawScopeDragShadowCallback.getClass();
        GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
        CacheDrawScope.m348recordTdoYBX4$default(cacheDrawScope, graphicsLayerObtainGraphicsLayer, new CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda0());
        cacheDrawScopeDragShadowCallback.graphicsLayer = graphicsLayerObtainGraphicsLayer;
        CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1 cacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1 = new CacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1();
        cacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1.f$0 = cacheDrawScopeDragShadowCallback;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(cacheDrawScopeDragShadowCallback$$ExternalSyntheticLambda1);
    }
}
