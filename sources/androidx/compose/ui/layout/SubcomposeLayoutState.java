package androidx.compose.ui.layout;

import androidx.collection.MutableOrderedScatterSet;
import androidx.collection.MutableScatterMap;
import androidx.collection.OrderedScatterSetKt;
import androidx.collection.ScatterMapKt;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SubcomposeLayoutState {
    public LayoutNodeSubcompositionsState _state;
    public final SubcomposeSlotReusePolicy slotReusePolicy;
    public final Function2 setRoot = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            LayoutNode layoutNode = (LayoutNode) obj;
            SubcomposeLayoutState subcomposeLayoutState = this.this$0;
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
            if (layoutNodeSubcompositionsState == null) {
                SubcomposeSlotReusePolicy subcomposeSlotReusePolicy = subcomposeLayoutState.slotReusePolicy;
                layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState();
                layoutNodeSubcompositionsState.root = layoutNode;
                layoutNodeSubcompositionsState.slotReusePolicy = subcomposeSlotReusePolicy;
                long[] jArr = ScatterMapKt.EmptyGroup;
                layoutNodeSubcompositionsState.nodeToNodeState = new MutableScatterMap();
                layoutNodeSubcompositionsState.slotIdToNode = new MutableScatterMap();
                LayoutNodeSubcompositionsState.Scope scope = new LayoutNodeSubcompositionsState.Scope();
                scope.this$0 = layoutNodeSubcompositionsState;
                scope.layoutDirection = LayoutDirection.Rtl;
                VarHandle.storeStoreFence();
                layoutNodeSubcompositionsState.scope = scope;
                LayoutNodeSubcompositionsState.ApproachMeasureScopeImpl approachMeasureScopeImpl = new LayoutNodeSubcompositionsState.ApproachMeasureScopeImpl();
                approachMeasureScopeImpl.this$0 = layoutNodeSubcompositionsState;
                approachMeasureScopeImpl.$$delegate_0 = scope;
                VarHandle.storeStoreFence();
                layoutNodeSubcompositionsState.approachMeasureScope = approachMeasureScopeImpl;
                layoutNodeSubcompositionsState.precomposeMap = new MutableScatterMap();
                int i = OrderedScatterSetKt.$r8$clinit;
                MutableOrderedScatterSet mutableOrderedScatterSet = new MutableOrderedScatterSet(6);
                SubcomposeSlotReusePolicy.SlotIdsSet slotIdsSet = new SubcomposeSlotReusePolicy.SlotIdsSet();
                slotIdsSet.set = mutableOrderedScatterSet;
                VarHandle.storeStoreFence();
                layoutNodeSubcompositionsState.reusableSlotIdsSet = slotIdsSet;
                layoutNodeSubcompositionsState.approachPrecomposeSlotHandleMap = new MutableScatterMap();
                layoutNodeSubcompositionsState.approachComposedSlotIds = new MutableVector(0, new Object[16]);
                layoutNodeSubcompositionsState.NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
                VarHandle.storeStoreFence();
                layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
            }
            subcomposeLayoutState._state = layoutNodeSubcompositionsState;
            this.this$0.getState().makeSureStateIsConsistent();
            LayoutNodeSubcompositionsState state = this.this$0.getState();
            SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = this.this$0.slotReusePolicy;
            if (state.slotReusePolicy != subcomposeSlotReusePolicy2) {
                state.slotReusePolicy = subcomposeSlotReusePolicy2;
                state.markActiveNodesAsReused(false);
                LayoutNode.requestRemeasure$ui_release$default(state.root, false, 7);
            }
            return Unit.INSTANCE;
        }
    };
    public final Function2 setCompositionContext = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            this.this$0.getState().compositionContext = (CompositionContext) obj2;
            return Unit.INSTANCE;
        }
    };
    public final Function2 setMeasurePolicy = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            final Function2 function2 = (Function2) obj2;
            final LayoutNodeSubcompositionsState state = this.this$0.getState();
            ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(state.NoIntrinsicsMessage) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: measure-3p2s80s */
                public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
                    LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = state;
                    LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState.scope;
                    scope.layoutDirection = measureScope.getLayoutDirection();
                    scope.density = measureScope.getDensity();
                    scope.fontScale = measureScope.getFontScale();
                    boolean zIsLookingAhead = measureScope.isLookingAhead();
                    Function2 function22 = function2;
                    int i = 0;
                    if (zIsLookingAhead || layoutNodeSubcompositionsState.root.lookaheadRoot == null) {
                        layoutNodeSubcompositionsState.currentIndex = 0;
                        MeasureResult measureResult = (MeasureResult) function22.invoke(scope, Constraints.m717boximpl(j));
                        int i2 = layoutNodeSubcompositionsState.currentIndex;
                        LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1 layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1 = new LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1(1);
                        layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.this$0 = layoutNodeSubcompositionsState;
                        layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.$indexAfterMeasure$inlined = i2;
                        layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.$result$inlined = measureResult;
                        layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.$$delegate_0 = measureResult;
                        VarHandle.storeStoreFence();
                        return layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1;
                    }
                    layoutNodeSubcompositionsState.currentApproachIndex = 0;
                    MeasureResult measureResult2 = (MeasureResult) function22.invoke(layoutNodeSubcompositionsState.approachMeasureScope, Constraints.m717boximpl(j));
                    int i3 = layoutNodeSubcompositionsState.currentApproachIndex;
                    LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1 layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$12 = new LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1(i);
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$12.this$0 = layoutNodeSubcompositionsState;
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$12.$indexAfterMeasure$inlined = i3;
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$12.$result$inlined = measureResult2;
                    layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$12.$$delegate_0 = measureResult2;
                    VarHandle.storeStoreFence();
                    return layoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$12;
                }
            });
            return Unit.INSTANCE;
        }
    };

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PausedPrecomposition {
        PrecomposedSlotHandle apply();

        void cancel();

        boolean isComplete();
    }

    public SubcomposeLayoutState(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.slotReusePolicy = subcomposeSlotReusePolicy;
    }

    public final LayoutNodeSubcompositionsState getState() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this._state;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface PrecomposedSlotHandle {
        void dispose();

        default int getPlaceablesCount() {
            return 0;
        }

        /* JADX INFO: renamed from: getSize-YEO4UFw */
        default long mo561getSizeYEO4UFw(int i) {
            return 0L;
        }

        default void traverseDescendants(PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0) {
        }

        /* JADX INFO: renamed from: premeasure-0kLqBqw */
        default void mo562premeasure0kLqBqw(int i, long j) {
        }
    }
}
