package com.android.compose.animation.scene.content;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;
import com.android.compose.ui.graphics.ContainerNode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ContentElement extends ModifierNodeElement {
    public Content content;
    public boolean isElevationPossible;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ContainerNode containerNode;
        Content content = this.content;
        boolean z = this.isElevationPossible;
        ContentNode contentNode = new ContentNode();
        contentNode.content = content;
        contentNode.isElevationPossible = z;
        if (z) {
            containerNode = new ContainerNode(content.containerState);
            contentNode.delegate(containerNode);
        } else {
            containerNode = null;
        }
        contentNode.containerDelegate = containerNode;
        return contentNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentElement)) {
            return false;
        }
        ContentElement contentElement = (ContentElement) obj;
        return Intrinsics.areEqual(this.content, contentElement.content) && this.isElevationPossible == contentElement.isElevationPossible;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isElevationPossible) + (this.content.hashCode() * 31);
    }

    public final String toString() {
        return "ContentElement(content=" + this.content + ", isElevationPossible=" + this.isElevationPossible + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ContainerNode containerNode;
        ContentNode contentNode = (ContentNode) node;
        Content content = this.content;
        boolean z = this.isElevationPossible;
        if (!Intrinsics.areEqual(content, contentNode.content)) {
            contentNode.content.targetSize$delegate.setValue(IntSize.m760boximpl(Element.SizeUnspecified));
            contentNode.content = content;
        }
        if (Intrinsics.areEqual(content, contentNode.content) && z == contentNode.isElevationPossible) {
            return;
        }
        contentNode.isElevationPossible = z;
        ContainerNode containerNode2 = contentNode.containerDelegate;
        if (containerNode2 != null) {
            contentNode.undelegate(containerNode2);
        }
        if (z) {
            containerNode = new ContainerNode(contentNode.content.containerState);
            contentNode.delegate(containerNode);
        } else {
            containerNode = null;
        }
        contentNode.containerDelegate = containerNode;
    }
}
