package androidx.compose.runtime;

import android.os.Trace;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.MutableSetWrapper;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.FixupList;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import androidx.compose.runtime.tooling.ComposeStackTraceKt;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import androidx.compose.runtime.tooling.CompositionErrorContextKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.runtime.tooling.ReaderTraceBuilder;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl implements Composer {
    public CompositionDataImpl _compositionData;
    public MutableSetWrapper abandonSet;
    public AbstractApplier applier;
    public CoroutineContext applyCoroutineContext;
    public ComposerChangeListWriter changeListWriter;
    public ChangeList changes;
    public int childrenComposing;
    public long compositeKeyHashCode;
    public CompositionImpl composition;
    public int compositionToken;
    public ChangeList deferredChanges;
    public ComposerImpl$derivedStateObserver$1 derivedStateObserver;
    public IntStack entersStack;
    public CompositionErrorContextImpl errorContext;
    public boolean forceRecomposeScopes;
    public int groupNodeCount;
    public Anchor insertAnchor;
    public FixupList insertFixups;
    public SlotTable insertTable;
    public boolean inserting;
    public ArrayList invalidateStack;
    public List invalidations;
    public boolean isComposing;
    public ChangeList lateChanges;
    public int[] nodeCountOverrides;
    public MutableIntIntMap nodeCountVirtualOverrides;
    public boolean nodeExpected;
    public int nodeIndex;
    public CompositionObserverHolder observerHolder;
    public CompositionContext parentContext;
    public IntStack parentStateStack;
    public Pending pending;
    public ArrayList pendingStack;
    public PersistentCompositionLocalHashMap providerCache;
    public MutableIntObjectMap providerUpdates;
    public boolean providersInvalid;
    public IntStack providersInvalidStack;
    public int rGroupIndex;
    public SlotReader reader;
    public boolean reusing;
    public int reusingGroup;
    public PersistentCompositionLocalHashMap rootProvider;
    public LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 shouldPauseCallback;
    public SlotTable slotTable;
    public boolean sourceMarkersEnabled;
    public SlotWriter writer;
    public boolean writerHasAProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CompositionContextImpl extends CompositionContext {
        public boolean collectingParameterInformation;
        public boolean collectingSourceInformation;
        public Set composers;
        public long compositeKeyHashCode;
        public ParcelableSnapshotMutableState compositionLocalScope$delegate;
        public Set inspectionTables;
        public CompositionObserverHolder observerHolder;
        public /* synthetic */ ComposerImpl this$0;

        @Override // androidx.compose.runtime.CompositionContext
        public final void composeInitial$runtime(CompositionImpl compositionImpl, Function2 function2) {
            this.this$0.parentContext.composeInitial$runtime(compositionImpl, function2);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MutableScatterSet composeInitialPaused$runtime(CompositionImpl compositionImpl, LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, Function2 function2) {
            return this.this$0.parentContext.composeInitialPaused$runtime(compositionImpl, layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, function2);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void deletedMovableContent$runtime(MovableContentStateReference movableContentStateReference) {
            this.this$0.parentContext.deletedMovableContent$runtime(movableContentStateReference);
        }

        public final void dispose() {
            if (this.composers.isEmpty()) {
                return;
            }
            Set set = this.inspectionTables;
            if (set != null) {
                for (ComposerImpl composerImpl : this.composers) {
                    Iterator it = ((HashSet) set).iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(composerImpl.slotTable);
                    }
                }
            }
            this.composers.clear();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void doneComposing$runtime() {
            ComposerImpl composerImpl = this.this$0;
            composerImpl.childrenComposing--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingCallByInformation$runtime() {
            return this.this$0.parentContext.getCollectingCallByInformation$runtime();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingParameterInformation$runtime() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingSourceInformation$runtime() {
            return this.collectingSourceInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final long getCompositeKeyHashCode$runtime() {
            return this.compositeKeyHashCode;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final Composition getComposition$runtime() {
            return this.this$0.composition;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final PersistentCompositionLocalHashMap getCompositionLocalScope$runtime() {
            return (PersistentCompositionLocalHashMap) this.compositionLocalScope$delegate.getValue();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final CoroutineContext getEffectCoroutineContext() {
            return this.this$0.parentContext.getEffectCoroutineContext();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void insertMovableContent$runtime(MovableContentStateReference movableContentStateReference) {
            this.this$0.parentContext.insertMovableContent$runtime(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void invalidate$runtime(CompositionImpl compositionImpl) {
            ComposerImpl composerImpl = this.this$0;
            CompositionContext compositionContext = composerImpl.parentContext;
            compositionContext.invalidate$runtime(composerImpl.composition);
            compositionContext.invalidate$runtime(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void movableContentStateReleased$runtime(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState, Applier applier) {
            this.this$0.parentContext.movableContentStateReleased$runtime(movableContentStateReference, movableContentState, applier);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MovableContentState movableContentStateResolve$runtime(MovableContentStateReference movableContentStateReference) {
            return this.this$0.parentContext.movableContentStateResolve$runtime(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MutableScatterSet recomposePaused$runtime(CompositionImpl compositionImpl, LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, MutableScatterSet mutableScatterSet) {
            return this.this$0.parentContext.recomposePaused$runtime(compositionImpl, layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, mutableScatterSet);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void recordInspectionTable$runtime(Set set) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void registerComposer$runtime(ComposerImpl composerImpl) {
            this.composers.add(composerImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void reportPausedScope$runtime(RecomposeScopeImpl recomposeScopeImpl) {
            this.this$0.parentContext.reportPausedScope$runtime(recomposeScopeImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void reportRemovedComposition$runtime(CompositionImpl compositionImpl) {
            this.this$0.parentContext.reportRemovedComposition$runtime(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void startComposing$runtime() {
            this.this$0.childrenComposing++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposer$runtime(Composer composer) {
            Set set = this.inspectionTables;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(((ComposerImpl) composer).slotTable);
                }
            }
            TypeIntrinsics.asMutableCollection(this.composers).remove(composer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposition$runtime(CompositionImpl compositionImpl) {
            this.this$0.parentContext.unregisterComposition$runtime(compositionImpl);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.ComposerImpl$invokeMovableContentLambda$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ MovableContent $content;
        public /* synthetic */ Object $parameter;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3485)");
                }
                this.$content.content.invoke(this.$parameter, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.runtime.MovableContentStateReference reportFreeMovableContent$movableContentReferenceFor(androidx.compose.runtime.ComposerImpl r13, int r14) {
        /*
            androidx.compose.runtime.SlotReader r0 = r13.reader
            int r0 = r0.groupKey(r14)
            androidx.compose.runtime.SlotReader r1 = r13.reader
            int[] r2 = r1.groups
            java.lang.Object r1 = r1.objectKey(r14, r2)
            r2 = 126665345(0x78cc281, float:2.1179178E-34)
            r3 = 0
            if (r0 != r2) goto L92
            boolean r0 = r1 instanceof androidx.compose.runtime.MovableContent
            if (r0 == 0) goto L92
            androidx.compose.runtime.SlotReader r0 = r13.reader
            boolean r0 = r0.containsMark(r14)
            if (r0 == 0) goto L30
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            reportFreeMovableContent$movableContentReferenceFor$traverseGroups(r13, r0, r14)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L30
            r12 = r0
            goto L31
        L30:
            r12 = r3
        L31:
            androidx.compose.runtime.SlotReader r0 = r13.reader
            int[] r1 = r0.groups
            java.lang.Object r0 = r0.objectKey(r14, r1)
            r5 = r0
            androidx.compose.runtime.MovableContent r5 = (androidx.compose.runtime.MovableContent) r5
            androidx.compose.runtime.SlotReader r0 = r13.reader
            r1 = 0
            java.lang.Object r6 = r0.groupGet(r14, r1)
            androidx.compose.runtime.SlotReader r0 = r13.reader
            androidx.compose.runtime.Anchor r9 = r0.anchor(r14)
            androidx.compose.runtime.SlotReader r0 = r13.reader
            int[] r0 = r0.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r14, r0)
            int r0 = r0 + r14
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List r1 = r13.invalidations
            int r2 = androidx.compose.runtime.ComposerKt.findLocation(r14, r1)
            if (r2 >= 0) goto L62
            int r2 = r2 + 1
            int r2 = -r2
        L62:
            r3 = r1
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            if (r2 >= r4) goto L84
            java.lang.Object r3 = r3.get(r2)
            androidx.compose.runtime.Invalidation r3 = (androidx.compose.runtime.Invalidation) r3
            int r4 = r3.location
            if (r4 >= r0) goto L84
            androidx.compose.runtime.RecomposeScopeImpl r4 = r3.scope
            java.lang.Object r3 = r3.instances
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r4, r3)
            r10.add(r7)
            int r2 = r2 + 1
            goto L62
        L84:
            androidx.compose.runtime.MovableContentStateReference r4 = new androidx.compose.runtime.MovableContentStateReference
            androidx.compose.runtime.CompositionImpl r7 = r13.composition
            androidx.compose.runtime.SlotTable r8 = r13.slotTable
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r11 = r13.currentCompositionLocalScope(r14)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        L92:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.reportFreeMovableContent$movableContentReferenceFor(androidx.compose.runtime.ComposerImpl, int):androidx.compose.runtime.MovableContentStateReference");
    }

    public static final void reportFreeMovableContent$movableContentReferenceFor$traverseGroups(ComposerImpl composerImpl, List list, int i) {
        int iAccess$groupSize = SlotTableKt.access$groupSize(i, composerImpl.reader.groups) + i;
        int iAccess$groupSize2 = i + 1;
        while (iAccess$groupSize2 < iAccess$groupSize) {
            if (composerImpl.reader.hasMark(iAccess$groupSize2)) {
                MovableContentStateReference movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor = reportFreeMovableContent$movableContentReferenceFor(composerImpl, iAccess$groupSize2);
                if (movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor != null) {
                    list.add(movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor);
                }
            } else if (composerImpl.reader.containsMark(iAccess$groupSize2)) {
                reportFreeMovableContent$movableContentReferenceFor$traverseGroups(composerImpl, list, iAccess$groupSize2);
            }
            iAccess$groupSize2 += SlotTableKt.access$groupSize(iAccess$groupSize2, composerImpl.reader.groups);
        }
    }

    public static final int reportFreeMovableContent$reportGroup(ComposerImpl composerImpl, int i, int i2, boolean z, int i3) {
        SlotReader slotReader = composerImpl.reader;
        CompositionContext compositionContext = composerImpl.parentContext;
        ComposerChangeListWriter composerChangeListWriter = composerImpl.changeListWriter;
        boolean zHasMark = slotReader.hasMark(i2);
        int[] iArr = slotReader.groups;
        if (zHasMark) {
            int iGroupKey = slotReader.groupKey(i2);
            Object objObjectKey = slotReader.objectKey(i2, iArr);
            if (iGroupKey == 126665345 && (objObjectKey instanceof MovableContent)) {
                MovableContentStateReference movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor = reportFreeMovableContent$movableContentReferenceFor(composerImpl, i2);
                if (movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor != null) {
                    compositionContext.deletedMovableContent$runtime(movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor);
                    composerChangeListWriter.recordSlotEditing();
                    CompositionImpl compositionImpl = composerImpl.composition;
                    CompositionContext compositionContext2 = composerImpl.parentContext;
                    Operations operations = composerChangeListWriter.changeList.operations;
                    operations.pushOp(Operation.ReleaseMovableGroupAtCurrent.INSTANCE);
                    Operations.WriteScope.m331setObjectst7hvbck(operations, compositionImpl, compositionContext2, movableContentStateReferenceReportFreeMovableContent$movableContentReferenceFor);
                }
                if (!z || i2 == i) {
                    return slotReader.nodeCount(i2);
                }
                composerChangeListWriter.realizeNodeMovementOperations();
                composerChangeListWriter.pushPendingUpsAndDowns();
                ComposerImpl composerImpl2 = composerChangeListWriter.composer;
                int iNodeCount = composerImpl2.reader.isNode(i2) ? 1 : composerImpl2.reader.nodeCount(i2);
                if (iNodeCount > 0) {
                    composerChangeListWriter.removeNode(i3, iNodeCount);
                }
                return 0;
            }
            if (iGroupKey == 206 && Intrinsics.areEqual(objObjectKey, ComposerKt.reference)) {
                Object objGroupGet = slotReader.groupGet(i2, 0);
                CompositionContextHolder compositionContextHolder = objGroupGet instanceof CompositionContextHolder ? (CompositionContextHolder) objGroupGet : null;
                if (compositionContextHolder != null) {
                    for (ComposerImpl composerImpl3 : compositionContextHolder.ref.composers) {
                        SlotTable slotTable = composerImpl3.slotTable;
                        if (slotTable.groupsSize > 0 && (slotTable.groups[1] & 67108864) != 0) {
                            CompositionImpl compositionImpl2 = composerImpl3.composition;
                            synchronized (compositionImpl2.lock) {
                                compositionImpl2.drainPendingModificationsOutOfBandLocked();
                                MutableScatterMap mutableScatterMap = compositionImpl2.invalidations;
                                compositionImpl2.invalidations = ScopeMap.m337constructorimpl$default();
                                try {
                                    compositionImpl2.composer.m323updateComposerInvalidationsRY85e9Y(mutableScatterMap);
                                } finally {
                                }
                            }
                            ChangeList changeList = new ChangeList();
                            composerImpl3.deferredChanges = changeList;
                            SlotReader slotReaderOpenReader = composerImpl3.slotTable.openReader();
                            try {
                                composerImpl3.reader = slotReaderOpenReader;
                                ComposerChangeListWriter composerChangeListWriter2 = composerImpl3.changeListWriter;
                                ChangeList changeList2 = composerChangeListWriter2.changeList;
                                try {
                                    composerChangeListWriter2.changeList = changeList;
                                    composerImpl3.reportFreeMovableContent(0);
                                    ComposerChangeListWriter composerChangeListWriter3 = composerImpl3.changeListWriter;
                                    composerChangeListWriter3.pushPendingUpsAndDowns();
                                    if (composerChangeListWriter3.startedGroup) {
                                        composerChangeListWriter3.changeList.operations.pushOp(Operation.SkipToEndOfCurrentGroup.INSTANCE);
                                        if (composerChangeListWriter3.startedGroup) {
                                            composerChangeListWriter3.realizeOperationLocation(false);
                                            composerChangeListWriter3.realizeOperationLocation(false);
                                            composerChangeListWriter3.changeList.operations.pushOp(Operation.EndCurrentGroup.INSTANCE);
                                            composerChangeListWriter3.startedGroup = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                slotReaderOpenReader.close();
                            }
                        }
                        compositionContext.reportRemovedComposition$runtime(composerImpl3.composition);
                    }
                }
                return slotReader.nodeCount(i2);
            }
            if (!slotReader.isNode(i2)) {
                return slotReader.nodeCount(i2);
            }
        } else if (slotReader.containsMark(i2)) {
            int iAccess$groupSize = SlotTableKt.access$groupSize(i2, iArr) + i2;
            int iReportFreeMovableContent$reportGroup = 0;
            for (int i4 = i2 + 1; i4 < iAccess$groupSize; i4 += iArr[(i4 * 5) + 3]) {
                boolean zIsNode = slotReader.isNode(i4);
                if (zIsNode) {
                    composerChangeListWriter.realizeNodeMovementOperations();
                    Object objNode = slotReader.node(i4);
                    composerChangeListWriter.realizeNodeMovementOperations();
                    composerChangeListWriter.pendingDownNodes.add(objNode);
                }
                iReportFreeMovableContent$reportGroup += reportFreeMovableContent$reportGroup(composerImpl, i, i4, zIsNode || z, zIsNode ? 0 : i3 + iReportFreeMovableContent$reportGroup);
                if (zIsNode) {
                    composerChangeListWriter.realizeNodeMovementOperations();
                    composerChangeListWriter.moveUp();
                }
            }
            if (!slotReader.isNode(i2)) {
                return iReportFreeMovableContent$reportGroup;
            }
        } else if (!slotReader.isNode(i2)) {
            return slotReader.nodeCount(i2);
        }
        return 1;
    }

    public final void abortRoot() {
        cleanUpCompose();
        this.pendingStack.clear();
        this.parentStateStack.tos = 0;
        this.entersStack.tos = 0;
        this.providersInvalidStack.tos = 0;
        this.providerUpdates = null;
        FixupList fixupList = this.insertFixups;
        fixupList.pendingOperations.clear();
        fixupList.operations.clear();
        this.compositeKeyHashCode = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.reusingGroup = -1;
        SlotReader slotReader = this.reader;
        if (!slotReader.closed) {
            slotReader.close();
        }
        if (this.writer.closed) {
            return;
        }
        forceFreshInsertTable();
    }

    @Override // androidx.compose.runtime.Composer
    public final void apply(Object obj, Function2 function2) {
        if (this.inserting) {
            Operations operations = this.insertFixups.operations;
            operations.pushOp(Operation.UpdateNode.INSTANCE);
            Operations.WriteScope.m329setObjectDKhxnng(operations, 0, obj);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
            Operations.WriteScope.m329setObjectDKhxnng(operations, 1, function2);
            return;
        }
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.pushPendingUpsAndDowns();
        Operations operations2 = composerChangeListWriter.changeList.operations;
        operations2.pushOp(Operation.UpdateNode.INSTANCE);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        Operations.WriteScope.m330setObjects4uCC6AY(operations2, 0, obj, 1, function2);
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionContextImpl buildContext() {
        startGroup(206, ComposerKt.reference);
        if (this.inserting) {
            SlotWriter.markGroup$default(this.writer);
        }
        Object objNextSlot = nextSlot();
        CompositionContextHolder compositionContextHolder = objNextSlot instanceof CompositionContextHolder ? (CompositionContextHolder) objNextSlot : null;
        if (compositionContextHolder == null) {
            long j = this.compositeKeyHashCode;
            boolean z = this.forceRecomposeScopes;
            boolean z2 = this.sourceMarkersEnabled;
            CompositionObserverHolder compositionObserverHolder = this.composition.observerHolder;
            CompositionContextImpl compositionContextImpl = new CompositionContextImpl();
            compositionContextImpl.this$0 = this;
            compositionContextImpl.compositeKeyHashCode = j;
            compositionContextImpl.collectingParameterInformation = z;
            compositionContextImpl.collectingSourceInformation = z2;
            compositionContextImpl.observerHolder = compositionObserverHolder;
            compositionContextImpl.composers = new LinkedHashSet();
            compositionContextImpl.compositionLocalScope$delegate = new ParcelableSnapshotMutableState(PersistentCompositionLocalHashMap.Empty, ReferentialEqualityPolicy.INSTANCE);
            VarHandle.storeStoreFence();
            compositionContextHolder = new CompositionContextHolder();
            compositionContextHolder.ref = compositionContextImpl;
            VarHandle.storeStoreFence();
            updateValue(compositionContextHolder);
        }
        CompositionContextImpl compositionContextImpl2 = compositionContextHolder.ref;
        compositionContextImpl2.compositionLocalScope$delegate.setValue(currentCompositionLocalScope());
        end(false);
        return compositionContextImpl2;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(Object obj) {
        if (Intrinsics.areEqual(nextSlot(), obj)) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changedInstance(Object obj) {
        if (nextSlot() == obj) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final void cleanUpCompose() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compositeKeyHashCode = 0L;
        this.nodeExpected = false;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.startedGroup = false;
        composerChangeListWriter.startedGroups.tos = 0;
        composerChangeListWriter.writersReaderDelta = 0;
        this.invalidateStack.clear();
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void collectParameterInformation() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.collectSourceInformation();
        this.insertTable.collectSourceInformation();
        SlotWriter slotWriter = this.writer;
        SlotTable slotTable = slotWriter.table;
        slotWriter.sourceInformationMap = slotTable.sourceInformationMap;
        slotWriter.calledByMap = slotTable.calledByMap;
    }

    @Override // androidx.compose.runtime.Composer
    public final Object consume(CompositionLocal compositionLocal) {
        return CompositionLocalMapKt.read(currentCompositionLocalScope(), compositionLocal);
    }

    @Override // androidx.compose.runtime.Composer
    public final void createNode(Function0 function0) {
        if (!this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
        if (!this.inserting) {
            ComposerKt.composeImmediateRuntimeError("createNode() can only be called when inserting");
        }
        IntStack intStack = this.parentStateStack;
        int i = intStack.slots[intStack.tos - 1];
        SlotWriter slotWriter = this.writer;
        Anchor anchor = slotWriter.anchor(slotWriter.parent);
        this.groupNodeCount++;
        FixupList fixupList = this.insertFixups;
        Operations operations = fixupList.operations;
        operations.pushOp(Operation.UpdateValue.INSTANCE$1);
        Operations.WriteScope.m329setObjectDKhxnng(operations, 0, function0);
        operations.intArgs[operations.intArgsSize - operations.opCodes[operations.opCodesSize - 1].ints] = i;
        Operations.WriteScope.m329setObjectDKhxnng(operations, 1, anchor);
        Operations operations2 = fixupList.pendingOperations;
        operations2.pushOp(Operation.UpdateValue.INSTANCE$2);
        operations2.intArgs[operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints] = i;
        Operations.WriteScope.m329setObjectDKhxnng(operations2, 0, anchor);
    }

    public final PersistentCompositionLocalHashMap currentCompositionLocalScope(int i) {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap;
        if (this.inserting && this.writerHasAProvider) {
            int iParent = this.writer.parent;
            while (iParent > 0) {
                SlotWriter slotWriter = this.writer;
                if (slotWriter.groups[slotWriter.groupIndexToAddress(iParent) * 5] == 202 && Intrinsics.areEqual(this.writer.groupObjectKey(iParent), ComposerKt.compositionLocalMap)) {
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMap2 = (PersistentCompositionLocalHashMap) this.writer.groupAux(iParent);
                    this.providerCache = persistentCompositionLocalHashMap2;
                    return persistentCompositionLocalHashMap2;
                }
                SlotWriter slotWriter2 = this.writer;
                iParent = slotWriter2.parent(iParent, slotWriter2.groups);
            }
        }
        if (this.reader.groupsSize > 0) {
            while (i > 0) {
                if (this.reader.groupKey(i) == 202) {
                    SlotReader slotReader = this.reader;
                    if (Intrinsics.areEqual(slotReader.objectKey(i, slotReader.groups), ComposerKt.compositionLocalMap)) {
                        MutableIntObjectMap mutableIntObjectMap = this.providerUpdates;
                        if (mutableIntObjectMap == null || (persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) mutableIntObjectMap.get(i)) == null) {
                            SlotReader slotReader2 = this.reader;
                            persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) slotReader2.aux(i, slotReader2.groups);
                        }
                        this.providerCache = persistentCompositionLocalHashMap;
                        return persistentCompositionLocalHashMap;
                    }
                }
                i = this.reader.parent(i);
            }
        }
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap3 = this.rootProvider;
        this.providerCache = persistentCompositionLocalHashMap3;
        return persistentCompositionLocalHashMap3;
    }

    public final List currentStackTrace() {
        List list;
        if (!this.sourceMarkersEnabled) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        SlotWriter slotWriter = this.writer;
        arrayList.addAll(ComposeStackTraceBuilderKt.buildTrace(slotWriter, null, slotWriter.currentGroup, null));
        SlotReader slotReader = this.reader;
        if (slotReader.closed || slotReader.groupsSize == 0) {
            list = EmptyList.INSTANCE;
        } else {
            ReaderTraceBuilder readerTraceBuilder = new ReaderTraceBuilder(slotReader);
            int iParent = slotReader.parent;
            Object objValueOf = Integer.valueOf(slotReader.currentSlot - SlotTableKt.access$slotAnchor(iParent, slotReader.groups));
            while (iParent >= 0) {
                readerTraceBuilder.processEdge(slotReader.table.sourceInformationOf(iParent), objValueOf);
                objValueOf = slotReader.anchor(iParent);
                iParent = slotReader.parent(iParent);
            }
            list = readerTraceBuilder._trace;
        }
        arrayList.addAll(list);
        arrayList.addAll(parentStackTrace());
        return arrayList;
    }

    @Override // androidx.compose.runtime.Composer
    public final void deactivateToEndGroup(boolean z) {
        if (this.groupNodeCount != 0) {
            ComposerKt.composeImmediateRuntimeError("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (this.inserting) {
            return;
        }
        if (!z) {
            skipReaderToGroupEnd();
            return;
        }
        SlotReader slotReader = this.reader;
        int i = slotReader.currentGroup;
        int i2 = slotReader.currentEnd;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.getClass();
        composerChangeListWriter.realizeOperationLocation(false);
        composerChangeListWriter.changeList.operations.pushOp(Operation.DeactivateCurrentGroup.INSTANCE);
        ComposerKt.access$removeRange(this.invalidations, i, i2);
        this.reader.skipToGroupEnd();
    }

    /* JADX INFO: renamed from: doCompose-aFTiNEg, reason: not valid java name */
    public final void m321doComposeaFTiNEg(MutableScatterMap mutableScatterMap, Function2 function2) {
        if (this.isComposing) {
            ComposerKt.composeImmediateRuntimeError("Reentrant composition is not supported");
        }
        this.observerHolder.current();
        Trace.beginSection("Compose:recompose");
        try {
            this.compositionToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            this.providerUpdates = null;
            m323updateComposerInvalidationsRY85e9Y(mutableScatterMap);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                startRoot();
                Object objNextSlot = nextSlot();
                if (objNextSlot != function2 && function2 != null) {
                    updateValue(function2);
                }
                ComposerImpl$derivedStateObserver$1 composerImpl$derivedStateObserver$1 = this.derivedStateObserver;
                MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
                try {
                    mutableVectorDerivedStateObservers.add(composerImpl$derivedStateObserver$1);
                    if (function2 != null) {
                        startGroup(200, ComposerKt.invocation);
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
                        function2.invoke(this, 1);
                        end(false);
                    } else if (!this.providersInvalid || objNextSlot == null || objNextSlot.equals(Composer.Companion.getEmpty())) {
                        skipCurrentGroup();
                    } else {
                        startGroup(200, ComposerKt.invocation);
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, objNextSlot);
                        Function2 function22 = (Function2) objNextSlot;
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function22);
                        function22.invoke(this, 1);
                        end(false);
                    }
                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                    endRoot();
                    this.isComposing = false;
                    this.invalidations.clear();
                    if (!this.writer.closed) {
                        ComposerKt.composeImmediateRuntimeError("Check failed");
                    }
                    forceFreshInsertTable();
                } catch (Throwable th) {
                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void doRecordDownsFor(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        doRecordDownsFor(this.reader.parent(i), i2);
        if (this.reader.isNode(i)) {
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            Object objNode = this.reader.node(i);
            composerChangeListWriter.realizeNodeMovementOperations();
            composerChangeListWriter.pendingDownNodes.add(objNode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x037b  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v16 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void end(boolean r42) {
        /*
            Method dump skipped, instruction units count: 1345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.end(boolean):void");
    }

    @Override // androidx.compose.runtime.Composer
    public final void endDefaults() {
        end(false);
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime != null) {
            int i = currentRecomposeScope$runtime.flags;
            if ((i & 1) != 0) {
                currentRecomposeScope$runtime.flags = i | 2;
            }
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void endMovableGroup() {
        end(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endNode() {
        end(true);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endProvider() {
        end(false);
        end(false);
        int iPop = this.providersInvalidStack.pop();
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
        this.providersInvalid = iPop != 0;
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void endProviders() {
        end(false);
        end(false);
        int iPop = this.providersInvalidStack.pop();
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
        this.providersInvalid = iPop != 0;
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    public final void endReplaceGroup() {
        end(false);
    }

    @Override // androidx.compose.runtime.Composer
    public final void endReplaceableGroup() {
        end(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090 A[EDGE_INSN: B:58:0x0090->B:28:0x0090 BREAK  A[LOOP:0: B:15:0x0042->B:27:0x008c], EDGE_INSN: B:59:0x0090->B:28:0x0090 BREAK  A[LOOP:0: B:15:0x0042->B:27:0x008c]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    @Override // androidx.compose.runtime.Composer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.ScopeUpdateScope endRestartGroup() {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.endRestartGroup():androidx.compose.runtime.ScopeUpdateScope");
    }

    @Override // androidx.compose.runtime.Composer
    public final void endReusableGroup() {
        if (this.reusing && this.reader.parent == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        end(false);
    }

    public final void endReuseFromRoot() {
        if (this.isComposing || this.reusingGroup != 100) {
            PreconditionsKt.throwIllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    public final void endRoot() {
        end(false);
        this.parentContext.doneComposing$runtime();
        end(false);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (composerChangeListWriter.startedGroup) {
            composerChangeListWriter.realizeOperationLocation(false);
            composerChangeListWriter.realizeOperationLocation(false);
            composerChangeListWriter.changeList.operations.pushOp(Operation.EndCurrentGroup.INSTANCE);
            composerChangeListWriter.startedGroup = false;
        }
        composerChangeListWriter.pushPendingUpsAndDowns();
        if (composerChangeListWriter.startedGroups.tos != 0) {
            ComposerKt.composeImmediateRuntimeError("Missed recording an endGroup()");
        }
        if (!this.pendingStack.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Start/end imbalance");
        }
        cleanUpCompose();
        this.reader.close();
        int iPop = this.providersInvalidStack.pop();
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
        this.providersInvalid = iPop != 0;
    }

    public final void enterGroup(boolean z, Pending pending) {
        this.pendingStack.add(this.pending);
        this.pending = pending;
        IntStack intStack = this.parentStateStack;
        intStack.push(this.groupNodeCount);
        intStack.push(this.rGroupIndex);
        intStack.push(this.nodeIndex);
        if (z) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    public final void forceFreshInsertTable() {
        SlotTable slotTable = new SlotTable();
        if (this.sourceMarkersEnabled) {
            slotTable.collectSourceInformation();
        }
        if (this.parentContext.getCollectingCallByInformation$runtime()) {
            slotTable.calledByMap = new MutableIntObjectMap((Object) null);
        }
        this.insertTable = slotTable;
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        slotWriterOpenWriter.close(true);
        this.writer = slotWriterOpenWriter;
    }

    @Override // androidx.compose.runtime.Composer
    public final Applier getApplier() {
        return this.applier;
    }

    @Override // androidx.compose.runtime.Composer
    public final CoroutineContext getApplyCoroutineContext() {
        return this.applyCoroutineContext;
    }

    @Override // androidx.compose.runtime.Composer
    public final long getCompositeKeyHashCode() {
        return this.compositeKeyHashCode;
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionData getCompositionData() {
        CompositionDataImpl compositionDataImpl = this._compositionData;
        if (compositionDataImpl != null) {
            return compositionDataImpl;
        }
        CompositionImpl compositionImpl = this.composition;
        CompositionDataImpl compositionDataImpl2 = new CompositionDataImpl();
        compositionDataImpl2.composition = compositionImpl;
        VarHandle.storeStoreFence();
        this._compositionData = compositionDataImpl2;
        return compositionDataImpl2;
    }

    @Override // androidx.compose.runtime.Composer
    public final CompositionLocalMap getCurrentCompositionLocalMap() {
        return currentCompositionLocalScope();
    }

    public final RecomposeScopeImpl getCurrentRecomposeScope$runtime() {
        ArrayList arrayList = this.invalidateStack;
        if (this.childrenComposing != 0 || arrayList.isEmpty()) {
            return null;
        }
        return (RecomposeScopeImpl) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList, 1);
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean getDefaultsInvalid() {
        if (!getSkipping() || this.providersInvalid) {
            return true;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        return (currentRecomposeScope$runtime == null || (currentRecomposeScope$runtime.flags & 4) == 0) ? false : true;
    }

    public final CompositionErrorContextImpl getErrorContext$runtime() {
        if (this.sourceMarkersEnabled) {
            return this.errorContext;
        }
        return null;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean getInserting() {
        return this.inserting;
    }

    @Override // androidx.compose.runtime.Composer
    public final RecomposeScopeImpl getRecomposeScope() {
        return getCurrentRecomposeScope$runtime();
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean getSkipping() {
        RecomposeScopeImpl currentRecomposeScope$runtime;
        return (this.inserting || this.reusing || this.providersInvalid || (currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime()) == null || (currentRecomposeScope$runtime.flags & 8) != 0) ? false : true;
    }

    @Override // androidx.compose.runtime.Composer
    public final void insertMovableContent(MovableContent movableContent, Object obj) {
        invokeMovableContentLambda(movableContent, currentCompositionLocalScope(), obj, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(3:(3:(7:(36:28|(1:30)|31|(1:33)(1:34)|35|(1:37)(1:38)|(1:40)|43|129|44|45|(4:47|(1:49)(1:50)|51|(1:53))(1:54)|55|121|56|123|57|117|58|59|125|60|61|119|62|63|113|64|111|65|108|66|(1:68)|127|69|70)(1:41)|108|66|(0)|127|69|70)|111|65)|113|64)|121|56|123|57|117|58|59|125|60|61|119|62|63) */
    /* JADX WARN: Can't wrap try/catch for region: R(23:23|(1:25)(1:26)|(3:(3:(7:(36:28|(1:30)|31|(1:33)(1:34)|35|(1:37)(1:38)|(1:40)|43|129|44|45|(4:47|(1:49)(1:50)|51|(1:53))(1:54)|55|121|56|123|57|117|58|59|125|60|61|119|62|63|113|64|111|65|108|66|(1:68)|127|69|70)(1:41)|108|66|(0)|127|69|70)|111|65)|113|64)|42|43|129|44|45|(0)(0)|55|121|56|123|57|117|58|59|125|60|61|119|62|63) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0216, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0217, code lost:
    
        r23 = r11;
        r13 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x021b, code lost:
    
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x021d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x021e, code lost:
    
        r13 = r5;
        r23 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0225, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0226, code lost:
    
        r23 = r11;
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x022c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x022d, code lost:
    
        r23 = r11;
        r11 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0124 A[Catch: all -> 0x00b1, TryCatch #1 {all -> 0x00b1, blocks: (B:3:0x000c, B:5:0x001c, B:7:0x0052, B:9:0x005a, B:11:0x0060, B:12:0x0065, B:13:0x0068, B:17:0x00a6, B:71:0x01fb, B:21:0x00b5, B:22:0x00b8, B:23:0x00b9, B:25:0x00bf, B:28:0x00c6, B:30:0x00cc, B:31:0x00d2, B:35:0x00dc, B:37:0x00e9, B:42:0x0107, B:43:0x0109, B:45:0x011b, B:47:0x0124, B:49:0x012f, B:51:0x0140, B:53:0x0146, B:55:0x0159, B:70:0x01f8, B:98:0x023a, B:99:0x023d, B:101:0x023f, B:102:0x0242, B:38:0x00f7, B:34:0x00d7, B:26:0x00c2, B:103:0x0243, B:14:0x006c, B:16:0x009b, B:44:0x0114), top: B:110:0x000c, inners: #4, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e6 A[Catch: all -> 0x0210, TRY_LEAVE, TryCatch #0 {all -> 0x0210, blocks: (B:66:0x01d9, B:68:0x01e6, B:90:0x0229, B:91:0x022b), top: B:108:0x01d9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void insertMovableContentGuarded(java.util.List r25) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.insertMovableContentGuarded(java.util.List):void");
    }

    public final void invokeMovableContentLambda(MovableContent movableContent, PersistentCompositionLocalHashMap persistentCompositionLocalHashMap, Object obj, boolean z) {
        startMovableGroup(126665345, movableContent);
        nextSlot();
        updateValue(obj);
        long j = this.compositeKeyHashCode;
        try {
            this.compositeKeyHashCode = 126665345;
            if (this.inserting) {
                SlotWriter.markGroup$default(this.writer);
            }
            boolean z2 = (this.inserting || Intrinsics.areEqual(this.reader.getGroupAux(), persistentCompositionLocalHashMap)) ? false : true;
            if (z2) {
                recordProviderUpdate(persistentCompositionLocalHashMap);
            }
            m322startBaiHCIY(202, 0, ComposerKt.compositionLocalMap, persistentCompositionLocalHashMap);
            this.providerCache = null;
            if (!this.inserting || z) {
                boolean z3 = this.providersInvalid;
                this.providersInvalid = z2;
                movableContent.getClass();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$content = movableContent;
                anonymousClass1.$parameter = obj;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(316014703, true, anonymousClass1);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, composableLambdaComposableLambdaInstance);
                ((ComposableLambdaImpl) composableLambdaComposableLambdaInstance).invoke((Object) this, (Object) 1);
                this.providersInvalid = z3;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.insertMovableContent$runtime(new MovableContentStateReference(movableContent, obj, this.composition, this.insertTable, slotWriter.anchor(slotWriter.parent(slotWriter.parent, slotWriter.groups)), EmptyList.INSTANCE, currentCompositionLocalScope(), null));
            }
        } catch (Throwable th) {
            try {
                ComposerImpl$$ExternalSyntheticLambda2 composerImpl$$ExternalSyntheticLambda2 = new ComposerImpl$$ExternalSyntheticLambda2(1);
                composerImpl$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                ComposeStackTraceKt.tryAttachComposeStackTrace(th, composerImpl$$ExternalSyntheticLambda2);
                throw th;
            } finally {
                end(false);
                this.providerCache = null;
                this.compositeKeyHashCode = j;
                end(false);
            }
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final Object joinKey(Object obj, Object obj2) {
        SlotReader slotReader = this.reader;
        int i = slotReader.currentGroup;
        Object key = ComposerKt.getKey(i < slotReader.currentEnd ? slotReader.objectKey(i, slotReader.groups) : null, obj, obj2);
        return key == null ? new JoinedKey(obj, obj2) : key;
    }

    public final Object nextSlot() {
        if (!this.inserting) {
            Object next = this.reader.next();
            return (!this.reusing || (next instanceof CompositionContextHolder)) ? next : Composer.Companion.getEmpty();
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        return Composer.Companion.getEmpty();
    }

    public final List parentStackTrace() {
        CompositionContext compositionContext = this.parentContext;
        Composition composition$runtime = compositionContext.getComposition$runtime();
        CompositionImpl compositionImpl = composition$runtime != null ? (CompositionImpl) composition$runtime : null;
        if (compositionImpl == null) {
            return EmptyList.INSTANCE;
        }
        SlotTable slotTable = compositionImpl.slotTable;
        SlotReader slotReaderOpenReader = slotTable.openReader();
        try {
            Integer numFindSubcompositionContextGroup$lambda$3$scanGroup = ComposeStackTraceBuilderKt.findSubcompositionContextGroup$lambda$3$scanGroup(slotReaderOpenReader, compositionContext, 0, slotReaderOpenReader.groupsSize);
            if (numFindSubcompositionContextGroup$lambda$3$scanGroup == null) {
                return EmptyList.INSTANCE;
            }
            try {
                return ComposeStackTraceBuilderKt.traceForGroup(slotTable.openReader(), numFindSubcompositionContextGroup$lambda$3$scanGroup.intValue(), 0);
            } finally {
            }
        } finally {
        }
    }

    public final int rGroupIndexOf(int i) {
        int iParent = this.reader.parent(i) + 1;
        int i2 = 0;
        while (iParent < i) {
            if (!this.reader.hasObjectKey(iParent)) {
                i2++;
            }
            iParent += SlotTableKt.access$groupSize(iParent, this.reader.groups);
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #1 {all -> 0x0028, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0024, B:12:0x002d, B:11:0x002a, B:15:0x0034, B:18:0x003c, B:21:0x0044, B:23:0x004c, B:25:0x0052, B:26:0x0056, B:27:0x0057, B:29:0x005d, B:22:0x0048), top: B:36:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object recomposeMovableContent(androidx.compose.runtime.CompositionImpl r9, androidx.compose.runtime.CompositionImpl r10, java.lang.Integer r11, java.util.List r12, kotlin.jvm.functions.Function0 r13) {
        /*
            r8 = this;
            boolean r0 = r8.isComposing
            int r1 = r8.nodeIndex
            r2 = 1
            r8.isComposing = r2     // Catch: java.lang.Throwable -> L28
            r2 = 0
            r8.nodeIndex = r2     // Catch: java.lang.Throwable -> L28
            int r3 = r12.size()     // Catch: java.lang.Throwable -> L28
            r4 = r2
        Lf:
            r5 = 0
            if (r4 >= r3) goto L30
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L28
            kotlin.Pair r6 = (kotlin.Pair) r6     // Catch: java.lang.Throwable -> L28
            java.lang.Object r7 = r6.component1()     // Catch: java.lang.Throwable -> L28
            androidx.compose.runtime.RecomposeScopeImpl r7 = (androidx.compose.runtime.RecomposeScopeImpl) r7     // Catch: java.lang.Throwable -> L28
            java.lang.Object r6 = r6.component2()     // Catch: java.lang.Throwable -> L28
            if (r6 == 0) goto L2a
            r8.tryImminentInvalidation$runtime(r7, r6)     // Catch: java.lang.Throwable -> L28
            goto L2d
        L28:
            r9 = move-exception
            goto L66
        L2a:
            r8.tryImminentInvalidation$runtime(r7, r5)     // Catch: java.lang.Throwable -> L28
        L2d:
            int r4 = r4 + 1
            goto Lf
        L30:
            if (r9 == 0) goto L5d
            if (r11 == 0) goto L39
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L28
            goto L3a
        L39:
            r11 = -1
        L3a:
            if (r10 == 0) goto L57
            boolean r12 = r10.equals(r9)     // Catch: java.lang.Throwable -> L28
            if (r12 != 0) goto L57
            if (r11 < 0) goto L57
            r9.invalidationDelegate = r10     // Catch: java.lang.Throwable -> L28
            r9.invalidationDelegateGroup = r11     // Catch: java.lang.Throwable -> L28
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L51
            r9.invalidationDelegate = r5     // Catch: java.lang.Throwable -> L28
            r9.invalidationDelegateGroup = r2     // Catch: java.lang.Throwable -> L28
            goto L5b
        L51:
            r10 = move-exception
            r9.invalidationDelegate = r5     // Catch: java.lang.Throwable -> L28
            r9.invalidationDelegateGroup = r2     // Catch: java.lang.Throwable -> L28
            throw r10     // Catch: java.lang.Throwable -> L28
        L57:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L28
        L5b:
            if (r10 != 0) goto L61
        L5d:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L28
        L61:
            r8.isComposing = r0
            r8.nodeIndex = r1
            return r10
        L66:
            r8.isComposing = r0
            r8.nodeIndex = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.recomposeMovableContent(androidx.compose.runtime.CompositionImpl, androidx.compose.runtime.CompositionImpl, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recomposeToGroupEnd() {
        /*
            Method dump skipped, instruction units count: 909
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.recomposeToGroupEnd():void");
    }

    public final void recordDelete() {
        reportFreeMovableContent(this.reader.currentGroup);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.realizeOperationLocation(false);
        composerChangeListWriter.recordSlotEditing();
        composerChangeListWriter.changeList.operations.pushOp(Operation.RemoveCurrentGroup.INSTANCE);
        int i = composerChangeListWriter.writersReaderDelta;
        SlotReader slotReader = composerChangeListWriter.composer.reader;
        composerChangeListWriter.writersReaderDelta = SlotTableKt.access$groupSize(slotReader.currentGroup, slotReader.groups) + i;
    }

    public final void recordProviderUpdate(PersistentCompositionLocalHashMap persistentCompositionLocalHashMap) {
        MutableIntObjectMap mutableIntObjectMap = this.providerUpdates;
        if (mutableIntObjectMap == null) {
            mutableIntObjectMap = new MutableIntObjectMap((Object) null);
            this.providerUpdates = mutableIntObjectMap;
        }
        mutableIntObjectMap.set(this.reader.currentGroup, persistentCompositionLocalHashMap);
    }

    @Override // androidx.compose.runtime.Composer
    public final void recordSideEffect(Function0 function0) {
        Operations operations = this.changeListWriter.changeList.operations;
        operations.pushOp(Operation.SideEffect.INSTANCE);
        Operations.WriteScope.m329setObjectDKhxnng(operations, 0, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recordUpsAndDowns(int r7, int r8, int r9) {
        /*
            r6 = this;
            androidx.compose.runtime.SlotReader r0 = r6.reader
            com.android.systemui.compose.EnableCommand$enableCompositionTracing$1 r1 = androidx.compose.runtime.ComposerKt.compositionTracer
            if (r7 != r8) goto L7
            goto L1c
        L7:
            if (r7 == r9) goto L6d
            if (r8 != r9) goto Ld
            goto L6d
        Ld:
            int r1 = r0.parent(r7)
            if (r1 != r8) goto L16
            r9 = r8
            goto L6d
        L16:
            int r1 = r0.parent(r8)
            if (r1 != r7) goto L1e
        L1c:
            r9 = r7
            goto L6d
        L1e:
            int r1 = r0.parent(r7)
            int r2 = r0.parent(r8)
            if (r1 != r2) goto L2d
            int r9 = r0.parent(r7)
            goto L6d
        L2d:
            r1 = 0
            r2 = r7
            r3 = r1
        L30:
            if (r2 <= 0) goto L3b
            if (r2 == r9) goto L3b
            int r2 = r0.parent(r2)
            int r3 = r3 + 1
            goto L30
        L3b:
            r2 = r8
            r4 = r1
        L3d:
            if (r2 <= 0) goto L48
            if (r2 == r9) goto L48
            int r2 = r0.parent(r2)
            int r4 = r4 + 1
            goto L3d
        L48:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4c:
            if (r2 >= r9) goto L55
            int r5 = r0.parent(r5)
            int r2 = r2 + 1
            goto L4c
        L55:
            int r4 = r4 - r3
            r9 = r8
        L57:
            if (r1 >= r4) goto L60
            int r9 = r0.parent(r9)
            int r1 = r1 + 1
            goto L57
        L60:
            r1 = r9
            r9 = r5
        L62:
            if (r9 == r1) goto L6d
            int r9 = r0.parent(r9)
            int r1 = r0.parent(r1)
            goto L62
        L6d:
            if (r7 <= 0) goto L81
            if (r7 == r9) goto L81
            boolean r1 = r0.isNode(r7)
            if (r1 == 0) goto L7c
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r6.changeListWriter
            r1.moveUp()
        L7c:
            int r7 = r0.parent(r7)
            goto L6d
        L81:
            r6.doRecordDownsFor(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.recordUpsAndDowns(int, int, int):void");
    }

    @Override // androidx.compose.runtime.Composer
    public final void recordUsed(RecomposeScopeImpl recomposeScopeImpl) {
        recomposeScopeImpl.flags |= 1;
    }

    @Override // androidx.compose.runtime.Composer
    public final Object rememberedValue() {
        if (!this.inserting) {
            Object next = this.reader.next();
            return (!this.reusing || (next instanceof CompositionContextHolder)) ? next instanceof RememberObserverHolder ? ((RememberObserverHolder) next).wrapped : next : Composer.Companion.getEmpty();
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        return Composer.Companion.getEmpty();
    }

    public final void reportFreeMovableContent(int i) {
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        boolean zIsNode = this.reader.isNode(i);
        if (zIsNode) {
            composerChangeListWriter.realizeNodeMovementOperations();
            Object objNode = this.reader.node(i);
            composerChangeListWriter.realizeNodeMovementOperations();
            composerChangeListWriter.pendingDownNodes.add(objNode);
        }
        reportFreeMovableContent$reportGroup(this, i, i, zIsNode, 0);
        composerChangeListWriter.realizeNodeMovementOperations();
        if (zIsNode) {
            composerChangeListWriter.moveUp();
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean shouldExecute(boolean z, int i) {
        if ((i & 1) == 0 && (this.inserting || this.reusing)) {
            LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0 = this.shouldPauseCallback;
            if (layoutNodeSubcompositionsState$$ExternalSyntheticLambda0 != null && getCurrentRecomposeScope$runtime() != null) {
                layoutNodeSubcompositionsState$$ExternalSyntheticLambda0.getClass();
            }
        } else if (!z && getSkipping()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void skipCurrentGroup() {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.skipCurrentGroup():void");
    }

    public final void skipReaderToGroupEnd() {
        SlotReader slotReader = this.reader;
        int i = slotReader.parent;
        this.groupNodeCount = i >= 0 ? slotReader.groups[(i * 5) + 1] & 67108863 : 0;
        slotReader.skipToGroupEnd();
    }

    @Override // androidx.compose.runtime.Composer
    public final void skipToGroupEnd() {
        if (this.groupNodeCount != 0) {
            ComposerKt.composeImmediateRuntimeError("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.inserting) {
            return;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime != null) {
            int i = currentRecomposeScope$runtime.flags;
            if ((i & 128) == 0) {
                currentRecomposeScope$runtime.flags = i | 16;
            }
        }
        if (this.invalidations.isEmpty()) {
            skipReaderToGroupEnd();
        } else {
            recomposeToGroupEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /* JADX INFO: renamed from: start-BaiHCIY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m322startBaiHCIY(int r26, int r27, java.lang.Object r28, java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m322startBaiHCIY(int, int, java.lang.Object, java.lang.Object):void");
    }

    @Override // androidx.compose.runtime.Composer
    public final void startDefaults() {
        m322startBaiHCIY(-127, 0, null, null);
    }

    public final void startGroup(int i, OpaqueKey opaqueKey) {
        m322startBaiHCIY(i, 0, opaqueKey, null);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startMovableGroup(int i, Object obj) {
        m322startBaiHCIY(i, 0, obj, null);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startNode() {
        m322startBaiHCIY(125, 1, null, null);
        this.nodeExpected = true;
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
    @Override // androidx.compose.runtime.Composer
    public final void startProvider(ProvidedValue providedValue) {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = currentCompositionLocalScope();
        startGroup(201, ComposerKt.provider);
        Object objRememberedValue = rememberedValue();
        ValueHolder valueHolder = Intrinsics.areEqual(objRememberedValue, Composer.Companion.getEmpty()) ? null : (ValueHolder) objRememberedValue;
        ProvidableCompositionLocal providableCompositionLocal = providedValue.compositionLocal;
        ValueHolder valueHolderUpdatedStateOf$runtime = providableCompositionLocal.updatedStateOf$runtime(providedValue, valueHolder);
        boolean zAreEqual = Intrinsics.areEqual(valueHolderUpdatedStateOf$runtime, valueHolder);
        if (!zAreEqual) {
            updateRememberedValue(valueHolderUpdatedStateOf$runtime);
        }
        boolean z = true;
        if (!this.inserting) {
            SlotReader slotReader = this.reader;
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) slotReader.aux(slotReader.currentGroup, slotReader.groups);
            if (!(getSkipping() && zAreEqual) && (providedValue.canOverride || !persistentCompositionLocalHashMapCurrentCompositionLocalScope.containsKey(providableCompositionLocal))) {
                persistentCompositionLocalHashMapCurrentCompositionLocalScope = persistentCompositionLocalHashMapCurrentCompositionLocalScope.putValue(providableCompositionLocal, valueHolderUpdatedStateOf$runtime);
            } else if ((zAreEqual && !this.providersInvalid) || !this.providersInvalid) {
                persistentCompositionLocalHashMapCurrentCompositionLocalScope = persistentCompositionLocalHashMap;
            }
            if (!this.reusing && persistentCompositionLocalHashMap == persistentCompositionLocalHashMapCurrentCompositionLocalScope) {
            }
            if (z && !this.inserting) {
                recordProviderUpdate(persistentCompositionLocalHashMapCurrentCompositionLocalScope);
            }
            this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
            this.providersInvalid = z;
            this.providerCache = persistentCompositionLocalHashMapCurrentCompositionLocalScope;
            m322startBaiHCIY(202, 0, ComposerKt.compositionLocalMap, persistentCompositionLocalHashMapCurrentCompositionLocalScope);
        }
        if (providedValue.canOverride || !persistentCompositionLocalHashMapCurrentCompositionLocalScope.containsKey(providableCompositionLocal)) {
            persistentCompositionLocalHashMapCurrentCompositionLocalScope = persistentCompositionLocalHashMapCurrentCompositionLocalScope.putValue(providableCompositionLocal, valueHolderUpdatedStateOf$runtime);
        }
        this.writerHasAProvider = true;
        z = false;
        if (z) {
            recordProviderUpdate(persistentCompositionLocalHashMapCurrentCompositionLocalScope);
        }
        this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
        this.providersInvalid = z;
        this.providerCache = persistentCompositionLocalHashMapCurrentCompositionLocalScope;
        m322startBaiHCIY(202, 0, ComposerKt.compositionLocalMap, persistentCompositionLocalHashMapCurrentCompositionLocalScope);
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
    @Override // androidx.compose.runtime.Composer
    public final void startProviders(ProvidedValue[] providedValueArr) {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapBuild$1;
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = currentCompositionLocalScope();
        startGroup(201, ComposerKt.provider);
        boolean z = true;
        if (this.inserting) {
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapUpdateCompositionMap = CompositionLocalMapKt.updateCompositionMap(providedValueArr, persistentCompositionLocalHashMapCurrentCompositionLocalScope, PersistentCompositionLocalHashMap.Empty);
            persistentCompositionLocalHashMapCurrentCompositionLocalScope.getClass();
            PersistentCompositionLocalHashMap.Builder builder = new PersistentCompositionLocalHashMap.Builder(persistentCompositionLocalHashMapCurrentCompositionLocalScope);
            builder.map = persistentCompositionLocalHashMapCurrentCompositionLocalScope;
            builder.putAll(persistentCompositionLocalHashMapUpdateCompositionMap);
            persistentCompositionLocalHashMapBuild$1 = builder.build$1();
            startGroup(204, ComposerKt.providerMaps);
            nextSlot();
            updateValue(persistentCompositionLocalHashMapBuild$1);
            nextSlot();
            updateValue(persistentCompositionLocalHashMapUpdateCompositionMap);
            end(false);
            this.writerHasAProvider = true;
        } else {
            SlotReader slotReader = this.reader;
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) slotReader.groupGet(slotReader.currentGroup, 0);
            SlotReader slotReader2 = this.reader;
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMap2 = (PersistentCompositionLocalHashMap) slotReader2.groupGet(slotReader2.currentGroup, 1);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapUpdateCompositionMap2 = CompositionLocalMapKt.updateCompositionMap(providedValueArr, persistentCompositionLocalHashMapCurrentCompositionLocalScope, persistentCompositionLocalHashMap2);
            if (!getSkipping() || this.reusing || !Intrinsics.areEqual(persistentCompositionLocalHashMap2, persistentCompositionLocalHashMapUpdateCompositionMap2)) {
                persistentCompositionLocalHashMapCurrentCompositionLocalScope.getClass();
                PersistentCompositionLocalHashMap.Builder builder2 = new PersistentCompositionLocalHashMap.Builder(persistentCompositionLocalHashMapCurrentCompositionLocalScope);
                builder2.map = persistentCompositionLocalHashMapCurrentCompositionLocalScope;
                builder2.putAll(persistentCompositionLocalHashMapUpdateCompositionMap2);
                persistentCompositionLocalHashMapBuild$1 = builder2.build$1();
                startGroup(204, ComposerKt.providerMaps);
                nextSlot();
                updateValue(persistentCompositionLocalHashMapBuild$1);
                nextSlot();
                updateValue(persistentCompositionLocalHashMapUpdateCompositionMap2);
                end(false);
                if (!this.reusing && Intrinsics.areEqual(persistentCompositionLocalHashMapBuild$1, persistentCompositionLocalHashMap)) {
                }
                if (z && !this.inserting) {
                    recordProviderUpdate(persistentCompositionLocalHashMapBuild$1);
                }
                this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
                this.providersInvalid = z;
                this.providerCache = persistentCompositionLocalHashMapBuild$1;
                m322startBaiHCIY(202, 0, ComposerKt.compositionLocalMap, persistentCompositionLocalHashMapBuild$1);
            }
            this.groupNodeCount = this.reader.skipGroup() + this.groupNodeCount;
            persistentCompositionLocalHashMapBuild$1 = persistentCompositionLocalHashMap;
        }
        z = false;
        if (z) {
            recordProviderUpdate(persistentCompositionLocalHashMapBuild$1);
        }
        this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
        this.providersInvalid = z;
        this.providerCache = persistentCompositionLocalHashMapBuild$1;
        m322startBaiHCIY(202, 0, ComposerKt.compositionLocalMap, persistentCompositionLocalHashMapBuild$1);
    }

    public final void startReaderGroup(Object obj, boolean z) {
        if (z) {
            SlotReader slotReader = this.reader;
            if (slotReader.emptyCount <= 0) {
                if ((slotReader.groups[(slotReader.currentGroup * 5) + 1] & 1073741824) == 0) {
                    PreconditionsKt.throwIllegalArgumentException("Expected a node group");
                }
                slotReader.startGroup();
                return;
            }
            return;
        }
        if (obj != null && this.reader.getGroupAux() != obj) {
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            composerChangeListWriter.getClass();
            composerChangeListWriter.realizeOperationLocation(false);
            Operations operations = composerChangeListWriter.changeList.operations;
            operations.pushOp(Operation.UpdateAuxData.INSTANCE);
            Operations.WriteScope.m329setObjectDKhxnng(operations, 0, obj);
        }
        this.reader.startGroup();
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReplaceGroup(int i) {
        int i2;
        int i3;
        if (this.pending != null) {
            m322startBaiHCIY(i, 0, null, null);
            return;
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ ((long) i), 3) ^ ((long) this.rGroupIndex);
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        if (this.inserting) {
            slotReader.emptyCount++;
            SlotWriter slotWriter = this.writer;
            Composer.Companion companion = Composer.Companion;
            Object empty = companion.getEmpty();
            slotWriter.getClass();
            slotWriter.startGroup(i, empty, false, companion.getEmpty());
            enterGroup(false, null);
            return;
        }
        if (slotReader.getGroupKey() == i && ((i3 = slotReader.currentGroup) >= slotReader.currentEnd || (slotReader.groups[(i3 * 5) + 1] & 536870912) == 0)) {
            slotReader.startGroup();
            enterGroup(false, null);
            return;
        }
        if (slotReader.emptyCount <= 0 && (i2 = slotReader.currentGroup) != slotReader.currentEnd) {
            int i4 = this.nodeIndex;
            recordDelete();
            this.changeListWriter.removeNode(i4, slotReader.skipGroup());
            ComposerKt.access$removeRange(this.invalidations, i2, slotReader.currentGroup);
        }
        slotReader.emptyCount++;
        this.inserting = true;
        this.providerCache = null;
        if (this.writer.closed) {
            SlotWriter slotWriterOpenWriter = this.insertTable.openWriter();
            this.writer = slotWriterOpenWriter;
            slotWriterOpenWriter.skipToGroupEnd();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
        SlotWriter slotWriter2 = this.writer;
        slotWriter2.beginInsert();
        int i5 = slotWriter2.currentGroup;
        Composer.Companion companion2 = Composer.Companion;
        slotWriter2.startGroup(i, companion2.getEmpty(), false, companion2.getEmpty());
        this.insertAnchor = slotWriter2.anchor(i5);
        enterGroup(false, null);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReplaceableGroup() {
        m322startBaiHCIY(1219399079, 0, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    @Override // androidx.compose.runtime.Composer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.Composer startRestartGroup(int r6) {
        /*
            r5 = this;
            androidx.compose.runtime.CompositionObserverHolder r0 = r5.observerHolder
            r5.startReplaceGroup(r6)
            androidx.compose.runtime.CompositionImpl r6 = r5.composition
            boolean r1 = r5.inserting
            if (r1 == 0) goto L26
            androidx.compose.runtime.RecomposeScopeImpl r1 = new androidx.compose.runtime.RecomposeScopeImpl
            r1.<init>(r6)
            java.util.ArrayList r6 = r5.invalidateStack
            r6.add(r1)
            r5.updateValue(r1)
            int r6 = r5.compositionToken
            r1.currentToken = r6
            int r6 = r1.flags
            r6 = r6 & (-17)
            r1.flags = r6
            r0.current()
            return r5
        L26:
            java.util.List r1 = r5.invalidations
            androidx.compose.runtime.SlotReader r2 = r5.reader
            int r2 = r2.parent
            int r2 = androidx.compose.runtime.ComposerKt.findLocation(r2, r1)
            if (r2 < 0) goto L39
            java.lang.Object r1 = r1.remove(r2)
            androidx.compose.runtime.Invalidation r1 = (androidx.compose.runtime.Invalidation) r1
            goto L3a
        L39:
            r1 = 0
        L3a:
            androidx.compose.runtime.SlotReader r2 = r5.reader
            java.lang.Object r2 = r2.next()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L55
            androidx.compose.runtime.RecomposeScopeImpl r2 = new androidx.compose.runtime.RecomposeScopeImpl
            r2.<init>(r6)
            r5.updateValue(r2)
            goto L57
        L55:
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
        L57:
            r6 = 0
            r3 = 1
            if (r1 != 0) goto L6f
            int r1 = r2.flags
            r4 = r1 & 64
            if (r4 == 0) goto L63
            r4 = r3
            goto L64
        L63:
            r4 = r6
        L64:
            if (r4 == 0) goto L6a
            r1 = r1 & (-65)
            r2.flags = r1
        L6a:
            if (r4 == 0) goto L6d
            goto L6f
        L6d:
            r1 = r6
            goto L70
        L6f:
            r1 = r3
        L70:
            int r4 = r2.flags
            if (r1 == 0) goto L77
            r1 = r4 | 8
            goto L79
        L77:
            r1 = r4 & (-9)
        L79:
            r2.flags = r1
            java.util.ArrayList r1 = r5.invalidateStack
            r1.add(r2)
            int r1 = r5.compositionToken
            r2.currentToken = r1
            int r1 = r2.flags
            r1 = r1 & (-17)
            r2.flags = r1
            r0.current()
            int r0 = r2.flags
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto Lb7
            r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
            r0 = r0 | 512(0x200, float:7.17E-43)
            r2.flags = r0
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r5.changeListWriter
            androidx.compose.runtime.changelist.ChangeList r0 = r0.changeList
            androidx.compose.runtime.changelist.Operations r0 = r0.operations
            androidx.compose.runtime.changelist.Operation$StartResumingScope r1 = androidx.compose.runtime.changelist.Operation.StartResumingScope.INSTANCE
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations.WriteScope.m329setObjectDKhxnng(r0, r6, r2)
            boolean r6 = r5.reusing
            if (r6 != 0) goto Lb7
            int r6 = r2.flags
            r0 = r6 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto Lb7
            r5.reusing = r3
            r6 = r6 | 1024(0x400, float:1.435E-42)
            r2.flags = r6
        Lb7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.startRestartGroup(int):androidx.compose.runtime.Composer");
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReusableGroup(Object obj) {
        if (!this.inserting && this.reader.getGroupKey() == 207 && !Intrinsics.areEqual(this.reader.getGroupAux(), obj) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.currentGroup;
            this.reusing = true;
        }
        m322startBaiHCIY(207, 0, null, obj);
    }

    @Override // androidx.compose.runtime.Composer
    public final void startReusableNode() {
        m322startBaiHCIY(125, 2, null, null);
        this.nodeExpected = true;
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
    public final void startRoot() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.openReader();
        m322startBaiHCIY(100, 0, null, null);
        CompositionContext compositionContext = this.parentContext;
        compositionContext.startComposing$runtime();
        PersistentCompositionLocalHashMap compositionLocalScope$runtime = compositionContext.getCompositionLocalScope$runtime();
        IntStack intStack = this.providersInvalidStack;
        boolean z = this.providersInvalid;
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
        intStack.push(z ? 1 : 0);
        this.providersInvalid = changed(compositionLocalScope$runtime);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = compositionContext.getCollectingParameterInformation$runtime();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation$runtime();
        }
        if (this.sourceMarkersEnabled) {
            compositionLocalScope$runtime = compositionLocalScope$runtime.putValue(CompositionErrorContextKt.LocalCompositionErrorContext, new StaticValueHolder(getErrorContext$runtime()));
        }
        this.rootProvider = compositionLocalScope$runtime;
        Set set = (Set) CompositionLocalMapKt.read(compositionLocalScope$runtime, InspectionTablesKt.LocalInspectionTables);
        if (set != null) {
            set.add(getCompositionData());
            compositionContext.recordInspectionTable$runtime(set);
        }
        m322startBaiHCIY(Long.hashCode(compositionContext.getCompositeKeyHashCode$runtime()), 0, null, null);
    }

    public final boolean tryImminentInvalidation$runtime(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        Anchor anchor = recomposeScopeImpl.anchor;
        if (anchor == null) {
            return false;
        }
        int iAnchorIndex = this.reader.table.anchorIndex(anchor);
        if (!this.isComposing || iAnchorIndex < this.reader.currentGroup) {
            return false;
        }
        List list = this.invalidations;
        int iFindLocation = ComposerKt.findLocation(iAnchorIndex, list);
        if (iFindLocation < 0) {
            int i = -(iFindLocation + 1);
            if (!(obj instanceof DerivedSnapshotState)) {
                obj = null;
            }
            list.add(i, new Invalidation(recomposeScopeImpl, iAnchorIndex, obj));
            return true;
        }
        Invalidation invalidation = (Invalidation) ((ArrayList) list).get(iFindLocation);
        if (!(obj instanceof DerivedSnapshotState)) {
            invalidation.instances = null;
            return true;
        }
        Object obj2 = invalidation.instances;
        if (obj2 == null) {
            invalidation.instances = obj;
            return true;
        }
        if (obj2 instanceof MutableScatterSet) {
            ((MutableScatterSet) obj2).add(obj);
            return true;
        }
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        MutableScatterSet mutableScatterSet2 = new MutableScatterSet(2);
        mutableScatterSet2.plusAssign(obj2);
        mutableScatterSet2.plusAssign(obj);
        invalidation.instances = mutableScatterSet2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX INFO: renamed from: updateComposerInvalidations-RY85e9Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m323updateComposerInvalidationsRY85e9Y(androidx.collection.MutableScatterMap r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.util.List r2 = r0.invalidations
            int r2 = kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r2)
        La:
            r3 = -1
            if (r3 >= r2) goto L34
            java.util.List r3 = r0.invalidations
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.Object r3 = r3.get(r2)
            androidx.compose.runtime.Invalidation r3 = (androidx.compose.runtime.Invalidation) r3
            androidx.compose.runtime.RecomposeScopeImpl r4 = r3.scope
            androidx.compose.runtime.Anchor r4 = r4.anchor
            if (r4 == 0) goto L2c
            boolean r5 = r4.getValid()
            if (r5 == 0) goto L2c
            int r5 = r3.location
            int r4 = r4.location
            if (r5 == r4) goto L31
            r3.location = r4
            goto L31
        L2c:
            java.util.List r3 = r0.invalidations
            r3.remove(r2)
        L31:
            int r2 = r2 + (-1)
            goto La
        L34:
            java.lang.Object[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L8e
            r6 = 0
        L40:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L89
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L5a:
            if (r11 >= r9) goto L87
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L83
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            androidx.compose.runtime.RecomposeScopeImpl r13 = (androidx.compose.runtime.RecomposeScopeImpl) r13
            androidx.compose.runtime.Anchor r14 = r13.anchor
            if (r14 == 0) goto L83
            int r14 = r14.location
            java.util.List r15 = r0.invalidations
            androidx.compose.runtime.ScopeInvalidated r5 = androidx.compose.runtime.ScopeInvalidated.INSTANCE
            if (r12 != r5) goto L7b
            r12 = 0
        L7b:
            androidx.compose.runtime.Invalidation r5 = new androidx.compose.runtime.Invalidation
            r5.<init>(r13, r14, r12)
            r15.add(r5)
        L83:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L5a
        L87:
            if (r9 != r10) goto L8e
        L89:
            if (r6 == r4) goto L8e
            int r6 = r6 + 1
            goto L40
        L8e:
            java.util.List r0 = r0.invalidations
            androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0 r1 = androidx.compose.runtime.ComposerKt.InvalidationLocationAscending
            kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sortWith(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m323updateComposerInvalidationsRY85e9Y(androidx.collection.MutableScatterMap):void");
    }

    public final void updateNodeCount(int i, int i2) {
        if (updatedNodeCount(i) != i2) {
            if (i < 0) {
                MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap();
                    this.nodeCountVirtualOverrides = mutableIntIntMap;
                }
                mutableIntIntMap.set(i, i2);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                iArr = new int[this.reader.groupsSize];
                Arrays.fill(iArr, 0, iArr.length, -1);
                this.nodeCountOverrides = iArr;
            }
            iArr[i] = i2;
        }
    }

    public final void updateNodeCountOverrides(int i, int i2) {
        int iUpdatedNodeCount = updatedNodeCount(i);
        if (iUpdatedNodeCount != i2) {
            int i3 = i2 - iUpdatedNodeCount;
            int size = this.pendingStack.size() - 1;
            while (i != -1) {
                int iUpdatedNodeCount2 = updatedNodeCount(i) + i3;
                updateNodeCount(i, iUpdatedNodeCount2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        Pending pending = (Pending) this.pendingStack.get(i4);
                        if (pending != null && pending.updateNodeCount(i, iUpdatedNodeCount2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.reader.parent;
                } else if (this.reader.isNode(i)) {
                    return;
                } else {
                    i = this.reader.parent(i);
                }
            }
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final void updateRememberedValue(Object obj) {
        int i;
        SlotReader slotReader;
        int i2;
        SlotWriter slotWriter;
        if (obj instanceof RememberObserver) {
            RememberObserver rememberObserver = (RememberObserver) obj;
            Anchor anchor = null;
            if (this.inserting) {
                SlotWriter slotWriter2 = this.writer;
                EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
                int i3 = slotWriter2.currentGroup;
                if (i3 > slotWriter2.parent + 1) {
                    int i4 = i3 - 1;
                    int iParent = slotWriter2.parent(i4, slotWriter2.groups);
                    while (true) {
                        i2 = i4;
                        i4 = iParent;
                        slotWriter = this.writer;
                        if (i4 == slotWriter.parent || i4 < 0) {
                            break;
                        } else {
                            iParent = slotWriter.parent(i4, slotWriter.groups);
                        }
                    }
                    anchor = slotWriter.anchor(i2);
                }
            } else {
                SlotReader slotReader2 = this.reader;
                EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$12 = ComposerKt.compositionTracer;
                int i5 = slotReader2.currentGroup;
                if (i5 > slotReader2.parent + 1) {
                    int i6 = i5 - 1;
                    int iParent2 = slotReader2.parent(i6);
                    while (true) {
                        i = i6;
                        i6 = iParent2;
                        slotReader = this.reader;
                        if (i6 == slotReader.parent || i6 < 0) {
                            break;
                        } else {
                            iParent2 = slotReader.parent(i6);
                        }
                    }
                    anchor = slotReader.anchor(i);
                }
            }
            RememberObserverHolder rememberObserverHolder = new RememberObserverHolder(rememberObserver, anchor);
            if (this.inserting) {
                Operations operations = this.changeListWriter.changeList.operations;
                operations.pushOp(Operation.Remember.INSTANCE);
                Operations.WriteScope.m329setObjectDKhxnng(operations, 0, rememberObserverHolder);
            }
            this.abandonSet.add(obj);
            obj = rememberObserverHolder;
        }
        updateValue(obj);
    }

    public final void updateValue(Object obj) {
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (this.inserting) {
            this.writer.update(obj);
            return;
        }
        SlotReader slotReader = this.reader;
        if (!slotReader.hadNext) {
            Anchor anchor = slotReader.anchor(slotReader.parent);
            Operations operations = composerChangeListWriter.changeList.operations;
            operations.pushOp(Operation.AppendValue.INSTANCE);
            Operations.WriteScope.m330setObjects4uCC6AY(operations, 0, anchor, 1, obj);
            return;
        }
        int iAccess$slotAnchor = (slotReader.currentSlot - SlotTableKt.access$slotAnchor(slotReader.parent, slotReader.groups)) - 1;
        if (composerChangeListWriter.composer.reader.parent - composerChangeListWriter.writersReaderDelta >= 0) {
            composerChangeListWriter.realizeOperationLocation(true);
            Operations operations2 = composerChangeListWriter.changeList.operations;
            operations2.pushOp(Operation.UpdateValue.INSTANCE);
            Operations.WriteScope.m329setObjectDKhxnng(operations2, 0, obj);
            operations2.intArgs[operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints] = iAccess$slotAnchor;
            return;
        }
        SlotReader slotReader2 = this.reader;
        Anchor anchor2 = slotReader2.anchor(slotReader2.parent);
        Operations operations3 = composerChangeListWriter.changeList.operations;
        operations3.pushOp(Operation.UpdateValue.INSTANCE$3);
        Operations.WriteScope.m330setObjects4uCC6AY(operations3, 0, obj, 1, anchor2);
        operations3.intArgs[operations3.intArgsSize - operations3.opCodes[operations3.opCodesSize - 1].ints] = iAccess$slotAnchor;
    }

    public final int updatedNodeCount(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.reader.nodeCount(i) : i2;
        }
        MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
        if (mutableIntIntMap == null || mutableIntIntMap.findKeyIndex(i) < 0) {
            return 0;
        }
        return mutableIntIntMap.get(i);
    }

    @Override // androidx.compose.runtime.Composer
    public final void useNode() {
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (!this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
        if (this.inserting) {
            ComposerKt.composeImmediateRuntimeError("useNode() called while inserting");
        }
        SlotReader slotReader = this.reader;
        Object objNode = slotReader.node(slotReader.parent);
        composerChangeListWriter.realizeNodeMovementOperations();
        composerChangeListWriter.pendingDownNodes.add(objNode);
        if (this.reusing && (objNode instanceof ComposeNodeLifecycleCallback)) {
            composerChangeListWriter.pushPendingUpsAndDowns();
            composerChangeListWriter.changeList.operations.pushOp(Operation.UseCurrentNode.INSTANCE);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(boolean z) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Boolean) && z == ((Boolean) objNextSlot).booleanValue()) {
            return false;
        }
        updateValue(Boolean.valueOf(z));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(float f) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Float) && f == ((Number) objNextSlot).floatValue()) {
            return false;
        }
        updateValue(Float.valueOf(f));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(long j) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Long) && j == ((Number) objNextSlot).longValue()) {
            return false;
        }
        updateValue(Long.valueOf(j));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public final boolean changed(int i) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Integer) && i == ((Number) objNextSlot).intValue()) {
            return false;
        }
        updateValue(Integer.valueOf(i));
        return true;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CompositionContextHolder implements RememberObserver {
        public CompositionContextImpl ref;

        @Override // androidx.compose.runtime.RememberObserver
        public final void onAbandoned() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onForgotten() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onRemembered() {
        }
    }

    public final PersistentCompositionLocalHashMap currentCompositionLocalScope() {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = this.providerCache;
        return persistentCompositionLocalHashMap != null ? persistentCompositionLocalHashMap : currentCompositionLocalScope(this.reader.parent);
    }
}
