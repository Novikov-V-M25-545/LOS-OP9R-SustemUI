package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ContentElement extends ModifierNodeElement {
    public final boolean isInvisible;
    public final float zIndex;

    public ContentElement(float f, boolean z) {
        this.zIndex = f;
        this.isInvisible = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ContentNode contentNode = new ContentNode();
        contentNode.zIndex = this.zIndex;
        contentNode.isInvisible = this.isInvisible;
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
        return Float.compare(this.zIndex, contentElement.zIndex) == 0 && this.isInvisible == contentElement.isInvisible;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isInvisible) + (Float.hashCode(this.zIndex) * 31);
    }

    public final String toString() {
        return "ContentElement(zIndex=" + this.zIndex + ", isInvisible=" + this.isInvisible + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ContentNode contentNode = (ContentNode) node;
        contentNode.zIndex = this.zIndex;
        contentNode.isInvisible = this.isInvisible;
    }
}
