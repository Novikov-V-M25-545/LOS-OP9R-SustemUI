package com.android.systemui.notifications.ui.composable;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StackLayoutElement extends ModifierNodeElement {
    public boolean constrainToMaxHeight;
    public float padding;
    public NotificationStackScrollLayout view;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.view;
        float f = this.padding;
        boolean z = this.constrainToMaxHeight;
        StackLayoutNode stackLayoutNode = new StackLayoutNode();
        stackLayoutNode.view = notificationStackScrollLayout;
        stackLayoutNode.padding = f;
        stackLayoutNode.constrainToMaxHeight = z;
        StackLayoutNode$stackHeightChangedListener$1 stackLayoutNode$stackHeightChangedListener$1 = new StackLayoutNode$stackHeightChangedListener$1();
        stackLayoutNode$stackHeightChangedListener$1.this$0 = stackLayoutNode;
        VarHandle.storeStoreFence();
        stackLayoutNode.stackHeightChangedListener = stackLayoutNode$stackHeightChangedListener$1;
        VarHandle.storeStoreFence();
        return stackLayoutNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StackLayoutElement)) {
            return false;
        }
        StackLayoutElement stackLayoutElement = (StackLayoutElement) obj;
        return Intrinsics.areEqual(this.view, stackLayoutElement.view) && Dp.m740equalsimpl0(this.padding, stackLayoutElement.padding) && this.constrainToMaxHeight == stackLayoutElement.constrainToMaxHeight;
    }

    public final int hashCode() {
        int iHashCode = this.view.hashCode() * 31;
        float f = this.padding;
        float f2 = Dp.Hairline;
        return Boolean.hashCode(this.constrainToMaxHeight) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, f, 31);
    }

    public final String toString() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.view;
        String strM741toStringimpl = Dp.m741toStringimpl(this.padding);
        boolean z = this.constrainToMaxHeight;
        StringBuilder sb = new StringBuilder("StackLayoutElement(view=");
        sb.append(notificationStackScrollLayout);
        sb.append(", padding=");
        sb.append(strM741toStringimpl);
        sb.append(", constrainToMaxHeight=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z, ")");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        StackLayoutNode stackLayoutNode = (StackLayoutNode) node;
        boolean z = this.constrainToMaxHeight;
        float f = this.padding;
        if (!Intrinsics.areEqual(this.view, stackLayoutNode.view)) {
            throw new IllegalStateException("Trying to reuse the node with a new View.");
        }
        if (Dp.m740equalsimpl0(stackLayoutNode.padding, f) && stackLayoutNode.constrainToMaxHeight == z) {
            return;
        }
        stackLayoutNode.padding = f;
        stackLayoutNode.constrainToMaxHeight = z;
        if (stackLayoutNode.isAttached) {
            LayoutModifierNodeKt.invalidateMeasurement(stackLayoutNode);
        }
    }
}
