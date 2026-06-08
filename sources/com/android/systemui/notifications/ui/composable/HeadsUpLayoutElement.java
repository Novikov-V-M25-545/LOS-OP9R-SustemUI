package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HeadsUpLayoutElement extends ModifierNodeElement {
    public NotificationStackScrollLayout view;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.view;
        HeadsUpLayoutNode headsUpLayoutNode = new HeadsUpLayoutNode();
        headsUpLayoutNode.view = notificationStackScrollLayout;
        HeadsUpLayoutNode$headsUpHeightChangedListener$1 headsUpLayoutNode$headsUpHeightChangedListener$1 = new HeadsUpLayoutNode$headsUpHeightChangedListener$1();
        headsUpLayoutNode$headsUpHeightChangedListener$1.this$0 = headsUpLayoutNode;
        VarHandle.storeStoreFence();
        headsUpLayoutNode.headsUpHeightChangedListener = headsUpLayoutNode$headsUpHeightChangedListener$1;
        VarHandle.storeStoreFence();
        return headsUpLayoutNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HeadsUpLayoutElement) && Intrinsics.areEqual(this.view, ((HeadsUpLayoutElement) obj).view);
    }

    public final int hashCode() {
        return this.view.hashCode();
    }

    public final String toString() {
        return "HeadsUpLayoutElement(view=" + this.view + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        if (!Intrinsics.areEqual(this.view, ((HeadsUpLayoutNode) node).view)) {
            throw new IllegalStateException("Trying to reuse the node with a new View.");
        }
    }
}
