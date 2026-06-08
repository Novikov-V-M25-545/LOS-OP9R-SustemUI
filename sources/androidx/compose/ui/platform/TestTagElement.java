package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TestTagElement extends ModifierNodeElement {
    public String tag;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        String str = this.tag;
        TestTagNode testTagNode = new TestTagNode();
        testTagNode.tag = str;
        return testTagNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TestTagElement) {
            return Intrinsics.areEqual(this.tag, ((TestTagElement) obj).tag);
        }
        return false;
    }

    public final int hashCode() {
        return this.tag.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((TestTagNode) node).tag = this.tag;
    }
}
