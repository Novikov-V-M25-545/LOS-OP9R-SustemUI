package com.android.compose.ui.graphics;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidGraphicsContext;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DrawInContainerNode extends Modifier.Node implements LayoutAwareModifierNode, DrawModifierNode, ModifierLocalModifierNode {
    public Function2 clipPath;
    public Function0 enabled;
    public ParcelableSnapshotMutableState lastOffsetInWindow$delegate;
    public LayerWithRenderer layerWithRenderer;
    public ContainerState state;
    public ParcelableSnapshotMutableFloatState zIndex$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayerWithRenderer {
        public GraphicsLayer layer;
        public /* synthetic */ DrawInContainerNode this$0;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        LayerWithRenderer layerWithRenderer = this.layerWithRenderer;
        GraphicsLayer graphicsLayer = layerWithRenderer != null ? layerWithRenderer.layer : null;
        if (graphicsLayer == null) {
            throw new IllegalArgumentException("Error: layer never initialized");
        }
        DrawInContainerNode$$ExternalSyntheticLambda0 drawInContainerNode$$ExternalSyntheticLambda0 = new DrawInContainerNode$$ExternalSyntheticLambda0();
        drawInContainerNode$$ExternalSyntheticLambda0.f$0 = (LayoutNodeDrawScope) contentDrawScope;
        VarHandle.storeStoreFence();
        DrawScope.m502recordJVtK1S4$default(contentDrawScope, graphicsLayer, drawInContainerNode$$ExternalSyntheticLambda0);
        if (((Boolean) this.enabled.invoke()).booleanValue()) {
            return;
        }
        GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        GraphicsLayer graphicsLayerCreateGraphicsLayer = ((AndroidGraphicsContext) DelegatableNodeKt.requireGraphicsContext(this)).createGraphicsLayer();
        LayerWithRenderer layerWithRenderer = new LayerWithRenderer();
        layerWithRenderer.this$0 = this;
        layerWithRenderer.layer = graphicsLayerCreateGraphicsLayer;
        VarHandle.storeStoreFence();
        SnapshotStateList snapshotStateList = this.state.renderers;
        snapshotStateList.add(layerWithRenderer);
        if (snapshotStateList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(snapshotStateList, new ContainerState$onLayerRendererAttached$$inlined$sortBy$1());
        }
        this.layerWithRenderer = layerWithRenderer;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        LayerWithRenderer layerWithRenderer = this.layerWithRenderer;
        if (layerWithRenderer != null) {
            this.state.renderers.remove(layerWithRenderer);
            ((AndroidGraphicsContext) DelegatableNodeKt.requireGraphicsContext(this)).releaseGraphicsLayer(layerWithRenderer.layer);
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void onPlaced(LayoutCoordinates layoutCoordinates) {
        this.lastOffsetInWindow$delegate.setValue(Offset.m379boximpl(layoutCoordinates.mo556localToWindowMKHz9U(0L)));
    }
}
