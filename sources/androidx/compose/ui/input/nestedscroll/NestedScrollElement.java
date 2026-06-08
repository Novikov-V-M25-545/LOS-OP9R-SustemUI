package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends ModifierNodeElement {
    public NestedScrollConnection connection;
    public NestedScrollDispatcher dispatcher;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new NestedScrollNode(this.connection, this.dispatcher);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return Intrinsics.areEqual(nestedScrollElement.connection, this.connection) && Intrinsics.areEqual(nestedScrollElement.dispatcher, this.dispatcher);
    }

    public final int hashCode() {
        int iHashCode = this.connection.hashCode() * 31;
        NestedScrollDispatcher nestedScrollDispatcher = this.dispatcher;
        return iHashCode + (nestedScrollDispatcher != null ? nestedScrollDispatcher.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        NestedScrollNode nestedScrollNode = (NestedScrollNode) node;
        NestedScrollConnection nestedScrollConnection = this.connection;
        NestedScrollDispatcher nestedScrollDispatcher = this.dispatcher;
        nestedScrollNode.connection = nestedScrollConnection;
        NestedScrollDispatcher nestedScrollDispatcher2 = nestedScrollNode.resolvedDispatcher;
        if (nestedScrollDispatcher2.nestedScrollNode == nestedScrollNode) {
            nestedScrollDispatcher2.nestedScrollNode = null;
        }
        if (nestedScrollDispatcher == null) {
            nestedScrollNode.resolvedDispatcher = new NestedScrollDispatcher();
        } else if (!nestedScrollDispatcher.equals(nestedScrollDispatcher2)) {
            nestedScrollNode.resolvedDispatcher = nestedScrollDispatcher;
        }
        if (nestedScrollNode.isAttached) {
            NestedScrollDispatcher nestedScrollDispatcher3 = nestedScrollNode.resolvedDispatcher;
            nestedScrollDispatcher3.nestedScrollNode = nestedScrollNode;
            nestedScrollDispatcher3.lastKnownParentNode = null;
            nestedScrollNode.lastKnownParentNode = null;
            nestedScrollDispatcher3.calculateNestedScrollScope = new NestedScrollNode$updateDispatcherFields$1(nestedScrollNode);
            nestedScrollDispatcher3.scope = nestedScrollNode.getCoroutineScope();
        }
    }
}
