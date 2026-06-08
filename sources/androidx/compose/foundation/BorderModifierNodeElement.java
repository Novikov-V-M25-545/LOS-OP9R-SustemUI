package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends ModifierNodeElement {
    public SolidColor brush;
    public Shape shape;
    public float width;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        float f = this.width;
        SolidColor solidColor = this.brush;
        Shape shape = this.shape;
        BorderModifierNode borderModifierNode = new BorderModifierNode();
        borderModifierNode.width = f;
        borderModifierNode.brush = solidColor;
        borderModifierNode.shape = shape;
        BorderModifierNode$$ExternalSyntheticLambda0 borderModifierNode$$ExternalSyntheticLambda0 = new BorderModifierNode$$ExternalSyntheticLambda0();
        borderModifierNode$$ExternalSyntheticLambda0.f$0 = borderModifierNode;
        VarHandle.storeStoreFence();
        CacheDrawModifierNodeImpl cacheDrawModifierNodeImpl = new CacheDrawModifierNodeImpl(new CacheDrawScope(), borderModifierNode$$ExternalSyntheticLambda0);
        borderModifierNode.delegate(cacheDrawModifierNodeImpl);
        borderModifierNode.drawWithCacheModifierNode = cacheDrawModifierNodeImpl;
        VarHandle.storeStoreFence();
        return borderModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return Dp.m740equalsimpl0(this.width, borderModifierNodeElement.width) && Intrinsics.areEqual(this.brush, borderModifierNodeElement.brush) && Intrinsics.areEqual(this.shape, borderModifierNodeElement.shape);
    }

    public final int hashCode() {
        float f = this.width;
        float f2 = Dp.Hairline;
        return this.shape.hashCode() + ((this.brush.hashCode() + (Float.hashCode(f) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) Dp.m741toStringimpl(this.width)) + ", brush=" + this.brush + ", shape=" + this.shape + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        BorderModifierNode borderModifierNode = (BorderModifierNode) node;
        float f = this.width;
        float f2 = borderModifierNode.width;
        CacheDrawModifierNodeImpl cacheDrawModifierNodeImpl = borderModifierNode.drawWithCacheModifierNode;
        if (!Dp.m740equalsimpl0(f2, f)) {
            borderModifierNode.width = f;
            cacheDrawModifierNodeImpl.invalidateDrawCache();
        }
        SolidColor solidColor = this.brush;
        if (!Intrinsics.areEqual(borderModifierNode.brush, solidColor)) {
            borderModifierNode.brush = solidColor;
            cacheDrawModifierNodeImpl.invalidateDrawCache();
        }
        Shape shape = this.shape;
        if (Intrinsics.areEqual(borderModifierNode.shape, shape)) {
            return;
        }
        borderModifierNode.shape = shape;
        cacheDrawModifierNodeImpl.invalidateDrawCache();
        SemanticsModifierNodeKt.invalidateSemantics(borderModifierNode);
    }
}
