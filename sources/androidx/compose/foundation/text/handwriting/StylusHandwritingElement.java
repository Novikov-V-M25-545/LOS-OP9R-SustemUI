package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class StylusHandwritingElement extends ModifierNodeElement {
    public Function0 onHandwritingSlopExceeded;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function0 function0 = this.onHandwritingSlopExceeded;
        StylusHandwritingNode stylusHandwritingNode = new StylusHandwritingNode();
        stylusHandwritingNode.onHandwritingSlopExceeded = function0;
        StylusHandwritingNode$suspendingPointerInputModifierNode$1 stylusHandwritingNode$suspendingPointerInputModifierNode$1 = new StylusHandwritingNode$suspendingPointerInputModifierNode$1();
        stylusHandwritingNode$suspendingPointerInputModifierNode$1.this$0 = stylusHandwritingNode;
        VarHandle.storeStoreFence();
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(stylusHandwritingNode$suspendingPointerInputModifierNode$1);
        stylusHandwritingNode.delegate(suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode);
        stylusHandwritingNode.suspendingPointerInputModifierNode = suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode;
        VarHandle.storeStoreFence();
        return stylusHandwritingNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElement) && this.onHandwritingSlopExceeded == ((StylusHandwritingElement) obj).onHandwritingSlopExceeded;
    }

    public final int hashCode() {
        return this.onHandwritingSlopExceeded.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((StylusHandwritingNode) node).onHandwritingSlopExceeded = this.onHandwritingSlopExceeded;
    }
}
