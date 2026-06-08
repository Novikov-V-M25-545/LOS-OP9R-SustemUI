package androidx.compose.ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.ApproachIntrinsicsMeasureScope;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScopeImpl;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.Api30Impl;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutModifierNodeCoordinator extends NodeCoordinator {
    public static final AndroidPaint modifierBoundsPaint;
    public ApproachMeasureScopeImpl approachMeasureScope;
    public LayoutModifierNode layoutModifierNode;
    public Constraints lookaheadConstraints;
    public LookaheadDelegateForLayoutModifierNode lookaheadDelegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LookaheadDelegateForLayoutModifierNode extends LookaheadDelegate {
        public LookaheadDelegateForLayoutModifierNode() {
            super(LayoutModifierNodeCoordinator.this);
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int calculateAlignmentLine(AlignmentLine alignmentLine) {
            int iAccess$calculateAlignmentAndPlaceChildAsNeeded = LayoutModifierNodeCoordinatorKt.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
            this.cachedAlignmentLinesMap.set(iAccess$calculateAlignmentAndPlaceChildAsNeeded, alignmentLine);
            return iAccess$calculateAlignmentAndPlaceChildAsNeeded;
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final int maxIntrinsicHeight(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.layoutModifierNode;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.wrapped;
            nodeCoordinator.getClass();
            LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.maxIntrinsicHeight(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final int maxIntrinsicWidth(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.layoutModifierNode;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.wrapped;
            nodeCoordinator.getClass();
            LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.maxIntrinsicWidth(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public final Placeable mo549measureBRTryo0(long j) {
            m566setMeasurementConstraintsBRTryo0(j);
            Constraints constraintsM717boximpl = Constraints.m717boximpl(j);
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            layoutModifierNodeCoordinator.lookaheadConstraints = constraintsM717boximpl;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.layoutModifierNode;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.wrapped;
            nodeCoordinator.getClass();
            LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
            lookaheadDelegate.getClass();
            LookaheadDelegate.access$set_measureResult(this, layoutModifierNode.mo7measure3p2s80s(this, lookaheadDelegate, j));
            return this;
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final int minIntrinsicHeight(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.layoutModifierNode;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.wrapped;
            nodeCoordinator.getClass();
            LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.minIntrinsicHeight(this, lookaheadDelegate, i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final int minIntrinsicWidth(int i) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.layoutModifierNode;
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.wrapped;
            nodeCoordinator.getClass();
            LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
            lookaheadDelegate.getClass();
            return layoutModifierNode.minIntrinsicWidth(this, lookaheadDelegate, i);
        }
    }

    static {
        AndroidPaint androidPaintPaint = AndroidPaint_androidKt.Paint();
        int i = Color.$r8$clinit;
        androidPaintPaint.m420setColor8_81llA(Color.Blue);
        androidPaintPaint.setStrokeWidth(1.0f);
        androidPaintPaint.m424setStylek9PVt8s(1);
        modifierBoundsPaint = androidPaintPaint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutModifierNodeCoordinator(LayoutNode layoutNode, LayoutModifierNode layoutModifierNode) {
        super(layoutNode);
        this.layoutModifierNode = layoutModifierNode;
        this.lookaheadDelegate = layoutNode.lookaheadRoot != null ? new LookaheadDelegateForLayoutModifierNode() : null;
        this.approachMeasureScope = (((Modifier.Node) layoutModifierNode).node.kindSet & 512) != 0 ? new ApproachMeasureScopeImpl(this, (ApproachLayoutModifierNode) layoutModifierNode) : null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int calculateAlignmentLine(AlignmentLine alignmentLine) {
        LookaheadDelegateForLayoutModifierNode lookaheadDelegateForLayoutModifierNode = this.lookaheadDelegate;
        if (lookaheadDelegateForLayoutModifierNode == null) {
            return LayoutModifierNodeCoordinatorKt.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
        }
        MutableObjectIntMap mutableObjectIntMap = lookaheadDelegateForLayoutModifierNode.cachedAlignmentLinesMap;
        int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(alignmentLine);
        return iFindKeyIndex >= 0 ? mutableObjectIntMap.values[iFindKeyIndex] : ConstraintSet.Layout.UNSET_GONE_MARGIN;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void ensureLookaheadDelegateCreated() {
        if (this.lookaheadDelegate == null) {
            this.lookaheadDelegate = new LookaheadDelegateForLayoutModifierNode();
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final LookaheadDelegate getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final Modifier.Node getTail() {
        return ((Modifier.Node) this.layoutModifierNode).node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.layout.Measurable
    public final int maxIntrinsicHeight(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        if (approachMeasureScopeImpl == null) {
            LayoutModifierNode layoutModifierNode = this.layoutModifierNode;
            NodeCoordinator nodeCoordinator = this.wrapped;
            nodeCoordinator.getClass();
            return layoutModifierNode.maxIntrinsicHeight(this, nodeCoordinator, i);
        }
        ApproachLayoutModifierNode approachLayoutModifierNode = approachMeasureScopeImpl.approachNode;
        NodeCoordinator nodeCoordinator2 = this.wrapped;
        nodeCoordinator2.getClass();
        NodeCoordinator nodeCoordinator3 = ((Modifier.Node) approachLayoutModifierNode).node.coordinator;
        nodeCoordinator3.getClass();
        LookaheadDelegate lookaheadDelegate = nodeCoordinator3.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return nodeCoordinator2.maxIntrinsicHeight(i);
        }
        return approachLayoutModifierNode.mo545approachMeasure3p2s80s(new ApproachIntrinsicsMeasureScope(approachMeasureScopeImpl, approachMeasureScopeImpl.getLayoutDirection()), new NodeMeasuringIntrinsics$DefaultIntrinsicMeasurable(nodeCoordinator2, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), ConstraintsKt.Constraints$default(0, i, 0, 0, 13)).getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.layout.Measurable
    public final int maxIntrinsicWidth(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        if (approachMeasureScopeImpl == null) {
            LayoutModifierNode layoutModifierNode = this.layoutModifierNode;
            NodeCoordinator nodeCoordinator = this.wrapped;
            nodeCoordinator.getClass();
            return layoutModifierNode.maxIntrinsicWidth(this, nodeCoordinator, i);
        }
        ApproachLayoutModifierNode approachLayoutModifierNode = approachMeasureScopeImpl.approachNode;
        NodeCoordinator nodeCoordinator2 = this.wrapped;
        nodeCoordinator2.getClass();
        NodeCoordinator nodeCoordinator3 = ((Modifier.Node) approachLayoutModifierNode).node.coordinator;
        nodeCoordinator3.getClass();
        LookaheadDelegate lookaheadDelegate = nodeCoordinator3.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return nodeCoordinator2.maxIntrinsicWidth(i);
        }
        return approachLayoutModifierNode.mo545approachMeasure3p2s80s(new ApproachIntrinsicsMeasureScope(approachMeasureScopeImpl, approachMeasureScopeImpl.getLayoutDirection()), new NodeMeasuringIntrinsics$DefaultIntrinsicMeasurable(nodeCoordinator2, NodeMeasuringIntrinsics$IntrinsicMinMax.Max, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), ConstraintsKt.Constraints$default(0, 0, 0, i, 7)).getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    @Override // androidx.compose.ui.layout.Measurable
    /* JADX INFO: renamed from: measure-BRTryo0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.layout.Placeable mo549measureBRTryo0(long r8) {
        /*
            r7 = this;
            boolean r0 = r7.forceMeasureWithLookaheadConstraints
            if (r0 == 0) goto L13
            androidx.compose.ui.unit.Constraints r8 = r7.lookaheadConstraints
            if (r8 == 0) goto Lb
            long r8 = r8.value
            goto L13
        Lb:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Lookahead constraints cannot be null in approach pass."
            r7.<init>(r8)
            throw r7
        L13:
            r7.m566setMeasurementConstraintsBRTryo0(r8)
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r7.approachMeasureScope
            if (r0 == 0) goto Lb4
            androidx.compose.ui.layout.ApproachLayoutModifierNode r1 = r0.approachNode
            long r2 = r0.mo544getLookaheadSizeYbymL2g()
            boolean r2 = r1.mo546isMeasurementApproachInProgressozmzZPI(r2)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L36
            androidx.compose.ui.unit.Constraints r2 = r7.lookaheadConstraints
            if (r2 != 0) goto L2d
            goto L36
        L2d:
            long r5 = r2.value
            int r2 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r2 == 0) goto L34
            goto L36
        L34:
            r2 = r4
            goto L37
        L36:
            r2 = r3
        L37:
            r0.approachMeasureRequired = r2
            if (r2 != 0) goto L42
            androidx.compose.ui.node.NodeCoordinator r2 = r7.wrapped
            r2.getClass()
            r2.forceMeasureWithLookaheadConstraints = r3
        L42:
            androidx.compose.ui.node.NodeCoordinator r2 = r7.wrapped
            r2.getClass()
            androidx.compose.ui.layout.MeasureResult r8 = r1.mo545approachMeasure3p2s80s(r0, r2, r8)
            androidx.compose.ui.node.NodeCoordinator r9 = r7.wrapped
            r9.getClass()
            r9.forceMeasureWithLookaheadConstraints = r4
            int r9 = r8.getWidth()
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r1 = r7.lookaheadDelegate
            r1.getClass()
            int r1 = r1.width
            if (r9 != r1) goto L6d
            int r9 = r8.getHeight()
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r1 = r7.lookaheadDelegate
            r1.getClass()
            int r1 = r1.height
            if (r9 != r1) goto L6d
            goto L6e
        L6d:
            r3 = r4
        L6e:
            boolean r9 = r0.approachMeasureRequired
            if (r9 != 0) goto Lbf
            androidx.compose.ui.node.NodeCoordinator r9 = r7.wrapped
            r9.getClass()
            long r0 = r9.measuredSize
            androidx.compose.ui.node.NodeCoordinator r9 = r7.wrapped
            r9.getClass()
            androidx.compose.ui.node.LookaheadDelegate r9 = r9.getLookaheadDelegate()
            if (r9 == 0) goto L8d
            long r4 = r9.m593getSizeYbymL2g$ui_release()
            androidx.compose.ui.unit.IntSize r9 = androidx.compose.ui.unit.IntSize.m760boximpl(r4)
            goto L8e
        L8d:
            r9 = 0
        L8e:
            boolean r9 = androidx.compose.ui.unit.IntSize.m761equalsimpl(r0, r9)
            if (r9 == 0) goto Lbf
            if (r3 != 0) goto Lbf
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1 r9 = new androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1
            r9.<init>()
            r9.$$delegate_0 = r8
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r8 = r7.lookaheadDelegate
            r8.getClass()
            int r8 = r8.width
            r9.width = r8
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r8 = r7.lookaheadDelegate
            r8.getClass()
            int r8 = r8.height
            r9.height = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r8 = r9
            goto Lbf
        Lb4:
            androidx.compose.ui.node.LayoutModifierNode r0 = r7.layoutModifierNode
            androidx.compose.ui.node.NodeCoordinator r1 = r7.wrapped
            r1.getClass()
            androidx.compose.ui.layout.MeasureResult r8 = r0.mo7measure3p2s80s(r7, r1, r8)
        Lbf:
            r7.setMeasureResult$ui_release(r8)
            r7.onMeasured()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutModifierNodeCoordinator.mo549measureBRTryo0(long):androidx.compose.ui.layout.Placeable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.layout.Measurable
    public final int minIntrinsicHeight(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        if (approachMeasureScopeImpl == null) {
            LayoutModifierNode layoutModifierNode = this.layoutModifierNode;
            NodeCoordinator nodeCoordinator = this.wrapped;
            nodeCoordinator.getClass();
            return layoutModifierNode.minIntrinsicHeight(this, nodeCoordinator, i);
        }
        ApproachLayoutModifierNode approachLayoutModifierNode = approachMeasureScopeImpl.approachNode;
        NodeCoordinator nodeCoordinator2 = this.wrapped;
        nodeCoordinator2.getClass();
        NodeCoordinator nodeCoordinator3 = ((Modifier.Node) approachLayoutModifierNode).node.coordinator;
        nodeCoordinator3.getClass();
        LookaheadDelegate lookaheadDelegate = nodeCoordinator3.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return nodeCoordinator2.minIntrinsicHeight(i);
        }
        return approachLayoutModifierNode.mo545approachMeasure3p2s80s(new ApproachIntrinsicsMeasureScope(approachMeasureScopeImpl, approachMeasureScopeImpl.getLayoutDirection()), new NodeMeasuringIntrinsics$DefaultIntrinsicMeasurable(nodeCoordinator2, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Height), ConstraintsKt.Constraints$default(0, i, 0, 0, 13)).getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.layout.Measurable
    public final int minIntrinsicWidth(int i) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        if (approachMeasureScopeImpl == null) {
            LayoutModifierNode layoutModifierNode = this.layoutModifierNode;
            NodeCoordinator nodeCoordinator = this.wrapped;
            nodeCoordinator.getClass();
            return layoutModifierNode.minIntrinsicWidth(this, nodeCoordinator, i);
        }
        ApproachLayoutModifierNode approachLayoutModifierNode = approachMeasureScopeImpl.approachNode;
        NodeCoordinator nodeCoordinator2 = this.wrapped;
        nodeCoordinator2.getClass();
        NodeCoordinator nodeCoordinator3 = ((Modifier.Node) approachLayoutModifierNode).node.coordinator;
        nodeCoordinator3.getClass();
        LookaheadDelegate lookaheadDelegate = nodeCoordinator3.getLookaheadDelegate();
        lookaheadDelegate.getClass();
        if (!lookaheadDelegate.getHasMeasureResult()) {
            return nodeCoordinator2.minIntrinsicWidth(i);
        }
        return approachLayoutModifierNode.mo545approachMeasure3p2s80s(new ApproachIntrinsicsMeasureScope(approachMeasureScopeImpl, approachMeasureScopeImpl.getLayoutDirection()), new NodeMeasuringIntrinsics$DefaultIntrinsicMeasurable(nodeCoordinator2, NodeMeasuringIntrinsics$IntrinsicMinMax.Min, NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width), ConstraintsKt.Constraints$default(0, 0, 0, i, 7)).getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onAfterPlaceAt$1() {
        /*
            r7 = this;
            boolean r0 = r7.isShallowPlacing
            if (r0 == 0) goto L5
            return
        L5:
            r7.onPlaced()
            androidx.compose.ui.layout.ApproachMeasureScopeImpl r0 = r7.approachMeasureScope
            r1 = 0
            if (r0 == 0) goto L63
            androidx.compose.ui.layout.ApproachLayoutModifierNode r2 = r0.approachNode
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r3 = r7.lookaheadDelegate
            r3.getClass()
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r3 = r3.lookaheadLayoutCoordinates
            androidx.compose.ui.layout.LookaheadCapablePlacementScope r4 = r7.placementScope
            boolean r2 = r2.isPlacementApproachInProgress(r4, r3)
            if (r2 != 0) goto L5b
            boolean r0 = r0.approachMeasureRequired
            if (r0 != 0) goto L5b
            long r2 = r7.measuredSize
            androidx.compose.ui.node.LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode r0 = r7.lookaheadDelegate
            r4 = 0
            if (r0 == 0) goto L32
            long r5 = r0.m593getSizeYbymL2g$ui_release()
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m760boximpl(r5)
            goto L33
        L32:
            r0 = r4
        L33:
            boolean r0 = androidx.compose.ui.unit.IntSize.m761equalsimpl(r2, r0)
            if (r0 == 0) goto L5b
            androidx.compose.ui.node.NodeCoordinator r0 = r7.wrapped
            r0.getClass()
            long r2 = r0.measuredSize
            androidx.compose.ui.node.NodeCoordinator r0 = r7.wrapped
            r0.getClass()
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L53
            long r4 = r0.m593getSizeYbymL2g$ui_release()
            androidx.compose.ui.unit.IntSize r4 = androidx.compose.ui.unit.IntSize.m760boximpl(r4)
        L53:
            boolean r0 = androidx.compose.ui.unit.IntSize.m761equalsimpl(r2, r4)
            if (r0 == 0) goto L5b
            r0 = 1
            goto L5c
        L5b:
            r0 = r1
        L5c:
            androidx.compose.ui.node.NodeCoordinator r2 = r7.wrapped
            r2.getClass()
            r2.forcePlaceWithLookaheadOffset = r0
        L63:
            androidx.compose.ui.layout.MeasureResult r0 = r7.getMeasureResult$ui_release()
            r0.placeChildren()
            androidx.compose.ui.node.NodeCoordinator r7 = r7.wrapped
            r7.getClass()
            r7.forcePlaceWithLookaheadOffset = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutModifierNodeCoordinator.onAfterPlaceAt$1():void");
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void performDraw(Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinator;
        NodeCoordinator nodeCoordinator2 = this.wrapped;
        nodeCoordinator2.getClass();
        nodeCoordinator2.draw(canvas, graphicsLayer);
        if (!Api30Impl.INSTANCE.isShowingLayoutBounds((AndroidComposeView) LayoutNodeKt.requireOwner(this.layoutNode)) || (nodeCoordinator = this.wrapped) == null) {
            return;
        }
        if (IntSize.m762equalsimpl0(this.measuredSize, nodeCoordinator.measuredSize) && IntOffset.m750equalsimpl0(nodeCoordinator.position, 0L)) {
            return;
        }
        long j = this.measuredSize;
        canvas.drawRect(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, modifierBoundsPaint);
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public final void mo550placeAtf8xVGno(long j, float f, Function1 function1) {
        if (this.forcePlaceWithLookaheadOffset) {
            LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
            lookaheadDelegate.getClass();
            m617placeSelfMLgxB_4(lookaheadDelegate.position, f, function1, null);
        } else {
            m617placeSelfMLgxB_4(j, f, function1, null);
        }
        onAfterPlaceAt$1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLayoutModifierNode$ui_release(LayoutModifierNode layoutModifierNode) {
        if (!layoutModifierNode.equals(this.layoutModifierNode)) {
            if ((((Modifier.Node) layoutModifierNode).node.kindSet & 512) != 0) {
                ApproachLayoutModifierNode approachLayoutModifierNode = (ApproachLayoutModifierNode) layoutModifierNode;
                ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
                if (approachMeasureScopeImpl != null) {
                    approachMeasureScopeImpl.approachNode = approachLayoutModifierNode;
                } else {
                    approachMeasureScopeImpl = new ApproachMeasureScopeImpl(this, approachLayoutModifierNode);
                }
                this.approachMeasureScope = approachMeasureScopeImpl;
            } else {
                this.approachMeasureScope = null;
            }
        }
        this.layoutModifierNode = layoutModifierNode;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public final void mo564placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer) {
        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator;
        if (this.forcePlaceWithLookaheadOffset) {
            LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
            lookaheadDelegate.getClass();
            layoutModifierNodeCoordinator = this;
            layoutModifierNodeCoordinator.m617placeSelfMLgxB_4(lookaheadDelegate.position, f, null, graphicsLayer);
        } else {
            layoutModifierNodeCoordinator = this;
            layoutModifierNodeCoordinator.m617placeSelfMLgxB_4(j, f, null, graphicsLayer);
        }
        layoutModifierNodeCoordinator.onAfterPlaceAt$1();
    }
}
