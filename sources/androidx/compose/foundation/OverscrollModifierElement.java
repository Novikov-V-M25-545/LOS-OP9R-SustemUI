package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class OverscrollModifierElement extends ModifierNodeElement {
    public OverscrollEffect overscrollEffect;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        DelegatableNode node = overscrollEffect != null ? overscrollEffect.getNode() : null;
        OverscrollModifierNode overscrollModifierNode = new OverscrollModifierNode();
        overscrollModifierNode.overscrollNode = node;
        return overscrollModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OverscrollModifierElement) && Intrinsics.areEqual(this.overscrollEffect, ((OverscrollModifierElement) obj).overscrollEffect);
    }

    public final int hashCode() {
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (overscrollEffect != null) {
            return overscrollEffect.hashCode();
        }
        return 0;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        OverscrollModifierNode overscrollModifierNode = (OverscrollModifierNode) node;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        DelegatableNode delegatableNode = null;
        DelegatableNode node2 = overscrollEffect != null ? overscrollEffect.getNode() : null;
        DelegatableNode delegatableNode2 = overscrollModifierNode.overscrollNode;
        if (delegatableNode2 != null) {
            overscrollModifierNode.undelegate(delegatableNode2);
        }
        overscrollModifierNode.overscrollNode = node2;
        if (node2 != null && !((Modifier.Node) node2).node.isAttached) {
            overscrollModifierNode.delegate(node2);
            delegatableNode = node2;
        }
        overscrollModifierNode.overscrollNode = delegatableNode;
    }
}
