package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TextContextMenuGestureElement extends ModifierNodeElement {
    public Function1 onPreShowContextMenu;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function1 function1 = this.onPreShowContextMenu;
        TextContextMenuGestureNode textContextMenuGestureNode = new TextContextMenuGestureNode();
        textContextMenuGestureNode.onPreShowContextMenu = function1;
        textContextMenuGestureNode.localCoordinates$delegate = new ParcelableSnapshotMutableState(null, NeverEqualPolicy.INSTANCE);
        TextContextMenuGestureNode.AnonymousClass1 anonymousClass1 = new TextContextMenuGestureNode.AnonymousClass1();
        anonymousClass1.this$0 = textContextMenuGestureNode;
        VarHandle.storeStoreFence();
        textContextMenuGestureNode.delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(anonymousClass1));
        VarHandle.storeStoreFence();
        return textContextMenuGestureNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TextContextMenuGestureElement) && this.onPreShowContextMenu == ((TextContextMenuGestureElement) obj).onPreShowContextMenu;
    }

    public final int hashCode() {
        Function1 function1 = this.onPreShowContextMenu;
        if (function1 != null) {
            return function1.hashCode();
        }
        return 0;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((TextContextMenuGestureNode) node).onPreShowContextMenu = this.onPreShowContextMenu;
    }
}
