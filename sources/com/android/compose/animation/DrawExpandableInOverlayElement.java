package com.android.compose.animation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DrawExpandableInOverlayElement extends ModifierNodeElement {
    public GraphicsLayer contentGraphicsLayer;
    public ExpandableControllerImpl controller;
    public ComposeView overlayComposeView;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ComposeView composeView = this.overlayComposeView;
        ExpandableControllerImpl expandableControllerImpl = this.controller;
        GraphicsLayer graphicsLayer = this.contentGraphicsLayer;
        DrawExpandableInOverlayNode drawExpandableInOverlayNode = new DrawExpandableInOverlayNode();
        drawExpandableInOverlayNode.contentGraphicsLayer = graphicsLayer;
        drawExpandableInOverlayNode.controller = expandableControllerImpl;
        drawExpandableInOverlayNode.composeViewLocationOnScreen = composeView.getLocationOnScreen();
        return drawExpandableInOverlayNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawExpandableInOverlayElement)) {
            return false;
        }
        DrawExpandableInOverlayElement drawExpandableInOverlayElement = (DrawExpandableInOverlayElement) obj;
        return Intrinsics.areEqual(this.overlayComposeView, drawExpandableInOverlayElement.overlayComposeView) && Intrinsics.areEqual(this.controller, drawExpandableInOverlayElement.controller) && Intrinsics.areEqual(this.contentGraphicsLayer, drawExpandableInOverlayElement.contentGraphicsLayer);
    }

    public final int hashCode() {
        return this.contentGraphicsLayer.hashCode() + ((this.controller.hashCode() + (this.overlayComposeView.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DrawExpandableInOverlayElement(overlayComposeView=" + this.overlayComposeView + ", controller=" + this.controller + ", contentGraphicsLayer=" + this.contentGraphicsLayer + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        DrawExpandableInOverlayNode drawExpandableInOverlayNode = (DrawExpandableInOverlayNode) node;
        ComposeView composeView = this.overlayComposeView;
        ExpandableControllerImpl expandableControllerImpl = this.controller;
        GraphicsLayer graphicsLayer = this.contentGraphicsLayer;
        if (Intrinsics.areEqual(drawExpandableInOverlayNode.controller.currentNodeInOverlay, drawExpandableInOverlayNode)) {
            drawExpandableInOverlayNode.controller.currentNodeInOverlay = null;
        }
        drawExpandableInOverlayNode.controller = expandableControllerImpl;
        expandableControllerImpl.currentNodeInOverlay = drawExpandableInOverlayNode;
        drawExpandableInOverlayNode.composeViewLocationOnScreen = composeView.getLocationOnScreen();
        drawExpandableInOverlayNode.contentGraphicsLayer = graphicsLayer;
    }
}
