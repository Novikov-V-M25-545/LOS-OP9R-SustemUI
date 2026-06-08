package com.android.compose.animation.scene;

import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import com.android.compose.animation.scene.Element;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ElementNode$$ExternalSyntheticLambda2 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ElementNode elementNode = (ElementNode) ((TraversableNode) obj);
        if (elementNode._element != null) {
            Element.State stateInContent = elementNode.getStateInContent();
            stateInContent.lastOffset = 9205357640488583168L;
            stateInContent.lastScale = Scale.Unspecified;
            int i = Element.$r8$clinit;
            stateInContent.lastAlpha = Float.MAX_VALUE;
        }
        return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
    }
}
