package androidx.compose.ui.layout;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnLayoutRectChangedElement extends ModifierNodeElement {
    public Function1 callback;
    public long debounceMillis;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        long j = this.debounceMillis;
        Function1 function1 = this.callback;
        OnLayoutRectChangedNode onLayoutRectChangedNode = new OnLayoutRectChangedNode();
        onLayoutRectChangedNode.debounceMillis = j;
        onLayoutRectChangedNode.callback = function1;
        return onLayoutRectChangedNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnLayoutRectChangedElement)) {
            return false;
        }
        OnLayoutRectChangedElement onLayoutRectChangedElement = (OnLayoutRectChangedElement) obj;
        return this.debounceMillis == onLayoutRectChangedElement.debounceMillis && this.callback == onLayoutRectChangedElement.callback;
    }

    public final int hashCode() {
        return this.callback.hashCode() + Scale$$ExternalSyntheticOutline0.m(Long.hashCode(0L) * 31, 31, this.debounceMillis);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        OnLayoutRectChangedNode onLayoutRectChangedNode = (OnLayoutRectChangedNode) node;
        onLayoutRectChangedNode.getClass();
        onLayoutRectChangedNode.debounceMillis = this.debounceMillis;
        onLayoutRectChangedNode.callback = this.callback;
        onLayoutRectChangedNode.disposeAndRegister();
    }
}
