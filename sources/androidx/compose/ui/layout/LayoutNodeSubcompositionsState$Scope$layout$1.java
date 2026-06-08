package androidx.compose.ui.layout;

import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState$Scope$layout$1 implements MeasureResult {
    public /* synthetic */ Map $alignmentLines;
    public /* synthetic */ int $height;
    public /* synthetic */ Function1 $placementBlock;
    public /* synthetic */ Function1 $rulers;
    public /* synthetic */ int $width;
    public /* synthetic */ LayoutNodeSubcompositionsState.Scope this$0;
    public /* synthetic */ LayoutNodeSubcompositionsState this$1;

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map getAlignmentLines() {
        return this.$alignmentLines;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int getHeight() {
        return this.$height;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Function1 getRulers() {
        return this.$rulers;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int getWidth() {
        return this.$width;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void placeChildren() {
        InnerNodeCoordinator.LookaheadDelegateImpl lookaheadDelegateImpl;
        Function1 function1 = this.$placementBlock;
        LayoutNode layoutNode = this.this$1.root;
        if (!this.this$0.isLookingAhead() || (lookaheadDelegateImpl = layoutNode.nodes.innerCoordinator.lookaheadDelegate) == null) {
            function1.invoke(layoutNode.nodes.innerCoordinator.placementScope);
        } else {
            function1.invoke(lookaheadDelegateImpl.placementScope);
        }
    }
}
