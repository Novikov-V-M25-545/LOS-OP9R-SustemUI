package androidx.compose.ui;

import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZIndexElement extends ModifierNodeElement {
    public float zIndex;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        float f = this.zIndex;
        ZIndexNode zIndexNode = new ZIndexNode();
        zIndexNode.zIndex = f;
        return zIndexNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZIndexElement) && Float.compare(this.zIndex, ((ZIndexElement) obj).zIndex) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.zIndex);
    }

    public final String toString() {
        return AndroidFlingSpline$$ExternalSyntheticOutline0.m(new StringBuilder("ZIndexElement(zIndex="), this.zIndex, ')');
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((ZIndexNode) node).zIndex = this.zIndex;
    }
}
