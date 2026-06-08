package androidx.compose.ui.semantics;

import android.graphics.Region;
import android.os.Trace;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SemanticsOwnerKt {
    public static final Rect DefaultFakeNodeBounds = new Rect(0.0f, 0.0f, 10.0f, 10.0f);

    public static final MutableIntObjectMap getAllUncoveredSemanticsNodesToIntObjectMap(SemanticsOwner semanticsOwner) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            SemanticsNode unmergedRootSemanticsNode = semanticsOwner.getUnmergedRootSemanticsNode();
            LayoutNode layoutNode = unmergedRootSemanticsNode.layoutNode;
            if (layoutNode.isPlaced() && layoutNode.isAttached()) {
                MutableIntObjectMap mutableIntObjectMap = new MutableIntObjectMap(48);
                SemanticRegionImpl semanticRegionImpl = new SemanticRegionImpl();
                Region region = new Region();
                semanticRegionImpl.region = region;
                VarHandle.storeStoreFence();
                IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(unmergedRootSemanticsNode.getBoundsInRoot());
                region.set(intRectRoundToIntRect.left, intRectRoundToIntRect.top, intRectRoundToIntRect.right, intRectRoundToIntRect.bottom);
                SemanticRegionImpl semanticRegionImpl2 = new SemanticRegionImpl();
                semanticRegionImpl2.region = new Region();
                VarHandle.storeStoreFence();
                getAllUncoveredSemanticsNodesToIntObjectMap$lambda$2$findAllSemanticNodesRecursive$1(semanticRegionImpl, unmergedRootSemanticsNode, mutableIntObjectMap, unmergedRootSemanticsNode, semanticRegionImpl2);
                return mutableIntObjectMap;
            }
            return IntObjectMapKt.EmptyIntObjectMap;
        } finally {
            Trace.endSection();
        }
    }

    public static final void getAllUncoveredSemanticsNodesToIntObjectMap$lambda$2$findAllSemanticNodesRecursive$1(SemanticRegionImpl semanticRegionImpl, SemanticsNode semanticsNode, MutableIntObjectMap mutableIntObjectMap, SemanticsNode semanticsNode2, SemanticRegionImpl semanticRegionImpl2) {
        Rect rectLocalBoundingBoxOf;
        int i = semanticsNode.id;
        LayoutNode layoutNode = semanticsNode2.layoutNode;
        int i2 = semanticsNode2.id;
        boolean z = (layoutNode.isPlaced() && layoutNode.isAttached()) ? false : true;
        if (!semanticRegionImpl.region.isEmpty() || i2 == i) {
            if (!z || semanticsNode2.isFake) {
                Object objFindSemanticsModifierNodeToGetBounds = semanticsNode2.findSemanticsModifierNodeToGetBounds();
                if (objFindSemanticsModifierNodeToGetBounds == null) {
                    rectLocalBoundingBoxOf = layoutNode.nodes.innerCoordinator.touchBoundsInRoot();
                } else {
                    Modifier.Node node = ((Modifier.Node) objFindSemanticsModifierNodeToGetBounds).node;
                    boolean z2 = SemanticsConfigurationKt.getOrNull(semanticsNode2.unmergedConfig, SemanticsActions.OnClick) != null;
                    if (!node.node.isAttached) {
                        rectLocalBoundingBoxOf = Rect.Zero;
                    } else if (z2) {
                        rectLocalBoundingBoxOf = DelegatableNodeKt.m576requireCoordinator64DMado(node, 8).touchBoundsInRoot();
                    } else {
                        NodeCoordinator nodeCoordinatorM576requireCoordinator64DMado = DelegatableNodeKt.m576requireCoordinator64DMado(node, 8);
                        rectLocalBoundingBoxOf = LayoutCoordinatesKt.findRootCoordinates(nodeCoordinatorM576requireCoordinator64DMado).localBoundingBoxOf(nodeCoordinatorM576requireCoordinator64DMado, true);
                    }
                }
                IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(rectLocalBoundingBoxOf);
                semanticRegionImpl2.region.set(intRectRoundToIntRect.left, intRectRoundToIntRect.top, intRectRoundToIntRect.right, intRectRoundToIntRect.bottom);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!semanticRegionImpl2.region.op(semanticRegionImpl.region, Region.Op.INTERSECT)) {
                    if (semanticsNode2.isFake) {
                        SemanticsNode parent = semanticsNode2.getParent();
                        mutableIntObjectMap.set(i2, new SemanticsNodeWithAdjustedBounds(semanticsNode2, IntRectKt.roundToIntRect((parent == null || !parent.layoutNode.isPlaced()) ? DefaultFakeNodeBounds : parent.getBoundsInRoot())));
                        return;
                    } else {
                        if (i2 == -1) {
                            android.graphics.Rect bounds = semanticRegionImpl2.region.getBounds();
                            mutableIntObjectMap.set(i2, new SemanticsNodeWithAdjustedBounds(semanticsNode2, new IntRect(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                android.graphics.Rect bounds2 = semanticRegionImpl2.region.getBounds();
                mutableIntObjectMap.set(i2, new SemanticsNodeWithAdjustedBounds(semanticsNode2, new IntRect(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(4, semanticsNode2);
                for (int size = children$ui_release$default.size() - 1; -1 < size; size--) {
                    if (!((SemanticsNode) children$ui_release$default.get(size)).getConfig().props.containsKey(SemanticsProperties.LinkTestMarker)) {
                        getAllUncoveredSemanticsNodesToIntObjectMap$lambda$2$findAllSemanticNodesRecursive$1(semanticRegionImpl, semanticsNode, mutableIntObjectMap, (SemanticsNode) children$ui_release$default.get(size), semanticRegionImpl2);
                    }
                }
                if (isImportantForAccessibility(semanticsNode2)) {
                    semanticRegionImpl.region.op(intRectRoundToIntRect.left, intRectRoundToIntRect.top, intRectRoundToIntRect.right, intRectRoundToIntRect.bottom, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final boolean isHidden(SemanticsNode semanticsNode) {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = semanticsNode.findCoordinatorToGetBounds$ui_release();
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null ? nodeCoordinatorFindCoordinatorToGetBounds$ui_release.isTransparent() : false) {
            return true;
        }
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ContentDescription;
        if (semanticsConfiguration.props.containsKey(SemanticsProperties.HideFromAccessibility)) {
            return true;
        }
        return semanticsConfiguration.props.containsKey(SemanticsProperties.InvisibleToUser);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean isImportantForAccessibility(androidx.compose.ui.semantics.SemanticsNode r14) {
        /*
            boolean r0 = isHidden(r14)
            r1 = 0
            if (r0 != 0) goto L5b
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r14.unmergedConfig
            boolean r0 = r14.isMergingSemanticsOfDescendants
            if (r0 != 0) goto L59
            androidx.collection.MutableScatterMap r14 = r14.props
            java.lang.Object[] r0 = r14.keys
            java.lang.Object[] r2 = r14.values
            long[] r14 = r14.metadata
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5b
            r4 = r1
        L1b:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L54
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L35:
            if (r9 >= r7) goto L52
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r2[r10]
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r11
            boolean r10 = r11.isImportantForAccessibility
            if (r10 == 0) goto L4e
            goto L59
        L4e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L52:
            if (r7 != r8) goto L5b
        L54:
            if (r4 == r3) goto L5b
            int r4 = r4 + 1
            goto L1b
        L59:
            r14 = 1
            return r14
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsOwnerKt.isImportantForAccessibility(androidx.compose.ui.semantics.SemanticsNode):boolean");
    }
}
