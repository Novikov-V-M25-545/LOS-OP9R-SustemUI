package androidx.compose.foundation.layout;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WrapContentElement extends ModifierNodeElement {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Object align;
    public final Function2 alignmentCallback;
    public final Direction direction;
    public final boolean unbounded;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static WrapContentElement height(Alignment.Vertical vertical, boolean z) {
            Direction direction = Direction.Vertical;
            WrapContentElement$Companion$$ExternalSyntheticLambda0 wrapContentElement$Companion$$ExternalSyntheticLambda0 = new WrapContentElement$Companion$$ExternalSyntheticLambda0(1);
            wrapContentElement$Companion$$ExternalSyntheticLambda0.f$0 = vertical;
            VarHandle.storeStoreFence();
            return new WrapContentElement(direction, z, wrapContentElement$Companion$$ExternalSyntheticLambda0, vertical);
        }

        public static WrapContentElement size(Alignment alignment, boolean z) {
            Direction direction = Direction.Both;
            WrapContentElement$Companion$$ExternalSyntheticLambda0 wrapContentElement$Companion$$ExternalSyntheticLambda0 = new WrapContentElement$Companion$$ExternalSyntheticLambda0(2);
            wrapContentElement$Companion$$ExternalSyntheticLambda0.f$0 = alignment;
            VarHandle.storeStoreFence();
            return new WrapContentElement(direction, z, wrapContentElement$Companion$$ExternalSyntheticLambda0, alignment);
        }

        public static WrapContentElement width(Alignment.Horizontal horizontal, boolean z) {
            Direction direction = Direction.Horizontal;
            WrapContentElement$Companion$$ExternalSyntheticLambda0 wrapContentElement$Companion$$ExternalSyntheticLambda0 = new WrapContentElement$Companion$$ExternalSyntheticLambda0(0);
            wrapContentElement$Companion$$ExternalSyntheticLambda0.f$0 = horizontal;
            VarHandle.storeStoreFence();
            return new WrapContentElement(direction, z, wrapContentElement$Companion$$ExternalSyntheticLambda0, horizontal);
        }
    }

    public WrapContentElement(Direction direction, boolean z, Function2 function2, Object obj) {
        this.direction = direction;
        this.unbounded = z;
        this.alignmentCallback = function2;
        this.align = obj;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        WrapContentNode wrapContentNode = new WrapContentNode();
        wrapContentNode.direction = this.direction;
        wrapContentNode.unbounded = this.unbounded;
        wrapContentNode.alignmentCallback = this.alignmentCallback;
        return wrapContentNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && Intrinsics.areEqual(this.align, wrapContentElement.align);
    }

    public final int hashCode() {
        return this.align.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.direction.hashCode() * 31, 31, this.unbounded);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        WrapContentNode wrapContentNode = (WrapContentNode) node;
        wrapContentNode.direction = this.direction;
        wrapContentNode.unbounded = this.unbounded;
        wrapContentNode.alignmentCallback = this.alignmentCallback;
    }
}
