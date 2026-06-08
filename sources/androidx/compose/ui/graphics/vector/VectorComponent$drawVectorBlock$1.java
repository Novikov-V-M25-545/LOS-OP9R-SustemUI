package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class VectorComponent$drawVectorBlock$1 extends Lambda implements Function1 {
    final /* synthetic */ VectorComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorComponent$drawVectorBlock$1(VectorComponent vectorComponent) {
        super(1);
        this.this$0 = vectorComponent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DrawScope drawScope = (DrawScope) obj;
        VectorComponent vectorComponent = this.this$0;
        GroupComponent groupComponent = vectorComponent.root;
        float f = vectorComponent.rootScaleX;
        float f2 = vectorComponent.rootScaleY;
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.transform.m490scale0AR0LA0(f, f2, 0L);
            groupComponent.draw(drawScope);
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            throw th;
        }
    }
}
