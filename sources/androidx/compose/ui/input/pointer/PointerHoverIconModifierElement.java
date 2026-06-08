package androidx.compose.ui.input.pointer;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends ModifierNodeElement {
    public PointerIcon icon;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        PointerHoverIconModifierNode pointerHoverIconModifierNode = new PointerHoverIconModifierNode(this.icon, null);
        VarHandle.storeStoreFence();
        return pointerHoverIconModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PointerHoverIconModifierElement) && Intrinsics.areEqual(this.icon, ((PointerHoverIconModifierElement) obj).icon);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.icon.hashCode() * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.icon + ", overrideDescendants=false)";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) node;
        PointerIcon pointerIcon = this.icon;
        if (Intrinsics.areEqual(pointerHoverIconModifierNode.icon, pointerIcon)) {
            return;
        }
        pointerHoverIconModifierNode.icon = pointerIcon;
        if (pointerHoverIconModifierNode.cursorInBoundsOfNode) {
            pointerHoverIconModifierNode.displayIconIfDescendantsDoNotHavePriority();
        }
    }
}
