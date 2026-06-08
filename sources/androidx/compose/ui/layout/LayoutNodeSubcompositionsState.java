package androidx.compose.ui.layout;

import android.os.Handler;
import android.view.ViewGroup;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PausedCompositionImpl;
import androidx.compose.runtime.PausedCompositionState;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadPassDelegate;
import androidx.compose.ui.node.MeasurePassDelegate;
import androidx.compose.ui.node.UiApplier;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda4;
import androidx.compose.ui.platform.Wrapper_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState implements ComposeNodeLifecycleCallback {
    public String NoIntrinsicsMessage;
    public MutableVector approachComposedSlotIds;
    public ApproachMeasureScopeImpl approachMeasureScope;
    public MutableScatterMap approachPrecomposeSlotHandleMap;
    public CompositionContext compositionContext;
    public int currentApproachIndex;
    public int currentIndex;
    public MutableScatterMap nodeToNodeState;
    public MutableScatterMap precomposeMap;
    public int precomposedCount;
    public int reusableCount;
    public SubcomposeSlotReusePolicy.SlotIdsSet reusableSlotIdsSet;
    public LayoutNode root;
    public Scope scope;
    public MutableScatterMap slotIdToNode;
    public SubcomposeSlotReusePolicy slotReusePolicy;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ApproachMeasureScopeImpl implements SubcomposeMeasureScope, MeasureScope {
        public /* synthetic */ Scope $$delegate_0;
        public /* synthetic */ LayoutNodeSubcompositionsState this$0;

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.$$delegate_0.density;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.$$delegate_0.fontScale;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final LayoutDirection getLayoutDirection() {
            return this.$$delegate_0.layoutDirection;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean isLookingAhead() {
            return this.$$delegate_0.isLookingAhead();
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult layout(int i, int i2, Map map, Function1 function1, Function1 function12) {
            return this.$$delegate_0.layout(i, i2, map, function1, function12);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: roundToPx-0680j_4 */
        public final int mo52roundToPx0680j_4(float f) {
            return this.$$delegate_0.mo52roundToPx0680j_4(f);
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List subcompose(Object obj, Function2 function2) {
            Object layoutNodeSubcompositionsState$createPrecomposedSlotHandle$1;
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState.approachPrecomposeSlotHandleMap;
            MutableScatterMap mutableScatterMap2 = layoutNodeSubcompositionsState.precomposeMap;
            LayoutNode layoutNode = layoutNodeSubcompositionsState.root;
            MutableScatterMap mutableScatterMap3 = layoutNodeSubcompositionsState.slotIdToNode;
            LayoutNode layoutNode2 = (LayoutNode) mutableScatterMap3.get(obj);
            if (layoutNode2 != null && ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.indexOf(layoutNode2) < layoutNodeSubcompositionsState.currentIndex) {
                return layoutNode2.getChildMeasurables$ui_release();
            }
            MutableVector mutableVector = layoutNodeSubcompositionsState.approachComposedSlotIds;
            if (mutableVector.size < layoutNodeSubcompositionsState.currentApproachIndex) {
                InlineClassHelperKt.throwIllegalArgumentException("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
            }
            int i = mutableVector.size;
            int i2 = layoutNodeSubcompositionsState.currentApproachIndex;
            if (i == i2) {
                mutableVector.add(obj);
            } else {
                Object[] objArr = mutableVector.content;
                Object obj2 = objArr[i2];
                objArr[i2] = obj;
            }
            layoutNodeSubcompositionsState.currentApproachIndex++;
            if (mutableScatterMap2.contains(obj)) {
                LayoutNode layoutNode3 = (LayoutNode) mutableScatterMap2.get(obj);
                NodeState nodeState = layoutNode3 != null ? (NodeState) layoutNodeSubcompositionsState.nodeToNodeState.get(layoutNode3) : null;
                if (nodeState != null && nodeState.forceRecompose) {
                    layoutNodeSubcompositionsState.subcompose(layoutNode3, obj, false, function2);
                }
            } else {
                if (layoutNode.isAttached()) {
                    layoutNodeSubcompositionsState.makeSureStateIsConsistent();
                    if (!mutableScatterMap3.containsKey(obj)) {
                        mutableScatterMap.remove(obj);
                        Object objTakeNodeFromReusables = mutableScatterMap2.get(obj);
                        if (objTakeNodeFromReusables == null) {
                            objTakeNodeFromReusables = layoutNodeSubcompositionsState.takeNodeFromReusables(obj);
                            if (objTakeNodeFromReusables != null) {
                                int iIndexOf = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.indexOf(objTakeNodeFromReusables);
                                int i3 = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size;
                                layoutNode.ignoreRemeasureRequests = true;
                                layoutNode.move$ui_release(iIndexOf, i3, 1);
                                layoutNode.ignoreRemeasureRequests = false;
                                layoutNodeSubcompositionsState.precomposedCount++;
                            } else {
                                int i4 = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size;
                                LayoutNode layoutNode4 = new LayoutNode(2);
                                layoutNode.ignoreRemeasureRequests = true;
                                layoutNode.insertAt$ui_release(i4, layoutNode4);
                                layoutNode.ignoreRemeasureRequests = false;
                                layoutNodeSubcompositionsState.precomposedCount++;
                                objTakeNodeFromReusables = layoutNode4;
                            }
                            mutableScatterMap2.set(obj, objTakeNodeFromReusables);
                        }
                        layoutNodeSubcompositionsState.subcompose((LayoutNode) objTakeNodeFromReusables, obj, false, function2);
                    }
                }
                if (layoutNode.isAttached()) {
                    LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2 layoutNodeSubcompositionsState$createPrecomposedSlotHandle$2 = new LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2();
                    layoutNodeSubcompositionsState$createPrecomposedSlotHandle$2.this$0 = layoutNodeSubcompositionsState;
                    layoutNodeSubcompositionsState$createPrecomposedSlotHandle$2.$slotId = obj;
                    int[] iArr = IntSetKt.EmptyIntArray;
                    layoutNodeSubcompositionsState$createPrecomposedSlotHandle$2.hasPremeasured = new MutableIntSet();
                    VarHandle.storeStoreFence();
                    layoutNodeSubcompositionsState$createPrecomposedSlotHandle$1 = layoutNodeSubcompositionsState$createPrecomposedSlotHandle$2;
                } else {
                    layoutNodeSubcompositionsState$createPrecomposedSlotHandle$1 = new LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$1();
                }
                mutableScatterMap.set(obj, layoutNodeSubcompositionsState$createPrecomposedSlotHandle$1);
                if (layoutNode.layoutDelegate.layoutState == LayoutNode.LayoutState.LayingOut) {
                    layoutNode.requestLookaheadRelayout$ui_release(true);
                } else {
                    LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode, true, 6);
                }
            }
            LayoutNode layoutNode5 = (LayoutNode) mutableScatterMap2.get(obj);
            if (layoutNode5 == null) {
                return EmptyList.INSTANCE;
            }
            List childDelegates$ui_release = layoutNode5.layoutDelegate.measurePassDelegate.getChildDelegates$ui_release();
            MutableVector.MutableVectorList mutableVectorList = (MutableVector.MutableVectorList) childDelegates$ui_release;
            int i5 = mutableVectorList.vector.size;
            for (int i6 = 0; i6 < i5; i6++) {
                ((MeasurePassDelegate) mutableVectorList.get(i6)).layoutNodeLayoutDelegate.detachedFromParentLookaheadPass = true;
            }
            return childDelegates$ui_release;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDp-GaN1DYA */
        public final float mo53toDpGaN1DYA(long j) {
            return this.$$delegate_0.mo53toDpGaN1DYA(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public final float mo54toDpu2uoSUM(float f) {
            return this.$$delegate_0.mo54toDpu2uoSUM(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDpSize-k-rfVVM */
        public final long mo56toDpSizekrfVVM(long j) {
            return this.$$delegate_0.mo56toDpSizekrfVVM(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toPx--R2X_6o */
        public final float mo57toPxR2X_6o(long j) {
            return this.$$delegate_0.mo57toPxR2X_6o(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toPx-0680j_4 */
        public final float mo58toPx0680j_4(float f) {
            return this.$$delegate_0.getDensity() * f;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toSize-XkaWNTQ */
        public final long mo59toSizeXkaWNTQ(long j) {
            return this.$$delegate_0.mo59toSizeXkaWNTQ(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toSp-0xMU5do */
        public final long mo60toSp0xMU5do(float f) {
            return this.$$delegate_0.mo60toSp0xMU5do(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toSp-kPz2Gy4 */
        public final long mo61toSpkPz2Gy4(float f) {
            return this.$$delegate_0.mo61toSpkPz2Gy4(f);
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult layout(int i, int i2, Map map, Function1 function1) {
            return this.$$delegate_0.layout(i, i2, map, null, function1);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public final float mo55toDpu2uoSUM(int i) {
            return this.$$delegate_0.mo55toDpu2uoSUM(i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NodeState {
        public ParcelableSnapshotMutableState activeState;
        public boolean composedWithReusableContentHost;
        public CompositionImpl composition;
        public Function2 content;
        public boolean forceRecompose;
        public boolean forceReuse;
        public PausedCompositionImpl pausedComposition;
        public Object slotId;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Scope implements SubcomposeMeasureScope {
        public float density;
        public float fontScale;
        public LayoutDirection layoutDirection;
        public /* synthetic */ LayoutNodeSubcompositionsState this$0;

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.fontScale;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean isLookingAhead() {
            LayoutNode.LayoutState layoutState = this.this$0.root.layoutDelegate.layoutState;
            return layoutState == LayoutNode.LayoutState.LookaheadLayingOut || layoutState == LayoutNode.LayoutState.LookaheadMeasuring;
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult layout(int i, int i2, Map map, Function1 function1, Function1 function12) {
            if (!((i & DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) == 0 && ((-16777216) & i2) == 0)) {
                InlineClassHelperKt.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            LayoutNodeSubcompositionsState$Scope$layout$1 layoutNodeSubcompositionsState$Scope$layout$1 = new LayoutNodeSubcompositionsState$Scope$layout$1();
            layoutNodeSubcompositionsState$Scope$layout$1.$width = i;
            layoutNodeSubcompositionsState$Scope$layout$1.$height = i2;
            layoutNodeSubcompositionsState$Scope$layout$1.$alignmentLines = map;
            layoutNodeSubcompositionsState$Scope$layout$1.$rulers = function1;
            layoutNodeSubcompositionsState$Scope$layout$1.this$0 = this;
            layoutNodeSubcompositionsState$Scope$layout$1.this$1 = layoutNodeSubcompositionsState;
            layoutNodeSubcompositionsState$Scope$layout$1.$placementBlock = function12;
            VarHandle.storeStoreFence();
            return layoutNodeSubcompositionsState$Scope$layout$1;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List subcompose(Object obj, Function2 function2) {
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
            layoutNodeSubcompositionsState.makeSureStateIsConsistent();
            LayoutNode layoutNode = layoutNodeSubcompositionsState.root;
            LayoutNode.LayoutState layoutState = layoutNode.layoutDelegate.layoutState;
            LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.Measuring;
            if (layoutState != layoutState2 && layoutState != LayoutNode.LayoutState.LayingOut && layoutState != LayoutNode.LayoutState.LookaheadMeasuring && layoutState != LayoutNode.LayoutState.LookaheadLayingOut) {
                InlineClassHelperKt.throwIllegalStateException("subcompose can only be used inside the measure or layout blocks");
            }
            MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState.slotIdToNode;
            Object objTakeNodeFromReusables = mutableScatterMap.get(obj);
            if (objTakeNodeFromReusables == null) {
                objTakeNodeFromReusables = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.remove(obj);
                if (objTakeNodeFromReusables != null) {
                    if (layoutNodeSubcompositionsState.precomposedCount <= 0) {
                        InlineClassHelperKt.throwIllegalStateException("Check failed.");
                    }
                    layoutNodeSubcompositionsState.precomposedCount--;
                } else {
                    objTakeNodeFromReusables = layoutNodeSubcompositionsState.takeNodeFromReusables(obj);
                    if (objTakeNodeFromReusables == null) {
                        int i = layoutNodeSubcompositionsState.currentIndex;
                        LayoutNode layoutNode2 = new LayoutNode(2);
                        layoutNode.ignoreRemeasureRequests = true;
                        layoutNode.insertAt$ui_release(i, layoutNode2);
                        layoutNode.ignoreRemeasureRequests = false;
                        objTakeNodeFromReusables = layoutNode2;
                    }
                }
                mutableScatterMap.set(obj, objTakeNodeFromReusables);
            }
            LayoutNode layoutNode3 = (LayoutNode) objTakeNodeFromReusables;
            if (CollectionsKt.getOrNull(layoutNodeSubcompositionsState.currentIndex, layoutNode.getFoldedChildren$ui_release()) != layoutNode3) {
                int iIndexOf = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.indexOf(layoutNode3);
                if (iIndexOf < layoutNodeSubcompositionsState.currentIndex) {
                    InlineClassHelperKt.throwIllegalArgumentException("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
                }
                int i2 = layoutNodeSubcompositionsState.currentIndex;
                if (i2 != iIndexOf) {
                    layoutNode.ignoreRemeasureRequests = true;
                    layoutNode.move$ui_release(iIndexOf, i2, 1);
                    layoutNode.ignoreRemeasureRequests = false;
                }
            }
            layoutNodeSubcompositionsState.currentIndex++;
            layoutNodeSubcompositionsState.subcompose(layoutNode3, obj, false, function2);
            return (layoutState == layoutState2 || layoutState == LayoutNode.LayoutState.LayingOut) ? layoutNode3.getChildMeasurables$ui_release() : layoutNode3.getChildLookaheadMeasurables$ui_release();
        }
    }

    public static void cancelPausedPrecomposition(NodeState nodeState) {
        MutableScatterSet mutableScatterSet;
        PausedCompositionImpl pausedCompositionImpl = nodeState.pausedComposition;
        if (pausedCompositionImpl != null) {
            pausedCompositionImpl.state.set(PausedCompositionState.Cancelled);
            RememberEventDispatcher rememberEventDispatcher = pausedCompositionImpl.rememberManager;
            if (rememberEventDispatcher.rememberSet.isNotEmpty()) {
                mutableScatterSet = rememberEventDispatcher.rememberSet;
                MutableScatterSet mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
                rememberEventDispatcher.rememberSet = new MutableScatterSet();
                rememberEventDispatcher.remembering.clear();
            } else {
                mutableScatterSet = null;
            }
            rememberEventDispatcher.dispatchAbandons();
            CompositionImpl compositionImpl = pausedCompositionImpl.composition;
            compositionImpl.pendingPausedComposition = null;
            if (mutableScatterSet != null) {
                compositionImpl.rememberManager.ignoreLeavingSet = mutableScatterSet;
                compositionImpl.state = 1;
            }
            nodeState.pausedComposition = null;
            CompositionImpl compositionImpl2 = nodeState.composition;
            if (compositionImpl2 != null) {
                compositionImpl2.dispose();
            }
            nodeState.composition = null;
        }
    }

    public final void disposeOrReuseStartingFromIndex(int i) {
        boolean z;
        boolean z2 = false;
        this.reusableCount = 0;
        List foldedChildren$ui_release = this.root.getFoldedChildren$ui_release();
        MutableVector.MutableVectorList mutableVectorList = (MutableVector.MutableVectorList) foldedChildren$ui_release;
        int i2 = (mutableVectorList.vector.size - this.precomposedCount) - 1;
        if (i <= i2) {
            this.reusableSlotIdsSet.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object obj = this.nodeToNodeState.get((LayoutNode) mutableVectorList.get(i3));
                    obj.getClass();
                    this.reusableSlotIdsSet.set.add(((NodeState) obj).slotId);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.slotReusePolicy.getSlotsToRetain(this.reusableSlotIdsSet);
            Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
            z = false;
            while (i2 >= i) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((MutableVector.MutableVectorList) foldedChildren$ui_release).get(i2);
                    Object obj2 = this.nodeToNodeState.get(layoutNode);
                    obj2.getClass();
                    NodeState nodeState = (NodeState) obj2;
                    Object obj3 = nodeState.slotId;
                    if (this.reusableSlotIdsSet.set.contains(obj3)) {
                        this.reusableCount++;
                        if (((Boolean) nodeState.activeState.getValue()).booleanValue()) {
                            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
                            MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.measurePassDelegate;
                            LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
                            measurePassDelegate.measuredByParent = usageByParent;
                            LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
                            if (lookaheadPassDelegate != null) {
                                lookaheadPassDelegate.measuredByParent = usageByParent;
                            }
                            reuseComposition(nodeState, false);
                            if (nodeState.composedWithReusableContentHost) {
                                z = true;
                            }
                        }
                    } else {
                        LayoutNode layoutNode2 = this.root;
                        layoutNode2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.remove(layoutNode);
                        CompositionImpl compositionImpl = nodeState.composition;
                        if (compositionImpl != null) {
                            compositionImpl.dispose();
                        }
                        this.root.removeAt$ui_release(i2, 1);
                        layoutNode2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.remove(obj3);
                    i2--;
                } catch (Throwable th) {
                    Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        } else {
            z = false;
        }
        if (z) {
            synchronized (SnapshotKt.lock) {
                MutableScatterSet mutableScatterSet = SnapshotKt.globalSnapshot.modified;
                if (mutableScatterSet != null) {
                    if (mutableScatterSet.isNotEmpty()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
            }
        }
        makeSureStateIsConsistent();
    }

    public final void makeSureStateIsConsistent() {
        MutableScatterMap mutableScatterMap = this.precomposeMap;
        int i = ((MutableVector.MutableVectorList) this.root.getFoldedChildren$ui_release()).vector.size;
        MutableScatterMap mutableScatterMap2 = this.nodeToNodeState;
        if (mutableScatterMap2._size != i) {
            InlineClassHelperKt.throwIllegalArgumentException("Inconsistency between the count of nodes tracked by the state (" + mutableScatterMap2._size + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i - this.reusableCount) - this.precomposedCount < 0) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "Incorrect state. Total children ", ". Reusable children ");
            sbM.append(this.reusableCount);
            sbM.append(". Precomposed children ");
            sbM.append(this.precomposedCount);
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        if (mutableScatterMap._size == this.precomposedCount) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + mutableScatterMap._size);
    }

    public final void markActiveNodesAsReused(boolean z) {
        this.precomposedCount = 0;
        this.precomposeMap.clear();
        List foldedChildren$ui_release = this.root.getFoldedChildren$ui_release();
        int i = ((MutableVector.MutableVectorList) foldedChildren$ui_release).vector.size;
        if (this.reusableCount != i) {
            this.reusableCount = i;
            Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((MutableVector.MutableVectorList) foldedChildren$ui_release).get(i2);
                    NodeState nodeState = (NodeState) this.nodeToNodeState.get(layoutNode);
                    if (nodeState != null && ((Boolean) nodeState.activeState.getValue()).booleanValue()) {
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
                        MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.measurePassDelegate;
                        LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
                        measurePassDelegate.measuredByParent = usageByParent;
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate;
                        if (lookaheadPassDelegate != null) {
                            lookaheadPassDelegate.measuredByParent = usageByParent;
                        }
                        reuseComposition(nodeState, z);
                        nodeState.slotId = SubcomposeLayoutKt.ReusedSlotId;
                    }
                } catch (Throwable th) {
                    Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            this.slotIdToNode.clear();
        }
        makeSureStateIsConsistent();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onDeactivate() {
        markActiveNodesAsReused(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onRelease() {
        /*
            r17 = this;
            r0 = r17
            androidx.compose.ui.node.LayoutNode r1 = r0.root
            r2 = 1
            r1.ignoreRemeasureRequests = r2
            androidx.collection.MutableScatterMap r2 = r0.nodeToNodeState
            java.lang.Object[] r3 = r2.values
            long[] r4 = r2.metadata
            int r5 = r4.length
            int r5 = r5 + (-2)
            r6 = 0
            if (r5 < 0) goto L52
            r7 = r6
        L14:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L4d
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L2e:
            if (r12 >= r10) goto L4b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L47
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState$NodeState r13 = (androidx.compose.ui.layout.LayoutNodeSubcompositionsState.NodeState) r13
            androidx.compose.runtime.CompositionImpl r13 = r13.composition
            if (r13 == 0) goto L47
            r13.dispose()
        L47:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2e
        L4b:
            if (r10 != r11) goto L52
        L4d:
            if (r7 == r5) goto L52
            int r7 = r7 + 1
            goto L14
        L52:
            r1.removeAll$ui_release()
            r1.ignoreRemeasureRequests = r6
            r2.clear()
            androidx.collection.MutableScatterMap r1 = r0.slotIdToNode
            r1.clear()
            r0.precomposedCount = r6
            r0.reusableCount = r6
            androidx.collection.MutableScatterMap r1 = r0.precomposeMap
            r1.clear()
            r0.makeSureStateIsConsistent()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutNodeSubcompositionsState.onRelease():void");
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void onReuse() {
        markActiveNodesAsReused(false);
    }

    public final void reuseComposition(final NodeState nodeState, boolean z) {
        CompositionImpl compositionImpl;
        if (z || !nodeState.composedWithReusableContentHost) {
            nodeState.activeState = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        } else {
            nodeState.activeState.setValue(Boolean.FALSE);
        }
        if (nodeState.pausedComposition != null) {
            cancelPausedPrecomposition(nodeState);
            return;
        }
        if (z) {
            CompositionImpl compositionImpl2 = nodeState.composition;
            if (compositionImpl2 != null) {
                compositionImpl2.deactivate();
                return;
            }
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(this.root);
        if (!androidComposeView.isAttachedToWindow()) {
            androidComposeView = null;
        }
        if (androidComposeView == null) {
            if (nodeState.composedWithReusableContentHost || (compositionImpl = nodeState.composition) == null) {
                return;
            }
            compositionImpl.deactivate();
            return;
        }
        Function0 function0 = new Function0() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$deactivateOutOfFrame$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CompositionImpl compositionImpl3;
                if (!((Boolean) nodeState.activeState.getValue()).booleanValue() && (compositionImpl3 = nodeState.composition) != null) {
                    compositionImpl3.deactivate();
                }
                return Unit.INSTANCE;
            }
        };
        Handler handler = androidComposeView.getHandler();
        if (handler == null) {
            throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
        }
        AndroidComposeView$$ExternalSyntheticLambda4 androidComposeView$$ExternalSyntheticLambda4 = new AndroidComposeView$$ExternalSyntheticLambda4(0);
        androidComposeView$$ExternalSyntheticLambda4.f$0 = function0;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(androidComposeView$$ExternalSyntheticLambda4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void subcompose(LayoutNode layoutNode, Object obj, boolean z, Function2 function2) {
        boolean z2;
        CompositionImpl compositionImpl;
        CompositionImpl compositionImpl2;
        MutableScatterMap mutableScatterMap = this.nodeToNodeState;
        Object obj2 = mutableScatterMap.get(layoutNode);
        Object obj3 = obj2;
        if (obj2 == null) {
            ComposableLambda composableLambda = ComposableSingletons$SubcomposeLayoutKt.lambda$641200809;
            NodeState nodeState = new NodeState();
            nodeState.slotId = obj;
            nodeState.content = composableLambda;
            nodeState.composition = null;
            nodeState.activeState = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
            mutableScatterMap.set(layoutNode, nodeState);
            obj3 = nodeState;
        }
        final NodeState nodeState2 = (NodeState) obj3;
        boolean z3 = nodeState2.content != function2;
        if (nodeState2.pausedComposition != null) {
            if (z3) {
                cancelPausedPrecomposition(nodeState2);
            } else {
                if (z) {
                    return;
                }
                PausedCompositionImpl pausedCompositionImpl = nodeState2.pausedComposition;
                if (pausedCompositionImpl != null) {
                    Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
                    Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
                    try {
                        LayoutNode layoutNode2 = this.root;
                        layoutNode2.ignoreRemeasureRequests = true;
                        while (!pausedCompositionImpl.isComplete()) {
                            pausedCompositionImpl.resume(new LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0());
                        }
                        pausedCompositionImpl.apply();
                        nodeState2.pausedComposition = null;
                        layoutNode2.ignoreRemeasureRequests = false;
                        Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    } finally {
                    }
                }
            }
        }
        CompositionImpl compositionImpl3 = nodeState2.composition;
        if (compositionImpl3 != null) {
            synchronized (compositionImpl3.lock) {
                z2 = compositionImpl3.invalidations._size > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || nodeState2.forceRecompose) {
            nodeState2.content = function2;
            if (nodeState2.pausedComposition != null) {
                InlineClassHelperKt.throwIllegalArgumentException("new subcompose call while paused composition is still active");
            }
            Snapshot currentThreadSnapshot2 = Snapshot.Companion.getCurrentThreadSnapshot();
            Function1 readObserver2 = currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null;
            Snapshot snapshotMakeCurrentNonObservable2 = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot2);
            try {
                LayoutNode layoutNode3 = this.root;
                layoutNode3.ignoreRemeasureRequests = true;
                CompositionImpl compositionImpl4 = nodeState2.composition;
                CompositionContext compositionContext = this.compositionContext;
                if (compositionContext == null) {
                    InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("parent composition reference not set");
                    throw new KotlinNothingValueException();
                }
                if (compositionImpl4 == null || compositionImpl4.isDisposed()) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = Wrapper_androidKt.DefaultLayoutParams;
                        compositionImpl = new CompositionImpl(compositionContext, new UiApplier(layoutNode));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = Wrapper_androidKt.DefaultLayoutParams;
                        compositionImpl = new CompositionImpl(compositionContext, new UiApplier(layoutNode));
                    }
                    compositionImpl2 = compositionImpl;
                } else {
                    compositionImpl2 = compositionImpl4;
                }
                nodeState2.composition = compositionImpl2;
                final Function2 function2ComposableLambdaInstance = nodeState2.content;
                AndroidComposeView androidComposeView = (AndroidComposeView) LayoutNodeKt.requireOwner(this.root);
                if ((androidComposeView.isAttachedToWindow() ? androidComposeView : null) != null) {
                    nodeState2.composedWithReusableContentHost = false;
                } else {
                    nodeState2.composedWithReusableContentHost = true;
                    function2ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1524156494, true, new Function2() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$4$1$composable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            Composer composer = (Composer) obj4;
                            int iIntValue = ((Number) obj5).intValue();
                            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart("androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:683)");
                                }
                                Boolean bool = (Boolean) nodeState2.activeState.getValue();
                                boolean zBooleanValue = bool.booleanValue();
                                Function2 function22 = function2ComposableLambdaInstance;
                                composer.startReusableGroup(bool);
                                boolean zChanged = composer.changed(zBooleanValue);
                                if (zBooleanValue) {
                                    function22.invoke(composer, 0);
                                } else {
                                    composer.deactivateToEndGroup(zChanged);
                                }
                                composer.endReusableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            } else {
                                composer.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                Function2 function22 = function2ComposableLambdaInstance;
                if (z) {
                    if (nodeState2.forceReuse) {
                        compositionImpl2.checkState();
                        if (compositionImpl2.pendingPausedComposition != null) {
                            PreconditionsKt.throwIllegalStateException("A pausable composition is in progress");
                        }
                        PausedCompositionImpl pausedCompositionImpl2 = new PausedCompositionImpl(compositionImpl2, compositionImpl2.parent, compositionImpl2.composer, compositionImpl2.abandonSet, function22, true, compositionImpl2.applier, compositionImpl2.lock);
                        compositionImpl2.pendingPausedComposition = pausedCompositionImpl2;
                        nodeState2.pausedComposition = pausedCompositionImpl2;
                    } else {
                        compositionImpl2.checkState();
                        PausedCompositionImpl pausedCompositionImpl3 = new PausedCompositionImpl(compositionImpl2, compositionImpl2.parent, compositionImpl2.composer, compositionImpl2.abandonSet, function22, false, compositionImpl2.applier, compositionImpl2.lock);
                        compositionImpl2.pendingPausedComposition = pausedCompositionImpl3;
                        nodeState2.pausedComposition = pausedCompositionImpl3;
                    }
                } else if (nodeState2.forceReuse) {
                    compositionImpl2.checkState();
                    ComposerImpl composerImpl = compositionImpl2.composer;
                    composerImpl.reusingGroup = 100;
                    composerImpl.reusing = true;
                    compositionImpl2.parent.composeInitial$runtime(compositionImpl2, function22);
                    composerImpl.endReuseFromRoot();
                } else {
                    compositionImpl2.setContent(function22);
                }
                nodeState2.forceReuse = false;
                layoutNode3.ignoreRemeasureRequests = false;
                Snapshot.Companion.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                nodeState2.forceRecompose = false;
            } finally {
            }
        }
    }

    public final LayoutNode takeNodeFromReusables(Object obj) {
        int i;
        LayoutNode layoutNode = this.root;
        MutableScatterMap mutableScatterMap = this.nodeToNodeState;
        if (this.reusableCount == 0) {
            return null;
        }
        MutableVector.MutableVectorList mutableVectorList = (MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release();
        int i2 = mutableVectorList.vector.size - this.precomposedCount;
        int i3 = i2 - this.reusableCount;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object obj2 = mutableScatterMap.get((LayoutNode) mutableVectorList.get(i5));
            obj2.getClass();
            if (Intrinsics.areEqual(((NodeState) obj2).slotId, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (i4 >= i3) {
                Object obj3 = mutableScatterMap.get((LayoutNode) mutableVectorList.get(i4));
                obj3.getClass();
                NodeState nodeState = (NodeState) obj3;
                Object obj4 = nodeState.slotId;
                if (obj4 == SubcomposeLayoutKt.ReusedSlotId || this.slotReusePolicy.areCompatible(obj, obj4)) {
                    nodeState.slotId = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
            i5 = i4;
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            layoutNode.ignoreRemeasureRequests = true;
            layoutNode.move$ui_release(i5, i3, 1);
            layoutNode.ignoreRemeasureRequests = false;
        }
        this.reusableCount--;
        LayoutNode layoutNode2 = (LayoutNode) mutableVectorList.get(i3);
        Object obj5 = mutableScatterMap.get(layoutNode2);
        obj5.getClass();
        NodeState nodeState2 = (NodeState) obj5;
        nodeState2.activeState = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
        nodeState2.forceReuse = true;
        nodeState2.forceRecompose = true;
        return layoutNode2;
    }
}
