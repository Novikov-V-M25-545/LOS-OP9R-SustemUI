package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$bringIntoViewNode$1 extends ModifierNodeElement {
    public /* synthetic */ AndroidComposeView this$0;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        AndroidComposeView androidComposeView = this.this$0;
        BringIntoViewOnScreenResponderNode bringIntoViewOnScreenResponderNode = new BringIntoViewOnScreenResponderNode();
        bringIntoViewOnScreenResponderNode.view = androidComposeView;
        return bringIntoViewOnScreenResponderNode;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.this$0.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((BringIntoViewOnScreenResponderNode) node).view = this.this$0;
    }
}
