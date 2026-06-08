package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class OffsetElement extends ModifierNodeElement {
    public boolean rtlAware;
    public float x;
    public float y;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        float f = this.x;
        float f2 = this.y;
        boolean z = this.rtlAware;
        OffsetNode offsetNode = new OffsetNode();
        offsetNode.x = f;
        offsetNode.y = f2;
        offsetNode.rtlAware = z;
        return offsetNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        return offsetElement != null && Dp.m740equalsimpl0(this.x, offsetElement.x) && Dp.m740equalsimpl0(this.y, offsetElement.y) && this.rtlAware == offsetElement.rtlAware;
    }

    public final int hashCode() {
        float f = this.x;
        float f2 = Dp.Hairline;
        return Boolean.hashCode(this.rtlAware) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(f) * 31, this.y, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffsetModifierElement(x=");
        sb.append((Object) Dp.m741toStringimpl(this.x));
        sb.append(", y=");
        sb.append((Object) Dp.m741toStringimpl(this.y));
        sb.append(", rtlAware=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.rtlAware, ')');
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        OffsetNode offsetNode = (OffsetNode) node;
        float f = this.x;
        float f2 = this.y;
        boolean z = this.rtlAware;
        if (!Dp.m740equalsimpl0(offsetNode.x, f) || !Dp.m740equalsimpl0(offsetNode.y, f2) || offsetNode.rtlAware != z) {
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(offsetNode);
            LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.ErrorMeasurePolicy;
            layoutNodeRequireLayoutNode.requestRelayout$ui_release(false);
        }
        offsetNode.x = f;
        offsetNode.y = f2;
        offsetNode.rtlAware = z;
    }
}
