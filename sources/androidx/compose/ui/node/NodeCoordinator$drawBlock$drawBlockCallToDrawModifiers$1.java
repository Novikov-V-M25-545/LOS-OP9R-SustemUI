package androidx.compose.ui.node;

import androidx.compose.ui.graphics.Canvas;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1 extends Lambda implements Function0 {
    final /* synthetic */ NodeCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(NodeCoordinator nodeCoordinator) {
        super(0);
        this.this$0 = nodeCoordinator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NodeCoordinator nodeCoordinator = this.this$0;
        Canvas canvas = nodeCoordinator.drawBlockCanvas;
        canvas.getClass();
        nodeCoordinator.drawContainedDrawModifiers(canvas, this.this$0.drawBlockParentLayer);
        return Unit.INSTANCE;
    }
}
