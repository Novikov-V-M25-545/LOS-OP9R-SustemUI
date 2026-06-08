package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends ModifierNodeElement {
    public SceneTransitionLayoutImpl layoutImpl;
    public TransitionState transitionState;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        TransitionState transitionState = this.transitionState;
        LayoutNode layoutNode = new LayoutNode();
        layoutNode.layoutImpl = sceneTransitionLayoutImpl;
        layoutNode.transitionState = transitionState;
        return layoutNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutElement)) {
            return false;
        }
        LayoutElement layoutElement = (LayoutElement) obj;
        return Intrinsics.areEqual(this.layoutImpl, layoutElement.layoutImpl) && Intrinsics.areEqual(this.transitionState, layoutElement.transitionState);
    }

    public final int hashCode() {
        return this.transitionState.hashCode() + (this.layoutImpl.hashCode() * 31);
    }

    public final String toString() {
        return "LayoutElement(layoutImpl=" + this.layoutImpl + ", transitionState=" + this.transitionState + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        LayoutNode layoutNode = (LayoutNode) node;
        layoutNode.layoutImpl = this.layoutImpl;
        layoutNode.transitionState = this.transitionState;
    }
}
