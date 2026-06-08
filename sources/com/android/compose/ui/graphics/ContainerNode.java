package com.android.compose.ui.graphics;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.compose.ui.graphics.DrawInContainerNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContainerNode extends Modifier.Node implements LayoutAwareModifierNode, DrawModifierNode {
    public ContainerState state;

    public ContainerNode(ContainerState containerState) {
        this.state = containerState;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        layoutNodeDrawScope.drawContent();
        SnapshotStateList snapshotStateList = this.state.renderers;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            DrawInContainerNode.LayerWithRenderer layerWithRenderer = (DrawInContainerNode.LayerWithRenderer) snapshotStateList.get(i);
            GraphicsLayer graphicsLayer = layerWithRenderer.layer;
            DrawInContainerNode drawInContainerNode = layerWithRenderer.this$0;
            if (((Boolean) drawInContainerNode.enabled.invoke()).booleanValue()) {
                long jM383minusMKHz9U = Offset.m383minusMKHz9U(((Offset) drawInContainerNode.lastOffsetInWindow$delegate.getValue()).packedValue, ((Offset) drawInContainerNode.state.lastOffsetInWindow$delegate.getValue()).packedValue);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jM383minusMKHz9U >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM383minusMKHz9U & 4294967295L));
                AndroidPath androidPath = (AndroidPath) drawInContainerNode.clipPath.invoke(layoutNodeDrawScope.getLayoutDirection(), DelegatableNodeKt.requireLayoutNode(drawInContainerNode).density);
                if (androidPath != null) {
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
                    long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
                    canvasDrawScope$drawContext$1.getCanvas().save();
                    try {
                        canvasDrawScope$drawContext$1.transform.m487clipPathmtrdDE(androidPath);
                        canvasDrawScope.drawContext.transform.translate(fIntBitsToFloat, fIntBitsToFloat2);
                        try {
                            GraphicsLayerKt.drawLayer(layoutNodeDrawScope, graphicsLayer);
                        } finally {
                        }
                    } finally {
                        SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
                    }
                } else {
                    canvasDrawScope.drawContext.transform.translate(fIntBitsToFloat, fIntBitsToFloat2);
                    try {
                        GraphicsLayerKt.drawLayer(layoutNodeDrawScope, graphicsLayer);
                    } finally {
                    }
                }
            }
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void onPlaced(LayoutCoordinates layoutCoordinates) {
        this.state.lastOffsetInWindow$delegate.setValue(Offset.m379boximpl(layoutCoordinates.mo556localToWindowMKHz9U(0L)));
    }
}
