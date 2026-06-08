package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.ElementNode;
import com.android.compose.animation.scene.content.Content;
import java.lang.invoke.VarHandle;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ElementModifier extends ModifierNodeElement {
    public Content content;
    public ListBuilder currentTransitionStates;
    public ElementKey key;
    public SceneTransitionLayoutImpl layoutImpl;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        ListBuilder listBuilder = this.currentTransitionStates;
        Content content = this.content;
        ElementKey elementKey = this.key;
        ElementNode elementNode = new ElementNode();
        elementNode.layoutImpl = sceneTransitionLayoutImpl;
        elementNode.currentTransitionStates = listBuilder;
        elementNode.content = content;
        elementNode.key = elementKey;
        elementNode.traverseKey = ElementNode.ElementTraverseKey;
        VarHandle.storeStoreFence();
        return elementNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ElementModifier)) {
            return false;
        }
        ElementModifier elementModifier = (ElementModifier) obj;
        return Intrinsics.areEqual(this.layoutImpl, elementModifier.layoutImpl) && Intrinsics.areEqual(this.currentTransitionStates, elementModifier.currentTransitionStates) && Intrinsics.areEqual(this.content, elementModifier.content) && Intrinsics.areEqual(this.key, elementModifier.key);
    }

    public final int hashCode() {
        return this.key.identity.hashCode() + ((this.content.hashCode() + ((this.currentTransitionStates.hashCode() + (this.layoutImpl.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ElementModifier(layoutImpl=" + this.layoutImpl + ", currentTransitionStates=" + this.currentTransitionStates + ", content=" + this.content + ", key=" + this.key + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ElementNode elementNode = (ElementNode) node;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.layoutImpl;
        ListBuilder listBuilder = this.currentTransitionStates;
        Content content = this.content;
        ElementKey elementKey = this.key;
        if (!Intrinsics.areEqual(sceneTransitionLayoutImpl, elementNode.layoutImpl) || !Intrinsics.areEqual(content, elementNode.content)) {
            throw new IllegalStateException("Check failed.");
        }
        elementNode.currentTransitionStates = listBuilder;
        elementNode.getStateInContent().nodes.remove(elementNode);
        Element element = elementNode._element;
        element.getClass();
        Element.State stateInContent = elementNode.getStateInContent();
        elementNode.key = elementKey;
        elementNode.updateElementAndContentValues();
        elementNode.getStateInContent().nodes.add(elementNode);
        BuildersKt.launch$default(elementNode.getCoroutineScope(), null, null, new ElementNode$addNodeToContentState$1(elementNode, null), 3);
        ElementNode.Companion.access$maybePruneMaps(sceneTransitionLayoutImpl, element, stateInContent);
    }
}
