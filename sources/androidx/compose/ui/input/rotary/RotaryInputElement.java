package androidx.compose.ui.input.rotary;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends ModifierNodeElement {
    public Function1 onRotaryScrollEvent;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function1 function1 = this.onRotaryScrollEvent;
        RotaryInputNode rotaryInputNode = new RotaryInputNode();
        rotaryInputNode.onEvent = function1;
        return rotaryInputNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RotaryInputElement) && this.onRotaryScrollEvent == ((RotaryInputElement) obj).onRotaryScrollEvent;
    }

    public final int hashCode() {
        Function1 function1 = this.onRotaryScrollEvent;
        return (function1 != null ? function1.hashCode() : 0) * 31;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((RotaryInputNode) node).onEvent = this.onRotaryScrollEvent;
    }
}
