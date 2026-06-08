package androidx.compose.ui.node;

import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.view.ViewParent;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidTileMode_androidKt;
import androidx.compose.ui.graphics.BlurEffect;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.graphics.layer.GraphicsLayerV29;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.GraphicsLayerOwnerLayer;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class NodeCoordinator extends LookaheadCapablePlaceable implements Measurable, LayoutCoordinates, OwnerScope {
    public static final NodeCoordinator$Companion$SemanticsSource$1 PointerInputSource;
    public static final NodeCoordinator$Companion$SemanticsSource$1 SemanticsSource;
    public static final ReusableGraphicsLayerScope graphicsLayerScope;
    public static final LayerPositionalProperties tmpLayerPositionalProperties;
    public static final float[] tmpMatrix;
    public Function2 _drawBlock;
    public MeasureResult _measureResult;
    public MutableRect _rectCache;
    public Canvas drawBlockCanvas;
    public GraphicsLayer drawBlockParentLayer;
    public GraphicsLayer explicitLayer;
    public boolean forceMeasureWithLookaheadConstraints;
    public boolean forcePlaceWithLookaheadOffset;
    public boolean isClipping;
    public boolean lastLayerDrawingWasSkipped;
    public OwnedLayer layer;
    public Function1 layerBlock;
    public Density layerDensity;
    public LayoutDirection layerLayoutDirection;
    public LayerPositionalProperties layerPositionalProperties;
    public final LayoutNode layoutNode;
    public MutableObjectIntMap oldAlignmentLines;
    public boolean released;
    public NodeCoordinator wrapped;
    public NodeCoordinator wrappedBy;
    public float zIndex;
    public static final Function1 onCommitAffectingLayerParams = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
            if (nodeCoordinator.isValidOwnerScope() && nodeCoordinator.updateLayerParameters(true)) {
                LayoutNode layoutNode = nodeCoordinator.layoutNode;
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
                if (layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement > 0) {
                    if (layoutNodeLayoutDelegate.coordinatesAccessedDuringModifierPlacement || layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement) {
                        layoutNode.requestRelayout$ui_release(false);
                    }
                    layoutNodeLayoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
                }
                AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode);
                androidComposeView.rectManager.onLayoutLayerPositionalPropertiesChanged(layoutNode);
                if (layoutNode.globallyPositionedObservers > 0) {
                    OnPositionedDispatcher onPositionedDispatcher = androidComposeView.measureAndLayoutDelegate.onPositionedDispatcher;
                    onPositionedDispatcher.getClass();
                    if (layoutNode.globallyPositionedObservers > 0) {
                        onPositionedDispatcher.layoutNodes.add(layoutNode);
                        layoutNode.needsOnGloballyPositionedDispatch = true;
                    }
                    androidComposeView.scheduleMeasureAndLayout(null);
                }
            }
            return Unit.INSTANCE;
        }
    };
    public static final Function1 onCommitAffectingLayer = new Function1() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            OwnedLayer ownedLayer = ((NodeCoordinator) obj).layer;
            if (ownedLayer != null) {
                ((GraphicsLayerOwnerLayer) ownedLayer).invalidate();
            }
            return Unit.INSTANCE;
        }
    };
    public float lastLayerAlpha = 0.8f;
    public long position = 0;
    public final Function0 invalidateParentLayer = new NodeCoordinator$invalidateParentLayer$1(this);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface HitTestSource {
        /* JADX INFO: renamed from: childHitTest-qzLsGqo */
        void mo621childHitTestqzLsGqo(LayoutNode layoutNode, long j, HitTestResult hitTestResult, int i, boolean z);

        /* JADX INFO: renamed from: entityType-OLwlOKw */
        int mo622entityTypeOLwlOKw();

        boolean interceptOutOfBoundsChildEvents(Modifier.Node node);

        boolean shouldHitTestChildren(LayoutNode layoutNode);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1] */
    static {
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = new ReusableGraphicsLayerScope();
        reusableGraphicsLayerScope.scaleX = 1.0f;
        reusableGraphicsLayerScope.scaleY = 1.0f;
        reusableGraphicsLayerScope.alpha = 1.0f;
        long j = GraphicsLayerScopeKt.DefaultShadowColor;
        reusableGraphicsLayerScope.ambientShadowColor = j;
        reusableGraphicsLayerScope.spotShadowColor = j;
        reusableGraphicsLayerScope.cameraDistance = 8.0f;
        reusableGraphicsLayerScope.transformOrigin = TransformOrigin.Center;
        reusableGraphicsLayerScope.shape = RectangleShapeKt.RectangleShape;
        reusableGraphicsLayerScope.compositingStrategy = 0;
        reusableGraphicsLayerScope.size = 9205357640488583168L;
        reusableGraphicsLayerScope.graphicsDensity = DensityKt.Density(1.0f, 1.0f);
        reusableGraphicsLayerScope.layoutDirection = LayoutDirection.Ltr;
        reusableGraphicsLayerScope.blendMode = 3;
        graphicsLayerScope = reusableGraphicsLayerScope;
        tmpLayerPositionalProperties = new LayerPositionalProperties();
        tmpMatrix = Matrix.m450constructorimpl$default();
        final int i = 1;
        PointerInputSource = new HitTestSource() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1
            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            /* JADX INFO: renamed from: childHitTest-qzLsGqo, reason: not valid java name */
            public final void mo621childHitTestqzLsGqo(LayoutNode layoutNode, long j2, HitTestResult hitTestResult, int i2, boolean z) {
                switch (i) {
                    case 0:
                        NodeChain nodeChain = layoutNode.nodes;
                        NodeCoordinator nodeCoordinator = nodeChain.outerCoordinator;
                        Function1 function1 = NodeCoordinator.onCommitAffectingLayerParams;
                        nodeChain.outerCoordinator.m615hitTestqzLsGqo(NodeCoordinator.SemanticsSource, nodeCoordinator.m610fromParentPosition8S9VItk(j2, true), hitTestResult, 1, z);
                        break;
                    default:
                        layoutNode.m584hitTest6fMxITs$ui_release(j2, hitTestResult, i2, z);
                        break;
                }
            }

            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            /* JADX INFO: renamed from: entityType-OLwlOKw, reason: not valid java name */
            public final int mo622entityTypeOLwlOKw() {
                switch (i) {
                    case 0:
                        return 8;
                    default:
                        return 16;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0 */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v10 */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r0v8 */
            /* JADX WARN: Type inference failed for: r0v9 */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r8v10 */
            /* JADX WARN: Type inference failed for: r8v11 */
            /* JADX WARN: Type inference failed for: r8v3 */
            /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v6 */
            /* JADX WARN: Type inference failed for: r8v7 */
            /* JADX WARN: Type inference failed for: r8v8 */
            /* JADX WARN: Type inference failed for: r8v9 */
            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            public final boolean interceptOutOfBoundsChildEvents(Modifier.Node node) {
                switch (i) {
                    case 0:
                        break;
                    default:
                        ?? mutableVector = 0;
                        while (node != 0) {
                            if (node instanceof PointerInputModifierNode) {
                                ((PointerInputModifierNode) node).interceptOutOfBoundsChildEvents();
                            } else if ((node.kindSet & 16) != 0 && (node instanceof DelegatingNode)) {
                                Modifier.Node node2 = ((DelegatingNode) node).delegate;
                                int i2 = 0;
                                mutableVector = mutableVector;
                                node = node;
                                while (node2 != null) {
                                    if ((node2.kindSet & 16) != 0) {
                                        i2++;
                                        mutableVector = mutableVector;
                                        if (i2 == 1) {
                                            node = node2;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                            }
                                            if (node != 0) {
                                                mutableVector.add(node);
                                                node = 0;
                                            }
                                            mutableVector.add(node2);
                                        }
                                    }
                                    node2 = node2.child;
                                    mutableVector = mutableVector;
                                    node = node;
                                }
                                if (i2 == 1) {
                                }
                            }
                            node = DelegatableNodeKt.access$pop(mutableVector);
                        }
                        break;
                }
                return false;
            }

            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            public final boolean shouldHitTestChildren(LayoutNode layoutNode) {
                switch (i) {
                    case 0:
                        SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
                        boolean z = false;
                        if (semanticsConfiguration != null && semanticsConfiguration.isClearingSemantics) {
                            z = true;
                        }
                        return !z;
                    default:
                        return true;
                }
            }
        };
        final int i2 = 0;
        SemanticsSource = new HitTestSource() { // from class: androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1
            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            /* JADX INFO: renamed from: childHitTest-qzLsGqo, reason: not valid java name */
            public final void mo621childHitTestqzLsGqo(LayoutNode layoutNode, long j2, HitTestResult hitTestResult, int i22, boolean z) {
                switch (i2) {
                    case 0:
                        NodeChain nodeChain = layoutNode.nodes;
                        NodeCoordinator nodeCoordinator = nodeChain.outerCoordinator;
                        Function1 function1 = NodeCoordinator.onCommitAffectingLayerParams;
                        nodeChain.outerCoordinator.m615hitTestqzLsGqo(NodeCoordinator.SemanticsSource, nodeCoordinator.m610fromParentPosition8S9VItk(j2, true), hitTestResult, 1, z);
                        break;
                    default:
                        layoutNode.m584hitTest6fMxITs$ui_release(j2, hitTestResult, i22, z);
                        break;
                }
            }

            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            /* JADX INFO: renamed from: entityType-OLwlOKw, reason: not valid java name */
            public final int mo622entityTypeOLwlOKw() {
                switch (i2) {
                    case 0:
                        return 8;
                    default:
                        return 16;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0 */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v10 */
            /* JADX WARN: Type inference failed for: r0v11 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.runtime.collection.MutableVector] */
            /* JADX WARN: Type inference failed for: r0v8 */
            /* JADX WARN: Type inference failed for: r0v9 */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r8v10 */
            /* JADX WARN: Type inference failed for: r8v11 */
            /* JADX WARN: Type inference failed for: r8v3 */
            /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.Modifier$Node] */
            /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v6 */
            /* JADX WARN: Type inference failed for: r8v7 */
            /* JADX WARN: Type inference failed for: r8v8 */
            /* JADX WARN: Type inference failed for: r8v9 */
            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            public final boolean interceptOutOfBoundsChildEvents(Modifier.Node node) {
                switch (i2) {
                    case 0:
                        break;
                    default:
                        ?? mutableVector = 0;
                        while (node != 0) {
                            if (node instanceof PointerInputModifierNode) {
                                ((PointerInputModifierNode) node).interceptOutOfBoundsChildEvents();
                            } else if ((node.kindSet & 16) != 0 && (node instanceof DelegatingNode)) {
                                Modifier.Node node2 = ((DelegatingNode) node).delegate;
                                int i22 = 0;
                                mutableVector = mutableVector;
                                node = node;
                                while (node2 != null) {
                                    if ((node2.kindSet & 16) != 0) {
                                        i22++;
                                        mutableVector = mutableVector;
                                        if (i22 == 1) {
                                            node = node2;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                            }
                                            if (node != 0) {
                                                mutableVector.add(node);
                                                node = 0;
                                            }
                                            mutableVector.add(node2);
                                        }
                                    }
                                    node2 = node2.child;
                                    mutableVector = mutableVector;
                                    node = node;
                                }
                                if (i22 == 1) {
                                }
                            }
                            node = DelegatableNodeKt.access$pop(mutableVector);
                        }
                        break;
                }
                return false;
            }

            @Override // androidx.compose.ui.node.NodeCoordinator.HitTestSource
            public final boolean shouldHitTestChildren(LayoutNode layoutNode) {
                switch (i2) {
                    case 0:
                        SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
                        boolean z = false;
                        if (semanticsConfiguration != null && semanticsConfiguration.isClearingSemantics) {
                            z = true;
                        }
                        return !z;
                    default:
                        return true;
                }
            }
        };
    }

    public NodeCoordinator(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
        this.layerDensity = layoutNode.density;
        this.layerLayoutDirection = layoutNode.layoutDirection;
    }

    public static NodeCoordinator toCoordinator(LayoutCoordinates layoutCoordinates) {
        NodeCoordinator nodeCoordinator;
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = layoutCoordinates instanceof LookaheadLayoutCoordinates ? (LookaheadLayoutCoordinates) layoutCoordinates : null;
        return (lookaheadLayoutCoordinates == null || (nodeCoordinator = lookaheadLayoutCoordinates.lookaheadDelegate.coordinator) == null) ? (NodeCoordinator) layoutCoordinates : nodeCoordinator;
    }

    public final void ancestorToLocal(NodeCoordinator nodeCoordinator, MutableRect mutableRect, boolean z) {
        if (nodeCoordinator == this) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        if (nodeCoordinator2 != null) {
            nodeCoordinator2.ancestorToLocal(nodeCoordinator, mutableRect, z);
        }
        long j = this.position;
        float f = (int) (j >> 32);
        mutableRect.left -= f;
        mutableRect.right -= f;
        float f2 = (int) (j & 4294967295L);
        mutableRect.top -= f2;
        mutableRect.bottom -= f2;
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
            float[] fArrM636getInverseMatrix3i98HWw = graphicsLayerOwnerLayer.m636getInverseMatrix3i98HWw();
            if (!graphicsLayerOwnerLayer.isIdentity) {
                if (fArrM636getInverseMatrix3i98HWw == null) {
                    mutableRect.left = 0.0f;
                    mutableRect.top = 0.0f;
                    mutableRect.right = 0.0f;
                    mutableRect.bottom = 0.0f;
                } else {
                    Matrix.m452mapimpl(fArrM636getInverseMatrix3i98HWw, mutableRect);
                }
            }
            if (this.isClipping && z) {
                long j2 = this.measuredSize;
                mutableRect.intersect(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    /* JADX INFO: renamed from: ancestorToLocal-S_NoaFU, reason: not valid java name */
    public final long m607ancestorToLocalS_NoaFU(NodeCoordinator nodeCoordinator, long j, boolean z) {
        if (nodeCoordinator == this) {
            return j;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        return (nodeCoordinator2 == null || Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) ? m610fromParentPosition8S9VItk(j, z) : m610fromParentPosition8S9VItk(nodeCoordinator2.m607ancestorToLocalS_NoaFU(nodeCoordinator, j, z), z);
    }

    /* JADX INFO: renamed from: calculateMinimumTouchTargetPadding-E7KxVPU, reason: not valid java name */
    public final long m608calculateMinimumTouchTargetPaddingE7KxVPU(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - getMeasuredWidth();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - getMeasuredHeight();
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    /* JADX INFO: renamed from: distanceInMinimumTouchTarget-tz77jQw, reason: not valid java name */
    public final float m609distanceInMinimumTouchTargettz77jQw(long j, long j2) {
        if (getMeasuredWidth() >= Float.intBitsToFloat((int) (j2 >> 32)) && getMeasuredHeight() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jM608calculateMinimumTouchTargetPaddingE7KxVPU = m608calculateMinimumTouchTargetPaddingE7KxVPU(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM608calculateMinimumTouchTargetPaddingE7KxVPU >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM608calculateMinimumTouchTargetPaddingE7KxVPU & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - getMeasuredWidth());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - getMeasuredHeight()))) & 4294967295L);
        if ((fIntBitsToFloat <= 0.0f && fIntBitsToFloat2 <= 0.0f) || Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) > fIntBitsToFloat || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) > fIntBitsToFloat2) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
    }

    public final void draw(Canvas canvas, GraphicsLayer graphicsLayer) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer == null) {
            long j = this.position;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            canvas.translate(f, f2);
            drawContainedDrawModifiers(canvas, graphicsLayer);
            canvas.translate(-f, -f2);
            return;
        }
        GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
        CanvasDrawScope canvasDrawScope = graphicsLayerOwnerLayer.scope;
        graphicsLayerOwnerLayer.updateDisplayList();
        graphicsLayerOwnerLayer.drawnWithEnabledZ = graphicsLayerOwnerLayer.graphicsLayer.impl.shadowElevation > 0.0f;
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
        canvasDrawScope$drawContext$1.setCanvas(canvas);
        canvasDrawScope$drawContext$1.graphicsLayer = graphicsLayer;
        GraphicsLayerKt.drawLayer(canvasDrawScope, graphicsLayerOwnerLayer.graphicsLayer);
    }

    public final void drawContainedDrawModifiers(Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinator;
        Canvas canvas2;
        GraphicsLayer graphicsLayer2;
        Modifier.Node nodeM612headH91voCI = m612headH91voCI(4);
        if (nodeM612headH91voCI == null) {
            performDraw(canvas, graphicsLayer);
            return;
        }
        LayoutNode layoutNode = this.layoutNode;
        layoutNode.getClass();
        LayoutNodeDrawScope layoutNodeDrawScope = ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).sharedDrawScope;
        long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(this.measuredSize);
        layoutNodeDrawScope.getClass();
        MutableVector mutableVector = null;
        while (nodeM612headH91voCI != null) {
            if (nodeM612headH91voCI instanceof DrawModifierNode) {
                nodeCoordinator = this;
                canvas2 = canvas;
                graphicsLayer2 = graphicsLayer;
                layoutNodeDrawScope.m587drawDirecteZhPAX0$ui_release(canvas2, jM764toSizeozmzZPI, nodeCoordinator, (DrawModifierNode) nodeM612headH91voCI, graphicsLayer2);
            } else {
                nodeCoordinator = this;
                canvas2 = canvas;
                graphicsLayer2 = graphicsLayer;
                if ((nodeM612headH91voCI.kindSet & 4) != 0 && (nodeM612headH91voCI instanceof DelegatingNode)) {
                    int i = 0;
                    for (Modifier.Node node = ((DelegatingNode) nodeM612headH91voCI).delegate; node != null; node = node.child) {
                        if ((node.kindSet & 4) != 0) {
                            i++;
                            if (i == 1) {
                                nodeM612headH91voCI = node;
                            } else {
                                if (mutableVector == null) {
                                    mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                }
                                if (nodeM612headH91voCI != null) {
                                    mutableVector.add(nodeM612headH91voCI);
                                    nodeM612headH91voCI = null;
                                }
                                mutableVector.add(node);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                canvas = canvas2;
                this = nodeCoordinator;
                graphicsLayer = graphicsLayer2;
            }
            nodeM612headH91voCI = DelegatableNodeKt.access$pop(mutableVector);
            canvas = canvas2;
            this = nodeCoordinator;
            graphicsLayer = graphicsLayer2;
        }
    }

    public abstract void ensureLookaheadDelegateCreated();

    public final NodeCoordinator findCommonAncestor$ui_release(NodeCoordinator nodeCoordinator) {
        LayoutNode parent$ui_release = nodeCoordinator.layoutNode;
        LayoutNode layoutNode = this.layoutNode;
        if (parent$ui_release == layoutNode) {
            Modifier.Node tail = nodeCoordinator.getTail();
            Modifier.Node tail2 = getTail();
            if (!tail2.node.isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for (Modifier.Node node = tail2.node.parent; node != null; node = node.parent) {
                if ((node.kindSet & 2) != 0 && node == tail) {
                    return nodeCoordinator;
                }
            }
            return this;
        }
        while (parent$ui_release.depth > layoutNode.depth) {
            parent$ui_release = parent$ui_release.getParent$ui_release();
            parent$ui_release.getClass();
        }
        LayoutNode parent$ui_release2 = layoutNode;
        while (parent$ui_release2.depth > parent$ui_release.depth) {
            parent$ui_release2 = parent$ui_release2.getParent$ui_release();
            parent$ui_release2.getClass();
        }
        while (parent$ui_release != parent$ui_release2) {
            parent$ui_release = parent$ui_release.getParent$ui_release();
            parent$ui_release2 = parent$ui_release2.getParent$ui_release();
            if (parent$ui_release == null || parent$ui_release2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (parent$ui_release2 != layoutNode) {
            if (parent$ui_release != nodeCoordinator.layoutNode) {
                return parent$ui_release.nodes.innerCoordinator;
            }
            return nodeCoordinator;
        }
        return this;
    }

    /* JADX INFO: renamed from: fromParentPosition-8S9VItk, reason: not valid java name */
    public final long m610fromParentPosition8S9VItk(long j, boolean z) {
        if (z || !this.isPlacedUnderMotionFrameOfReference) {
            long j2 = this.position;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
            j = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
            float[] fArrM636getInverseMatrix3i98HWw = graphicsLayerOwnerLayer.m636getInverseMatrix3i98HWw();
            if (fArrM636getInverseMatrix3i98HWw == null) {
                return 9187343241974906880L;
            }
            if (!graphicsLayerOwnerLayer.isIdentity) {
                return Matrix.m451mapMKHz9U(j, fArrM636getInverseMatrix3i98HWw);
            }
        }
        return j;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable getChild() {
        return this.wrapped;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.layoutNode.density.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.layoutNode.density.getFontScale();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean getHasMeasureResult() {
        return this._measureResult != null;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final LayoutDirection getLayoutDirection() {
        return this.layoutNode.layoutDirection;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    public abstract LookaheadDelegate getLookaheadDelegate();

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult getMeasureResult$ui_release() {
        MeasureResult measureResult = this._measureResult;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    /* JADX INFO: renamed from: getMinimumTouchTargetSize-NH-jbRc, reason: not valid java name */
    public final long m611getMinimumTouchTargetSizeNHjbRc() {
        return this.layerDensity.mo59toSizeXkaWNTQ(this.layoutNode.viewConfiguration.mo586getMinimumTouchTargetSizeMYxV2XQ());
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable getParent() {
        return this.wrappedBy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measurable
    public final Object getParentData() {
        LayoutNode layoutNode = this.layoutNode;
        if (!layoutNode.nodes.m606hasH91voCI$ui_release(64)) {
            return null;
        }
        getTail();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        for (Modifier.Node node = layoutNode.nodes.tail; node != null; node = node.parent) {
            if ((node.kindSet & 64) != 0) {
                ?? Access$pop = node;
                ?? mutableVector = 0;
                while (Access$pop != 0) {
                    if (Access$pop instanceof ParentDataModifierNode) {
                        ref$ObjectRef.element = ((ParentDataModifierNode) Access$pop).modifyParentData(layoutNode.density, ref$ObjectRef.element);
                    } else if ((Access$pop.kindSet & 64) != 0 && (Access$pop instanceof DelegatingNode)) {
                        Modifier.Node node2 = ((DelegatingNode) Access$pop).delegate;
                        int i = 0;
                        Access$pop = Access$pop;
                        mutableVector = mutableVector;
                        while (node2 != null) {
                            if ((node2.kindSet & 64) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    Access$pop = node2;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                    }
                                    if (Access$pop != 0) {
                                        mutableVector.add(Access$pop);
                                        Access$pop = 0;
                                    }
                                    mutableVector.add(node2);
                                }
                            }
                            node2 = node2.child;
                            Access$pop = Access$pop;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    Access$pop = DelegatableNodeKt.access$pop(mutableVector);
                }
            }
        }
        return ref$ObjectRef.element;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates getParentLayoutCoordinates() {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        onCoordinatesUsed$ui_release();
        return this.layoutNode.nodes.outerCoordinator.wrappedBy;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: getPosition-nOcc-ac */
    public final long mo592getPositionnOccac() {
        return this.position;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public final long mo551getSizeYbymL2g() {
        return this.measuredSize;
    }

    public abstract Modifier.Node getTail();

    /* JADX INFO: renamed from: head-H91voCI, reason: not valid java name */
    public final Modifier.Node m612headH91voCI(int i) {
        boolean zM624getIncludeSelfInTraversalH91voCI = NodeKindKt.m624getIncludeSelfInTraversalH91voCI(i);
        Modifier.Node tail = getTail();
        if (!zM624getIncludeSelfInTraversalH91voCI && (tail = tail.parent) == null) {
            return null;
        }
        for (Modifier.Node nodeHeadNode = headNode(zM624getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & i) != 0; nodeHeadNode = nodeHeadNode.child) {
            if ((nodeHeadNode.kindSet & i) != 0) {
                return nodeHeadNode;
            }
            if (nodeHeadNode == tail) {
                return null;
            }
        }
        return null;
    }

    public final Modifier.Node headNode(boolean z) {
        Modifier.Node tail;
        NodeChain nodeChain = this.layoutNode.nodes;
        if (nodeChain.outerCoordinator == this) {
            return nodeChain.head;
        }
        if (!z) {
            NodeCoordinator nodeCoordinator = this.wrappedBy;
            if (nodeCoordinator != null) {
                return nodeCoordinator.getTail();
            }
            return null;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        if (nodeCoordinator2 == null || (tail = nodeCoordinator2.getTail()) == null) {
            return null;
        }
        return tail.child;
    }

    /* JADX INFO: renamed from: hit-5ShdDok, reason: not valid java name */
    public final void m613hit5ShdDok(Modifier.Node node, HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z) {
        if (node == null) {
            mo582hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        int i2 = hitTestResult.hitDepth;
        hitTestResult.removeNodesInRange(i2 + 1, hitTestResult.values._size);
        hitTestResult.hitDepth++;
        hitTestResult.values.add(node);
        hitTestResult.distanceFromEdgeAndFlags.add(HitTestResultKt.DistanceAndFlags(-1.0f, z, false));
        m613hit5ShdDok(NodeCoordinatorKt.m623access$nextUntilhw7D004(node, hitTestSource.mo622entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z);
        hitTestResult.hitDepth = i2;
    }

    /* JADX INFO: renamed from: hitNear-Fh5PU_I, reason: not valid java name */
    public final void m614hitNearFh5PU_I(Modifier.Node node, HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z, float f) {
        if (node == null) {
            mo582hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        int i2 = hitTestResult.hitDepth;
        hitTestResult.removeNodesInRange(i2 + 1, hitTestResult.values._size);
        hitTestResult.hitDepth++;
        hitTestResult.values.add(node);
        hitTestResult.distanceFromEdgeAndFlags.add(HitTestResultKt.DistanceAndFlags(f, z, false));
        m616outOfBoundsHit8NAm7pk(NodeCoordinatorKt.m623access$nextUntilhw7D004(node, hitTestSource.mo622entityTypeOLwlOKw()), hitTestSource, j, hitTestResult, i, z, f, true);
        hitTestResult.hitDepth = i2;
    }

    /* JADX INFO: renamed from: hitTest-qzLsGqo, reason: not valid java name */
    public final void m615hitTestqzLsGqo(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z) {
        boolean z2;
        boolean z3;
        Modifier.Node nodeM612headH91voCI = m612headH91voCI(hitTestSource.mo622entityTypeOLwlOKw());
        if (!m620withinLayerBoundsk4lQ0M(j)) {
            if (i == 1) {
                float fM609distanceInMinimumTouchTargettz77jQw = m609distanceInMinimumTouchTargettz77jQw(j, m611getMinimumTouchTargetSizeNHjbRc());
                if ((Float.floatToRawIntBits(fM609distanceInMinimumTouchTargettz77jQw) & Integer.MAX_VALUE) < 2139095040) {
                    if (hitTestResult.hitDepth != hitTestResult.values._size - 1) {
                        if (DistanceAndFlags.m577compareTo9YPOF3E(hitTestResult.m581findBestHitDistancefn2tFes(), HitTestResultKt.DistanceAndFlags(fM609distanceInMinimumTouchTargettz77jQw, false, false)) <= 0) {
                            return;
                        }
                    }
                    m614hitNearFh5PU_I(nodeM612headH91voCI, hitTestSource, j, hitTestResult, i, false, fM609distanceInMinimumTouchTargettz77jQw);
                    return;
                }
                return;
            }
            return;
        }
        if (nodeM612headH91voCI == null) {
            mo582hitTestChildqzLsGqo(hitTestSource, j, hitTestResult, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < getMeasuredWidth() && fIntBitsToFloat2 < getMeasuredHeight()) {
            m613hit5ShdDok(nodeM612headH91voCI, hitTestSource, j, hitTestResult, i, z);
            return;
        }
        float fM609distanceInMinimumTouchTargettz77jQw2 = i == 1 ? m609distanceInMinimumTouchTargettz77jQw(j, m611getMinimumTouchTargetSizeNHjbRc()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fM609distanceInMinimumTouchTargettz77jQw2) & Integer.MAX_VALUE) < 2139095040) {
            if (hitTestResult.hitDepth != hitTestResult.values._size - 1) {
                z2 = z;
                if (DistanceAndFlags.m577compareTo9YPOF3E(hitTestResult.m581findBestHitDistancefn2tFes(), HitTestResultKt.DistanceAndFlags(fM609distanceInMinimumTouchTargettz77jQw2, z2, false)) > 0) {
                }
                m616outOfBoundsHit8NAm7pk(nodeM612headH91voCI, hitTestSource, j, hitTestResult, i, z2, fM609distanceInMinimumTouchTargettz77jQw2, z3);
            }
            z2 = z;
            z3 = true;
            m616outOfBoundsHit8NAm7pk(nodeM612headH91voCI, hitTestSource, j, hitTestResult, i, z2, fM609distanceInMinimumTouchTargettz77jQw2, z3);
        }
        z2 = z;
        z3 = false;
        m616outOfBoundsHit8NAm7pk(nodeM612headH91voCI, hitTestSource, j, hitTestResult, i, z2, fM609distanceInMinimumTouchTargettz77jQw2, z3);
    }

    /* JADX INFO: renamed from: hitTestChild-qzLsGqo */
    public void mo582hitTestChildqzLsGqo(HitTestSource hitTestSource, long j, HitTestResult hitTestResult, int i, boolean z) {
        NodeCoordinator nodeCoordinator = this.wrapped;
        if (nodeCoordinator != null) {
            nodeCoordinator.m615hitTestqzLsGqo(hitTestSource, nodeCoordinator.m610fromParentPosition8S9VItk(j, true), hitTestResult, i, z);
        }
    }

    public final void invalidateLayer() {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ((GraphicsLayerOwnerLayer) ownedLayer).invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            nodeCoordinator.invalidateLayer();
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean isAttached() {
        return getTail().isAttached;
    }

    public final boolean isTransparent() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        NodeCoordinator nodeCoordinator = this.wrappedBy;
        if (nodeCoordinator != null) {
            return nodeCoordinator.isTransparent();
        }
        return false;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return (this.layer == null || this.released || !this.layoutNode.isAttached()) ? false : true;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!layoutCoordinates.isAttached()) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinates " + layoutCoordinates + " is not attached!");
        }
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui_release();
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        MutableRect mutableRect = this._rectCache;
        if (mutableRect == null) {
            mutableRect = new MutableRect();
            this._rectCache = mutableRect;
        }
        mutableRect.left = 0.0f;
        mutableRect.top = 0.0f;
        mutableRect.right = (int) (layoutCoordinates.mo551getSizeYbymL2g() >> 32);
        mutableRect.bottom = (int) (layoutCoordinates.mo551getSizeYbymL2g() & 4294967295L);
        while (coordinator != nodeCoordinatorFindCommonAncestor$ui_release) {
            coordinator.rectInParent$ui_release(mutableRect, z, false);
            if (mutableRect.isEmpty()) {
                return Rect.Zero;
            }
            coordinator = coordinator.wrappedBy;
            coordinator.getClass();
        }
        ancestorToLocal(nodeCoordinatorFindCommonAncestor$ui_release, mutableRect, z);
        return new Rect(mutableRect.left, mutableRect.top, mutableRect.right, mutableRect.bottom);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    public final long mo552localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        return mo553localPositionOfS_NoaFU(layoutCoordinates, j, true);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-S_NoaFU */
    public final long mo553localPositionOfS_NoaFU(LayoutCoordinates layoutCoordinates, long j, boolean z) {
        if (layoutCoordinates instanceof LookaheadLayoutCoordinates) {
            LookaheadLayoutCoordinates lookaheadLayoutCoordinates = (LookaheadLayoutCoordinates) layoutCoordinates;
            lookaheadLayoutCoordinates.lookaheadDelegate.coordinator.onCoordinatesUsed$ui_release();
            return lookaheadLayoutCoordinates.mo553localPositionOfS_NoaFU(this, j ^ (-9223372034707292160L), z) ^ (-9223372034707292160L);
        }
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui_release();
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        while (coordinator != nodeCoordinatorFindCommonAncestor$ui_release) {
            OwnedLayer ownedLayer = coordinator.layer;
            if (ownedLayer != null) {
                GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
                float[] fArrM637getMatrixsQKQjiQ = graphicsLayerOwnerLayer.m637getMatrixsQKQjiQ();
                if (!graphicsLayerOwnerLayer.isIdentity) {
                    j = Matrix.m451mapMKHz9U(j, fArrM637getMatrixsQKQjiQ);
                }
            }
            if (z || !coordinator.isPlacedUnderMotionFrameOfReference) {
                j = IntOffsetKt.m754plusNvtHpc(j, coordinator.position);
            }
            coordinator = coordinator.wrappedBy;
            coordinator.getClass();
        }
        return m607ancestorToLocalS_NoaFU(nodeCoordinatorFindCommonAncestor$ui_release, j, z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    public final long mo554localToRootMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        onCoordinatesUsed$ui_release();
        while (this != null) {
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
                float[] fArrM637getMatrixsQKQjiQ = graphicsLayerOwnerLayer.m637getMatrixsQKQjiQ();
                if (!graphicsLayerOwnerLayer.isIdentity) {
                    j = Matrix.m451mapMKHz9U(j, fArrM637getMatrixsQKQjiQ);
                }
            }
            j = IntOffsetKt.m754plusNvtHpc(j, this.position);
            this = this.wrappedBy;
        }
        return j;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToScreen-MK-Hz9U */
    public final long mo555localToScreenMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode)).m628localToScreenMKHz9U(mo554localToRootMKHz9U(j));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    public final long mo556localToWindowMKHz9U(long j) {
        long jMo554localToRootMKHz9U = mo554localToRootMKHz9U(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode);
        androidComposeView.recalculateWindowPosition();
        return Matrix.m451mapMKHz9U(jMo554localToRootMKHz9U, androidComposeView.viewToWindowMatrix);
    }

    public final void onCoordinatesUsed$ui_release() {
        this.layoutNode.layoutDelegate.onCoordinatesUsed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void onMeasured() {
        Modifier.Node tail;
        boolean zM624getIncludeSelfInTraversalH91voCI = NodeKindKt.m624getIncludeSelfInTraversalH91voCI(128);
        Modifier.Node nodeHeadNode = headNode(zM624getIncludeSelfInTraversalH91voCI);
        if (nodeHeadNode == null || (nodeHeadNode.node.aggregateChildKindSet & 128) == 0) {
            return;
        }
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (!zM624getIncludeSelfInTraversalH91voCI) {
                tail = getTail().parent;
                if (tail == null) {
                }
            }
            tail = getTail();
            for (Modifier.Node nodeHeadNode2 = headNode(zM624getIncludeSelfInTraversalH91voCI); nodeHeadNode2 != null; nodeHeadNode2 = nodeHeadNode2.child) {
                if ((nodeHeadNode2.aggregateChildKindSet & 128) == 0) {
                    break;
                }
                if ((nodeHeadNode2.kindSet & 128) != 0) {
                    ?? Access$pop = nodeHeadNode2;
                    ?? mutableVector = 0;
                    while (Access$pop != 0) {
                        if (Access$pop instanceof LayoutAwareModifierNode) {
                            ((LayoutAwareModifierNode) Access$pop).mo50onRemeasuredozmzZPI(this.measuredSize);
                        } else if ((Access$pop.kindSet & 128) != 0 && (Access$pop instanceof DelegatingNode)) {
                            Modifier.Node node = ((DelegatingNode) Access$pop).delegate;
                            int i = 0;
                            Access$pop = Access$pop;
                            mutableVector = mutableVector;
                            while (node != null) {
                                if ((node.kindSet & 128) != 0) {
                                    i++;
                                    mutableVector = mutableVector;
                                    if (i == 1) {
                                        Access$pop = node;
                                    } else {
                                        if (mutableVector == 0) {
                                            mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                        }
                                        if (Access$pop != 0) {
                                            mutableVector.add(Access$pop);
                                            Access$pop = 0;
                                        }
                                        mutableVector.add(node);
                                    }
                                }
                                node = node.child;
                                Access$pop = Access$pop;
                                mutableVector = mutableVector;
                            }
                            if (i == 1) {
                            }
                        }
                        Access$pop = DelegatableNodeKt.access$pop(mutableVector);
                    }
                }
                if (nodeHeadNode2 == tail) {
                    break;
                }
            }
        } finally {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void onPlaced() {
        boolean zM624getIncludeSelfInTraversalH91voCI = NodeKindKt.m624getIncludeSelfInTraversalH91voCI(128);
        Modifier.Node tail = getTail();
        if (!zM624getIncludeSelfInTraversalH91voCI && (tail = tail.parent) == null) {
            return;
        }
        for (Modifier.Node nodeHeadNode = headNode(zM624getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & 128) != 0; nodeHeadNode = nodeHeadNode.child) {
            if ((nodeHeadNode.kindSet & 128) != 0) {
                ?? Access$pop = nodeHeadNode;
                ?? mutableVector = 0;
                while (Access$pop != 0) {
                    if (Access$pop instanceof LayoutAwareModifierNode) {
                        ((LayoutAwareModifierNode) Access$pop).onPlaced(this);
                    } else if ((Access$pop.kindSet & 128) != 0 && (Access$pop instanceof DelegatingNode)) {
                        Modifier.Node node = ((DelegatingNode) Access$pop).delegate;
                        int i = 0;
                        Access$pop = Access$pop;
                        mutableVector = mutableVector;
                        while (node != null) {
                            if ((node.kindSet & 128) != 0) {
                                i++;
                                mutableVector = mutableVector;
                                if (i == 1) {
                                    Access$pop = node;
                                } else {
                                    if (mutableVector == 0) {
                                        mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                    }
                                    if (Access$pop != 0) {
                                        mutableVector.add(Access$pop);
                                        Access$pop = 0;
                                    }
                                    mutableVector.add(node);
                                }
                            }
                            node = node.child;
                            Access$pop = Access$pop;
                            mutableVector = mutableVector;
                        }
                        if (i == 1) {
                        }
                    }
                    Access$pop = DelegatableNodeKt.access$pop(mutableVector);
                }
            }
            if (nodeHeadNode == tail) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0197 A[PHI: r4
  0x0197: PHI (r4v8 ??) = (r4v1 ??), (r4v1 ??), (r4v10 ??) binds: [B:52:0x0161, B:54:0x0165, B:68:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v17, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX INFO: renamed from: outOfBoundsHit-8NAm7pk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m616outOfBoundsHit8NAm7pk(final androidx.compose.ui.Modifier.Node r19, final androidx.compose.ui.node.NodeCoordinator.HitTestSource r20, final long r21, final androidx.compose.ui.node.HitTestResult r23, final int r24, final boolean r25, final float r26, final boolean r27) {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.m616outOfBoundsHit8NAm7pk(androidx.compose.ui.Modifier$Node, androidx.compose.ui.node.NodeCoordinator$HitTestSource, long, androidx.compose.ui.node.HitTestResult, int, boolean, float, boolean):void");
    }

    public abstract void performDraw(Canvas canvas, GraphicsLayer graphicsLayer);

    @Override // androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo564placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer);

    /* JADX INFO: renamed from: placeSelf-MLgxB_4, reason: not valid java name */
    public final void m617placeSelfMLgxB_4(long j, float f, Function1 function1, GraphicsLayer graphicsLayer) {
        LayoutNode layoutNode = this.layoutNode;
        if (graphicsLayer != null) {
            if (function1 != null) {
                InlineClassHelperKt.throwIllegalArgumentException("both ways to create layers shouldn't be used together");
            }
            if (this.explicitLayer != graphicsLayer) {
                this.explicitLayer = null;
                updateLayerBlock(null, false);
                this.explicitLayer = graphicsLayer;
            }
            if (this.layer == null) {
                Owner ownerRequireOwner = LayoutNodeKt.requireOwner(layoutNode);
                Function2 function2 = this._drawBlock;
                if (function2 == null) {
                    NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(this, new NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(this));
                    this._drawBlock = nodeCoordinator$drawBlock$1;
                    function2 = nodeCoordinator$drawBlock$1;
                }
                Function0 function0 = this.invalidateParentLayer;
                OwnedLayer ownedLayerCreateLayer = ((AndroidComposeView) ownerRequireOwner).createLayer(function2, function0, graphicsLayer);
                GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayerCreateLayer;
                graphicsLayerOwnerLayer.m639resizeozmzZPI(this.measuredSize);
                graphicsLayerOwnerLayer.m638movegyyYBs(j);
                this.layer = ownedLayerCreateLayer;
                layoutNode.innerLayerCoordinatorIsDirty = true;
                ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
            }
        } else {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                updateLayerBlock(null, false);
            }
            updateLayerBlock(function1, false);
        }
        if (!IntOffset.m750equalsimpl0(this.position, j)) {
            ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).voteFrameRate(-4.0f);
            this.position = j;
            layoutNode.layoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                ((GraphicsLayerOwnerLayer) ownedLayer).m638movegyyYBs(j);
            } else {
                NodeCoordinator nodeCoordinator = this.wrappedBy;
                if (nodeCoordinator != null) {
                    nodeCoordinator.invalidateLayer();
                }
            }
            LookaheadCapablePlaceable.invalidateAlignmentLinesFromPositionChange(this);
            Owner owner = layoutNode.owner;
            if (owner != null) {
                ((AndroidComposeView) owner).onLayoutChange(layoutNode);
            }
        }
        this.zIndex = f;
        if (!this.isPlacingForAlignment) {
            captureRulersIfNeeded$ui_release(getMeasureResult$ui_release());
        }
        if (this == layoutNode.nodes.outerCoordinator) {
            ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).rectManager.m650onLayoutPositionChanged70tqf50(layoutNode, j, !layoutNode.layoutDelegate.measurePassDelegate.placedOnce);
        }
    }

    public final void rectInParent$ui_release(MutableRect mutableRect, boolean z, boolean z2) {
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            if (this.isClipping) {
                if (z2) {
                    long jM611getMinimumTouchTargetSizeNHjbRc = m611getMinimumTouchTargetSizeNHjbRc();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM611getMinimumTouchTargetSizeNHjbRc >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM611getMinimumTouchTargetSizeNHjbRc & 4294967295L)) / 2.0f;
                    long j = this.measuredSize;
                    mutableRect.intersect(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (j >> 32)) + fIntBitsToFloat, ((int) (j & 4294967295L)) + fIntBitsToFloat2);
                } else if (z) {
                    long j2 = this.measuredSize;
                    mutableRect.intersect(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (mutableRect.isEmpty()) {
                    return;
                }
            }
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
            float[] fArrM637getMatrixsQKQjiQ = graphicsLayerOwnerLayer.m637getMatrixsQKQjiQ();
            if (!graphicsLayerOwnerLayer.isIdentity) {
                if (fArrM637getMatrixsQKQjiQ == null) {
                    mutableRect.left = 0.0f;
                    mutableRect.top = 0.0f;
                    mutableRect.right = 0.0f;
                    mutableRect.bottom = 0.0f;
                } else {
                    Matrix.m452mapimpl(fArrM637getMatrixsQKQjiQ, mutableRect);
                }
            }
        }
        long j3 = this.position;
        float f = (int) (j3 >> 32);
        mutableRect.left += f;
        mutableRect.right += f;
        float f2 = (int) (j3 & 4294967295L);
        mutableRect.top += f2;
        mutableRect.bottom += f2;
    }

    public final void releaseLayer() {
        if (this.layer != null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
            }
            updateLayerBlock(null, false);
            this.layoutNode.requestRelayout$ui_release(false);
        }
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void replace$ui_release() {
        GraphicsLayer graphicsLayer = this.explicitLayer;
        if (graphicsLayer != null) {
            mo564placeAtf8xVGno(this.position, this.zIndex, graphicsLayer);
        } else {
            mo550placeAtf8xVGno(this.position, this.zIndex, this.layerBlock);
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U */
    public final long mo557screenToLocalMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return mo553localPositionOfS_NoaFU(LayoutCoordinatesKt.findRootCoordinates(this), ((AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode)).m631screenToLocalMKHz9U(j), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [androidx.compose.runtime.collection.MutableVector] */
    public final void setMeasureResult$ui_release(MeasureResult measureResult) {
        NodeCoordinator nodeCoordinator;
        LayoutNode layoutNode = this.layoutNode;
        MeasureResult measureResult2 = this._measureResult;
        if (measureResult != measureResult2) {
            this._measureResult = measureResult;
            int i = 0;
            if (measureResult2 == null || measureResult.getWidth() != measureResult2.getWidth() || measureResult.getHeight() != measureResult2.getHeight()) {
                int width = measureResult.getWidth();
                int height = measureResult.getHeight();
                OwnedLayer ownedLayer = this.layer;
                if (ownedLayer != null) {
                    ((GraphicsLayerOwnerLayer) ownedLayer).m639resizeozmzZPI((((long) width) << 32) | (((long) height) & 4294967295L));
                } else if (layoutNode.isPlaced() && (nodeCoordinator = this.wrappedBy) != null) {
                    nodeCoordinator.invalidateLayer();
                }
                m565setMeasuredSizeozmzZPI((((long) height) & 4294967295L) | (((long) width) << 32));
                if (this.layerBlock != null) {
                    updateLayerParameters(false);
                }
                boolean zM624getIncludeSelfInTraversalH91voCI = NodeKindKt.m624getIncludeSelfInTraversalH91voCI(4);
                Modifier.Node tail = getTail();
                if (zM624getIncludeSelfInTraversalH91voCI || (tail = tail.parent) != null) {
                    for (Modifier.Node nodeHeadNode = headNode(zM624getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & 4) != 0; nodeHeadNode = nodeHeadNode.child) {
                        if ((nodeHeadNode.kindSet & 4) != 0) {
                            ?? Access$pop = nodeHeadNode;
                            ?? mutableVector = 0;
                            while (Access$pop != 0) {
                                if (Access$pop instanceof DrawModifierNode) {
                                    ((DrawModifierNode) Access$pop).onMeasureResultChanged();
                                } else if ((Access$pop.kindSet & 4) != 0 && (Access$pop instanceof DelegatingNode)) {
                                    Modifier.Node node = ((DelegatingNode) Access$pop).delegate;
                                    int i2 = 0;
                                    Access$pop = Access$pop;
                                    mutableVector = mutableVector;
                                    while (node != null) {
                                        if ((node.kindSet & 4) != 0) {
                                            i2++;
                                            mutableVector = mutableVector;
                                            if (i2 == 1) {
                                                Access$pop = node;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                                }
                                                if (Access$pop != 0) {
                                                    mutableVector.add(Access$pop);
                                                    Access$pop = 0;
                                                }
                                                mutableVector.add(node);
                                            }
                                        }
                                        node = node.child;
                                        Access$pop = Access$pop;
                                        mutableVector = mutableVector;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                Access$pop = DelegatableNodeKt.access$pop(mutableVector);
                            }
                        }
                        if (nodeHeadNode == tail) {
                            break;
                        }
                    }
                }
                Owner owner = layoutNode.owner;
                if (owner != null) {
                    ((AndroidComposeView) owner).onLayoutChange(layoutNode);
                }
            }
            MutableObjectIntMap mutableObjectIntMap = this.oldAlignmentLines;
            if ((mutableObjectIntMap == null || mutableObjectIntMap._size == 0) && measureResult.getAlignmentLines().isEmpty()) {
                return;
            }
            MutableObjectIntMap mutableObjectIntMap2 = this.oldAlignmentLines;
            Map alignmentLines = measureResult.getAlignmentLines();
            if (mutableObjectIntMap2 != null && mutableObjectIntMap2._size == alignmentLines.size()) {
                Object[] objArr = mutableObjectIntMap2.keys;
                int[] iArr = mutableObjectIntMap2.values;
                long[] jArr = mutableObjectIntMap2.metadata;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) alignmentLines.get((AlignmentLine) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            layoutNode.layoutDelegate.measurePassDelegate.alignmentLines.onAlignmentsChanged();
            MutableObjectIntMap mutableObjectIntMap3 = this.oldAlignmentLines;
            if (mutableObjectIntMap3 == null) {
                MutableObjectIntMap mutableObjectIntMap4 = ObjectIntMapKt.EmptyObjectIntMap;
                mutableObjectIntMap3 = new MutableObjectIntMap();
                this.oldAlignmentLines = mutableObjectIntMap3;
            }
            mutableObjectIntMap3.clear();
            for (Map.Entry entry : measureResult.getAlignmentLines().entrySet()) {
                mutableObjectIntMap3.set(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    public final Rect touchBoundsInRoot() {
        if (getTail().isAttached) {
            LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(this);
            MutableRect mutableRect = this._rectCache;
            if (mutableRect == null) {
                mutableRect = new MutableRect();
                this._rectCache = mutableRect;
            }
            long jM608calculateMinimumTouchTargetPaddingE7KxVPU = m608calculateMinimumTouchTargetPaddingE7KxVPU(m611getMinimumTouchTargetSizeNHjbRc());
            int i = (int) (jM608calculateMinimumTouchTargetPaddingE7KxVPU >> 32);
            mutableRect.left = -Float.intBitsToFloat(i);
            int i2 = (int) (jM608calculateMinimumTouchTargetPaddingE7KxVPU & 4294967295L);
            mutableRect.top = -Float.intBitsToFloat(i2);
            mutableRect.right = Float.intBitsToFloat(i) + getMeasuredWidth();
            mutableRect.bottom = Float.intBitsToFloat(i2) + getMeasuredHeight();
            while (this != layoutCoordinatesFindRootCoordinates) {
                this.rectInParent$ui_release(mutableRect, false, true);
                if (!mutableRect.isEmpty()) {
                    this = this.wrappedBy;
                    this.getClass();
                }
            }
            return new Rect(mutableRect.left, mutableRect.top, mutableRect.right, mutableRect.bottom);
        }
        return Rect.Zero;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: transformFrom-EL8BTi8 */
    public final void mo558transformFromEL8BTi8(LayoutCoordinates layoutCoordinates, float[] fArr) {
        NodeCoordinator coordinator = toCoordinator(layoutCoordinates);
        coordinator.onCoordinatesUsed$ui_release();
        NodeCoordinator nodeCoordinatorFindCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        Matrix.m453resetimpl(fArr);
        coordinator.m619transformToAncestorEL8BTi8(nodeCoordinatorFindCommonAncestor$ui_release, fArr);
        m618transformFromAncestorEL8BTi8(nodeCoordinatorFindCommonAncestor$ui_release, fArr);
    }

    /* JADX INFO: renamed from: transformFromAncestor-EL8BTi8, reason: not valid java name */
    public final void m618transformFromAncestorEL8BTi8(NodeCoordinator nodeCoordinator, float[] fArr) {
        float[] fArrM636getInverseMatrix3i98HWw;
        if (Intrinsics.areEqual(nodeCoordinator, this)) {
            return;
        }
        NodeCoordinator nodeCoordinator2 = this.wrappedBy;
        nodeCoordinator2.getClass();
        nodeCoordinator2.m618transformFromAncestorEL8BTi8(nodeCoordinator, fArr);
        if (!IntOffset.m750equalsimpl0(this.position, 0L)) {
            float[] fArr2 = tmpMatrix;
            Matrix.m453resetimpl(fArr2);
            long j = this.position;
            Matrix.m455translateimpl(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            Matrix.m454timesAssign58bKbWc(fArr, fArr2);
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer == null || (fArrM636getInverseMatrix3i98HWw = ((GraphicsLayerOwnerLayer) ownedLayer).m636getInverseMatrix3i98HWw()) == null) {
            return;
        }
        Matrix.m454timesAssign58bKbWc(fArr, fArrM636getInverseMatrix3i98HWw);
    }

    /* JADX INFO: renamed from: transformToAncestor-EL8BTi8, reason: not valid java name */
    public final void m619transformToAncestorEL8BTi8(NodeCoordinator nodeCoordinator, float[] fArr) {
        while (!this.equals(nodeCoordinator)) {
            OwnedLayer ownedLayer = this.layer;
            if (ownedLayer != null) {
                Matrix.m454timesAssign58bKbWc(fArr, ((GraphicsLayerOwnerLayer) ownedLayer).m637getMatrixsQKQjiQ());
            }
            if (!IntOffset.m750equalsimpl0(this.position, 0L)) {
                float[] fArr2 = tmpMatrix;
                Matrix.m453resetimpl(fArr2);
                Matrix.m455translateimpl(fArr2, (int) (r0 >> 32), (int) (r0 & 4294967295L));
                Matrix.m454timesAssign58bKbWc(fArr, fArr2);
            }
            this = this.wrappedBy;
            this.getClass();
        }
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: transformToScreen-58bKbWc */
    public final void mo559transformToScreen58bKbWc(float[] fArr) {
        Owner ownerRequireOwner = LayoutNodeKt.requireOwner(this.layoutNode);
        NodeCoordinator coordinator = toCoordinator(LayoutCoordinatesKt.findRootCoordinates(this));
        m619transformToAncestorEL8BTi8(coordinator, fArr);
        if (ownerRequireOwner instanceof AndroidComposeView) {
            ((AndroidComposeView) ownerRequireOwner).m627localToScreen58bKbWc(fArr);
            return;
        }
        long jMo555localToScreenMKHz9U = coordinator.mo555localToScreenMKHz9U(0L);
        if ((9223372034707292159L & jMo555localToScreenMKHz9U) != 9205357640488583168L) {
            Matrix.m455translateimpl(fArr, Float.intBitsToFloat((int) (jMo555localToScreenMKHz9U >> 32)), Float.intBitsToFloat((int) (jMo555localToScreenMKHz9U & 4294967295L)));
        }
    }

    public final void updateLayerBlock(Function1 function1, boolean z) {
        Owner owner;
        MutableVector mutableVector;
        Reference referencePoll;
        if (function1 != null && this.explicitLayer != null) {
            InlineClassHelperKt.throwIllegalArgumentException("layerBlock can't be provided when explicitLayer is provided");
        }
        LayoutNode layoutNode = this.layoutNode;
        boolean z2 = (!z && this.layerBlock == function1 && Intrinsics.areEqual(this.layerDensity, layoutNode.density) && this.layerLayoutDirection == layoutNode.layoutDirection) ? false : true;
        this.layerDensity = layoutNode.density;
        this.layerLayoutDirection = layoutNode.layoutDirection;
        boolean zIsAttached = layoutNode.isAttached();
        Function0 function0 = this.invalidateParentLayer;
        if (zIsAttached && function1 != null) {
            this.layerBlock = function1;
            if (this.layer != null) {
                if (z2 && updateLayerParameters(true)) {
                    ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).rectManager.onLayoutLayerPositionalPropertiesChanged(layoutNode);
                    return;
                }
                return;
            }
            Owner ownerRequireOwner = LayoutNodeKt.requireOwner(layoutNode);
            Function2 function2 = this._drawBlock;
            if (function2 == null) {
                NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(this, new NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(this));
                this._drawBlock = nodeCoordinator$drawBlock$1;
                function2 = nodeCoordinator$drawBlock$1;
            }
            OwnedLayer ownedLayerCreateLayer = ((AndroidComposeView) ownerRequireOwner).createLayer(function2, function0, null);
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayerCreateLayer;
            graphicsLayerOwnerLayer.m639resizeozmzZPI(this.measuredSize);
            graphicsLayerOwnerLayer.m638movegyyYBs(this.position);
            this.layer = ownedLayerCreateLayer;
            updateLayerParameters(true);
            layoutNode.innerLayerCoordinatorIsDirty = true;
            ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
            return;
        }
        this.layerBlock = null;
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer2 = (GraphicsLayerOwnerLayer) ownedLayer;
            graphicsLayerOwnerLayer2.drawBlock = null;
            graphicsLayerOwnerLayer2.invalidateParentLayer = null;
            graphicsLayerOwnerLayer2.isDestroyed = true;
            graphicsLayerOwnerLayer2.setDirty(false);
            GraphicsContext graphicsContext = graphicsLayerOwnerLayer2.context;
            if (graphicsContext != null) {
                graphicsContext.releaseGraphicsLayer(graphicsLayerOwnerLayer2.graphicsLayer);
                AndroidComposeView androidComposeView = graphicsLayerOwnerLayer2.ownerView;
                WeakCache weakCache = androidComposeView.layerCache;
                do {
                    ReferenceQueue referenceQueue = weakCache.referenceQueue;
                    mutableVector = weakCache.values;
                    referencePoll = referenceQueue.poll();
                    if (referencePoll != null) {
                        mutableVector.remove(referencePoll);
                    }
                } while (referencePoll != null);
                mutableVector.add(new java.lang.ref.WeakReference(graphicsLayerOwnerLayer2, weakCache.referenceQueue));
                androidComposeView.dirtyLayers.remove(graphicsLayerOwnerLayer2);
            }
            layoutNode.innerLayerCoordinatorIsDirty = true;
            ((NodeCoordinator$invalidateParentLayer$1) function0).invoke();
            if (getTail().isAttached && layoutNode.isPlaced() && (owner = layoutNode.owner) != null) {
                ((AndroidComposeView) owner).onLayoutChange(layoutNode);
            }
        }
        this.layer = null;
        this.lastLayerDrawingWasSkipped = false;
    }

    public final boolean updateLayerParameters(boolean z) {
        float f;
        AndroidComposeView androidComposeView;
        long j;
        boolean z2;
        boolean z3;
        Owner owner;
        int i;
        RenderEffect renderEffect;
        Function0 function0;
        LayoutNode layoutNode = this.layoutNode;
        if (this.explicitLayer != null) {
            return false;
        }
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer == null) {
            if (this.layerBlock == null) {
                return false;
            }
            InlineClassHelperKt.throwIllegalStateException("null layer with a non-null layerBlock");
            return false;
        }
        final Function1 function1 = this.layerBlock;
        if (function1 == null) {
            throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("updateLayerParameters requires a non-null layerBlock");
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = graphicsLayerScope;
        reusableGraphicsLayerScope.setScaleX(1.0f);
        reusableGraphicsLayerScope.setScaleY(1.0f);
        reusableGraphicsLayerScope.setAlpha(1.0f);
        reusableGraphicsLayerScope.setTranslationX(0.0f);
        reusableGraphicsLayerScope.setTranslationY(0.0f);
        reusableGraphicsLayerScope.setShadowElevation(0.0f);
        long j2 = GraphicsLayerScopeKt.DefaultShadowColor;
        reusableGraphicsLayerScope.m458setAmbientShadowColor8_81llA(j2);
        reusableGraphicsLayerScope.m460setSpotShadowColor8_81llA(j2);
        reusableGraphicsLayerScope.setRotationZ(0.0f);
        if (reusableGraphicsLayerScope.cameraDistance != 8.0f) {
            reusableGraphicsLayerScope.mutatedFields |= LineageHardwareManager.FEATURE_TOUCH_HOVERING;
            reusableGraphicsLayerScope.cameraDistance = 8.0f;
        }
        long j3 = TransformOrigin.Center;
        reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(j3);
        reusableGraphicsLayerScope.setShape(RectangleShapeKt.RectangleShape);
        reusableGraphicsLayerScope.setClip(false);
        reusableGraphicsLayerScope.setRenderEffect(null);
        if (reusableGraphicsLayerScope.blendMode != 3) {
            reusableGraphicsLayerScope.mutatedFields |= LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
            reusableGraphicsLayerScope.blendMode = 3;
        }
        reusableGraphicsLayerScope.m459setCompositingStrategyaDBOjCE(0);
        reusableGraphicsLayerScope.size = 9205357640488583168L;
        reusableGraphicsLayerScope.outline = null;
        reusableGraphicsLayerScope.mutatedFields = 0;
        reusableGraphicsLayerScope.graphicsDensity = layoutNode.density;
        reusableGraphicsLayerScope.layoutDirection = layoutNode.layoutDirection;
        reusableGraphicsLayerScope.size = IntSizeKt.m764toSizeozmzZPI(this.measuredSize);
        ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).snapshotObserver.observeReads$ui_release(this, onCommitAffectingLayerParams, new Function0() { // from class: androidx.compose.ui.node.NodeCoordinator.updateLayerParameters.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Function1 function12 = function1;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = NodeCoordinator.graphicsLayerScope;
                function12.invoke(reusableGraphicsLayerScope2);
                reusableGraphicsLayerScope2.outline = reusableGraphicsLayerScope2.shape.mo45createOutlinePq9zytI(reusableGraphicsLayerScope2.size, reusableGraphicsLayerScope2.layoutDirection, reusableGraphicsLayerScope2.graphicsDensity);
                return Unit.INSTANCE;
            }
        });
        LayerPositionalProperties layerPositionalProperties = this.layerPositionalProperties;
        if (layerPositionalProperties == null) {
            layerPositionalProperties = new LayerPositionalProperties();
            this.layerPositionalProperties = layerPositionalProperties;
        }
        LayerPositionalProperties layerPositionalProperties2 = tmpLayerPositionalProperties;
        layerPositionalProperties2.getClass();
        layerPositionalProperties2.scaleX = layerPositionalProperties.scaleX;
        layerPositionalProperties2.scaleY = layerPositionalProperties.scaleY;
        layerPositionalProperties2.translationX = layerPositionalProperties.translationX;
        layerPositionalProperties2.translationY = layerPositionalProperties.translationY;
        layerPositionalProperties2.rotationZ = layerPositionalProperties.rotationZ;
        layerPositionalProperties2.cameraDistance = layerPositionalProperties.cameraDistance;
        layerPositionalProperties2.transformOrigin = layerPositionalProperties.transformOrigin;
        float f2 = reusableGraphicsLayerScope.scaleX;
        layerPositionalProperties.scaleX = f2;
        layerPositionalProperties.scaleY = reusableGraphicsLayerScope.scaleY;
        layerPositionalProperties.translationX = reusableGraphicsLayerScope.translationX;
        layerPositionalProperties.translationY = reusableGraphicsLayerScope.translationY;
        layerPositionalProperties.rotationZ = reusableGraphicsLayerScope.rotationZ;
        layerPositionalProperties.cameraDistance = reusableGraphicsLayerScope.cameraDistance;
        long j4 = reusableGraphicsLayerScope.transformOrigin;
        layerPositionalProperties.transformOrigin = j4;
        GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
        AndroidComposeView androidComposeView2 = graphicsLayerOwnerLayer.ownerView;
        int i2 = graphicsLayerOwnerLayer.mutatedFields | reusableGraphicsLayerScope.mutatedFields;
        graphicsLayerOwnerLayer.layoutDirection = reusableGraphicsLayerScope.layoutDirection;
        graphicsLayerOwnerLayer.density = reusableGraphicsLayerScope.graphicsDensity;
        int i3 = i2 & LineageHardwareManager.FEATURE_AUTO_CONTRAST;
        if (i3 != 0) {
            graphicsLayerOwnerLayer.transformOrigin = j4;
        }
        if ((i2 & 1) != 0) {
            GraphicsLayerV29 graphicsLayerV29 = graphicsLayerOwnerLayer.graphicsLayer.impl;
            if (graphicsLayerV29.scaleX != f2) {
                graphicsLayerV29.scaleX = f2;
                graphicsLayerV29.renderNode.setScaleX(f2);
            }
        }
        if ((i2 & 2) != 0) {
            GraphicsLayer graphicsLayer = graphicsLayerOwnerLayer.graphicsLayer;
            float f3 = reusableGraphicsLayerScope.scaleY;
            GraphicsLayerV29 graphicsLayerV292 = graphicsLayer.impl;
            if (graphicsLayerV292.scaleY != f3) {
                graphicsLayerV292.scaleY = f3;
                graphicsLayerV292.renderNode.setScaleY(f3);
            }
        }
        if ((i2 & 4) != 0) {
            graphicsLayerOwnerLayer.graphicsLayer.setAlpha(reusableGraphicsLayerScope.alpha);
        }
        if ((i2 & 8) != 0) {
            GraphicsLayer graphicsLayer2 = graphicsLayerOwnerLayer.graphicsLayer;
            float f4 = reusableGraphicsLayerScope.translationX;
            GraphicsLayerV29 graphicsLayerV293 = graphicsLayer2.impl;
            if (graphicsLayerV293.translationX != f4) {
                graphicsLayerV293.translationX = f4;
                graphicsLayerV293.renderNode.setTranslationX(f4);
            }
        }
        if ((i2 & 16) != 0) {
            GraphicsLayer graphicsLayer3 = graphicsLayerOwnerLayer.graphicsLayer;
            float f5 = reusableGraphicsLayerScope.translationY;
            GraphicsLayerV29 graphicsLayerV294 = graphicsLayer3.impl;
            if (graphicsLayerV294.translationY != f5) {
                graphicsLayerV294.translationY = f5;
                graphicsLayerV294.renderNode.setTranslationY(f5);
            }
        }
        if ((i2 & 32) != 0) {
            GraphicsLayer graphicsLayer4 = graphicsLayerOwnerLayer.graphicsLayer;
            float f6 = reusableGraphicsLayerScope.shadowElevation;
            f = 0.0f;
            GraphicsLayerV29 graphicsLayerV295 = graphicsLayer4.impl;
            if (graphicsLayerV295.shadowElevation != f6) {
                graphicsLayerV295.shadowElevation = f6;
                graphicsLayerV295.renderNode.setElevation(f6);
                graphicsLayer4.outlineDirty = true;
                graphicsLayer4.configureOutlineAndClip();
            }
            if (reusableGraphicsLayerScope.shadowElevation > 0.0f && !graphicsLayerOwnerLayer.drawnWithEnabledZ && (function0 = graphicsLayerOwnerLayer.invalidateParentLayer) != null) {
                function0.invoke();
            }
        } else {
            f = 0.0f;
        }
        if ((i2 & 64) != 0) {
            GraphicsLayer graphicsLayer5 = graphicsLayerOwnerLayer.graphicsLayer;
            long j5 = reusableGraphicsLayerScope.ambientShadowColor;
            GraphicsLayerV29 graphicsLayerV296 = graphicsLayer5.impl;
            androidComposeView = androidComposeView2;
            long j6 = graphicsLayerV296.ambientShadowColor;
            int i4 = Color.$r8$clinit;
            if (!ULong.m2651equalsimpl0(j5, j6)) {
                graphicsLayerV296.ambientShadowColor = j5;
                graphicsLayerV296.renderNode.setAmbientShadowColor(ColorKt.m445toArgb8_81llA(j5));
            }
        } else {
            androidComposeView = androidComposeView2;
        }
        if ((i2 & 128) != 0) {
            GraphicsLayer graphicsLayer6 = graphicsLayerOwnerLayer.graphicsLayer;
            long j7 = reusableGraphicsLayerScope.spotShadowColor;
            GraphicsLayerV29 graphicsLayerV297 = graphicsLayer6.impl;
            long j8 = graphicsLayerV297.spotShadowColor;
            int i5 = Color.$r8$clinit;
            if (!ULong.m2651equalsimpl0(j7, j8)) {
                graphicsLayerV297.spotShadowColor = j7;
                graphicsLayerV297.renderNode.setSpotShadowColor(ColorKt.m445toArgb8_81llA(j7));
            }
        }
        if ((i2 & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
            GraphicsLayer graphicsLayer7 = graphicsLayerOwnerLayer.graphicsLayer;
            float f7 = reusableGraphicsLayerScope.rotationZ;
            GraphicsLayerV29 graphicsLayerV298 = graphicsLayer7.impl;
            if (graphicsLayerV298.rotationZ != f7) {
                graphicsLayerV298.rotationZ = f7;
                graphicsLayerV298.renderNode.setRotationZ(f7);
            }
        }
        if ((i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
            GraphicsLayerV29 graphicsLayerV299 = graphicsLayerOwnerLayer.graphicsLayer.impl;
        }
        if ((i2 & 512) != 0) {
            GraphicsLayerV29 graphicsLayerV2910 = graphicsLayerOwnerLayer.graphicsLayer.impl;
        }
        if ((i2 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0) {
            GraphicsLayer graphicsLayer8 = graphicsLayerOwnerLayer.graphicsLayer;
            float f8 = reusableGraphicsLayerScope.cameraDistance;
            GraphicsLayerV29 graphicsLayerV2911 = graphicsLayer8.impl;
            if (graphicsLayerV2911.cameraDistance != f8) {
                graphicsLayerV2911.cameraDistance = f8;
                graphicsLayerV2911.renderNode.setCameraDistance(f8);
            }
        }
        if (i3 == 0) {
            j = 4294967295L;
        } else if (TransformOrigin.m464equalsimpl0(graphicsLayerOwnerLayer.transformOrigin, j3)) {
            graphicsLayerOwnerLayer.graphicsLayer.m506setPivotOffsetk4lQ0M(9205357640488583168L);
            j = 4294967295L;
        } else {
            j = 4294967295L;
            graphicsLayerOwnerLayer.graphicsLayer.m506setPivotOffsetk4lQ0M((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (graphicsLayerOwnerLayer.transformOrigin >> 32)) * ((int) (graphicsLayerOwnerLayer.size >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (graphicsLayerOwnerLayer.transformOrigin & 4294967295L)) * ((int) (graphicsLayerOwnerLayer.size & 4294967295L)))) & 4294967295L));
        }
        if ((i2 & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0) {
            GraphicsLayer graphicsLayer9 = graphicsLayerOwnerLayer.graphicsLayer;
            boolean z4 = reusableGraphicsLayerScope.clip;
            if (graphicsLayer9.clip != z4) {
                graphicsLayer9.clip = z4;
                graphicsLayer9.outlineDirty = true;
                graphicsLayer9.configureOutlineAndClip();
            }
        }
        if ((131072 & i2) != 0) {
            GraphicsLayer graphicsLayer10 = graphicsLayerOwnerLayer.graphicsLayer;
            BlurEffect blurEffect = reusableGraphicsLayerScope.renderEffect;
            GraphicsLayerV29 graphicsLayerV2912 = graphicsLayer10.impl;
            if (!Intrinsics.areEqual(graphicsLayerV2912.renderEffect, blurEffect)) {
                graphicsLayerV2912.renderEffect = blurEffect;
                RenderNode renderNode = graphicsLayerV2912.renderNode;
                if (blurEffect != null) {
                    RenderEffect renderEffectCreateBlurEffect = blurEffect.internalRenderEffect;
                    if (renderEffectCreateBlurEffect == null) {
                        float f9 = blurEffect.radiusX;
                        float f10 = blurEffect.radiusY;
                        int i6 = blurEffect.edgeTreatment;
                        if (f9 == f && f10 == f) {
                            float f11 = f;
                            renderEffectCreateBlurEffect = RenderEffect.createOffsetEffect(f11, f11);
                        } else {
                            renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f9, f10, AndroidTileMode_androidKt.m428toAndroidTileMode0vamqd0(i6));
                        }
                        blurEffect.internalRenderEffect = renderEffectCreateBlurEffect;
                    }
                    renderEffect = renderEffectCreateBlurEffect;
                } else {
                    renderEffect = null;
                }
                renderNode.setRenderEffect(renderEffect);
            }
        }
        if ((262144 & i2) != 0) {
            graphicsLayerOwnerLayer.graphicsLayer.setColorFilter(null);
        }
        if ((i2 & LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) != 0) {
            GraphicsLayer graphicsLayer11 = graphicsLayerOwnerLayer.graphicsLayer;
            int i7 = reusableGraphicsLayerScope.blendMode;
            GraphicsLayerV29 graphicsLayerV2913 = graphicsLayer11.impl;
            if (graphicsLayerV2913.blendMode != i7) {
                graphicsLayerV2913.blendMode = i7;
                Paint paint = graphicsLayerV2913.layerPaint;
                if (paint == null) {
                    paint = new Paint();
                    graphicsLayerV2913.layerPaint = paint;
                }
                paint.setBlendMode(AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(i7));
                graphicsLayerV2913.updateLayerProperties();
            }
        }
        if ((32768 & i2) != 0) {
            GraphicsLayer graphicsLayer12 = graphicsLayerOwnerLayer.graphicsLayer;
            int i8 = reusableGraphicsLayerScope.compositingStrategy;
            if (i8 == 0) {
                i = 0;
            } else if (i8 == 1) {
                i = 1;
            } else {
                i = 2;
                if (i8 != 2) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            GraphicsLayerV29 graphicsLayerV2914 = graphicsLayer12.impl;
            if (graphicsLayerV2914.compositingStrategy != i) {
                graphicsLayerV2914.compositingStrategy = i;
                graphicsLayerV2914.updateLayerProperties();
            }
        }
        if ((i2 & 7963) != 0) {
            graphicsLayerOwnerLayer.isMatrixDirty = true;
            graphicsLayerOwnerLayer.isInverseMatrixDirty = true;
        }
        if (Intrinsics.areEqual(graphicsLayerOwnerLayer.outline, reusableGraphicsLayerScope.outline)) {
            z2 = true;
            z3 = false;
        } else {
            Outline outline = reusableGraphicsLayerScope.outline;
            graphicsLayerOwnerLayer.outline = outline;
            if (outline == null) {
                z2 = true;
                z3 = z2;
            } else {
                GraphicsLayer graphicsLayer13 = graphicsLayerOwnerLayer.graphicsLayer;
                if (outline instanceof Outline.Rectangle) {
                    Rect rect = ((Outline.Rectangle) outline).rect;
                    float f12 = rect.left;
                    float f13 = rect.top;
                    graphicsLayer13.m508setRoundRectOutlineTNW_H78(0.0f, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & j), (((long) Float.floatToRawIntBits(rect.right - f12)) << 32) | (((long) Float.floatToRawIntBits(rect.bottom - f13)) & j));
                } else if (outline instanceof Outline.Generic) {
                    AndroidPath androidPath = ((Outline.Generic) outline).path;
                    graphicsLayer13.internalOutline = null;
                    graphicsLayer13.roundRectOutlineSize = 9205357640488583168L;
                    graphicsLayer13.roundRectOutlineTopLeft = 0L;
                    graphicsLayer13.roundRectCornerRadius = 0.0f;
                    graphicsLayer13.outlineDirty = true;
                    graphicsLayer13.usePathForClip = false;
                    graphicsLayer13.outlinePath = androidPath;
                    graphicsLayer13.configureOutlineAndClip();
                } else {
                    if (!(outline instanceof Outline.Rounded)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Outline.Rounded rounded = (Outline.Rounded) outline;
                    AndroidPath androidPath2 = rounded.roundRectPath;
                    if (androidPath2 != null) {
                        graphicsLayer13.internalOutline = null;
                        graphicsLayer13.roundRectOutlineSize = 9205357640488583168L;
                        graphicsLayer13.roundRectOutlineTopLeft = 0L;
                        graphicsLayer13.roundRectCornerRadius = 0.0f;
                        z2 = true;
                        graphicsLayer13.outlineDirty = true;
                        graphicsLayer13.usePathForClip = false;
                        graphicsLayer13.outlinePath = androidPath2;
                        graphicsLayer13.configureOutlineAndClip();
                    } else {
                        z2 = true;
                        RoundRect roundRect = rounded.roundRect;
                        graphicsLayer13.m508setRoundRectOutlineTNW_H78(Float.intBitsToFloat((int) (roundRect.bottomLeftCornerRadius >> 32)), (((long) Float.floatToRawIntBits(roundRect.left)) << 32) | (((long) Float.floatToRawIntBits(roundRect.top)) & j), (((long) Float.floatToRawIntBits(roundRect.getWidth())) << 32) | (((long) Float.floatToRawIntBits(roundRect.getHeight())) & j));
                    }
                    z3 = z2;
                }
                z2 = true;
                z3 = z2;
            }
        }
        graphicsLayerOwnerLayer.mutatedFields = reusableGraphicsLayerScope.mutatedFields;
        if (i2 != 0 || z3) {
            ViewParent parent = androidComposeView.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(androidComposeView, androidComposeView);
            }
            if (androidComposeView.isArrEnabled) {
                androidComposeView.voteFrameRate(0.0f);
            }
        }
        boolean z5 = this.isClipping;
        this.isClipping = reusableGraphicsLayerScope.clip;
        this.lastLayerAlpha = reusableGraphicsLayerScope.alpha;
        boolean z6 = (layerPositionalProperties2.scaleX == layerPositionalProperties.scaleX && layerPositionalProperties2.scaleY == layerPositionalProperties.scaleY && layerPositionalProperties2.translationX == layerPositionalProperties.translationX && layerPositionalProperties2.translationY == layerPositionalProperties.translationY && layerPositionalProperties2.rotationZ == layerPositionalProperties.rotationZ && layerPositionalProperties2.cameraDistance == layerPositionalProperties.cameraDistance && TransformOrigin.m464equalsimpl0(layerPositionalProperties2.transformOrigin, layerPositionalProperties.transformOrigin)) ? z2 : false;
        boolean z7 = !z6;
        if (z && ((!z6 || z5 != this.isClipping) && (owner = layoutNode.owner) != null)) {
            ((AndroidComposeView) owner).onLayoutChange(layoutNode);
        }
        return z7;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    public final long mo560windowToLocalMKHz9U(long j) {
        if (!getTail().isAttached) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode);
        androidComposeView.recalculateWindowPosition();
        return mo553localPositionOfS_NoaFU(layoutCoordinatesFindRootCoordinates, Offset.m383minusMKHz9U(Matrix.m451mapMKHz9U(j, androidComposeView.windowToViewMatrix), layoutCoordinatesFindRootCoordinates.mo554localToRootMKHz9U(0L)), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x017c  */
    /* JADX INFO: renamed from: withinLayerBounds-k-4lQ0M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m620withinLayerBoundsk4lQ0M(long r24) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.NodeCoordinator.m620withinLayerBoundsk4lQ0M(long):boolean");
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LayoutCoordinates getCoordinates() {
        return this;
    }
}
