package androidx.compose.material3.internal;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChildSemanticsNode extends Modifier.Node implements SemanticsModifierNode {
    public ChildParentSemanticsKt$$ExternalSyntheticLambda0 properties;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        ChildSemanticsNode$$ExternalSyntheticLambda0 childSemanticsNode$$ExternalSyntheticLambda0 = new ChildSemanticsNode$$ExternalSyntheticLambda0();
        childSemanticsNode$$ExternalSyntheticLambda0.f$0 = semanticsConfiguration;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(this, ParentSemanticsNodeKey.INSTANCE, childSemanticsNode$$ExternalSyntheticLambda0);
        this.properties.getClass();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        TraversableNodeKt.traverseAncestors(this, ParentSemanticsNodeKey.INSTANCE, new ChildSemanticsNode$$ExternalSyntheticLambda1());
    }
}
