package androidx.compose.runtime;

import android.util.Log;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.collection.MultiValueMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.collection.ScatterSetWrapperKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import androidx.compose.runtime.internal.SnapshotThreadLocal;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.sequences.SequenceBuilderIterator;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Recomposer extends CompositionContext {
    public static final Companion Companion = null;
    public List _knownCompositions;
    public List _knownCompositionsCache;
    public StateFlowImpl _state;
    public BroadcastFrameClock broadcastFrameClock;
    public Throwable closeCause;
    public MutableVector compositionInvalidations;
    public List compositionsAwaitingApply;
    public Set compositionsRemoved;
    public CoroutineContext effectCoroutineContext;
    public JobImpl effectJob;
    public RecomposerErrorState errorState;
    public List failedCompositions;
    public boolean frameClockPaused;
    public List movableContentAwaitingInsert;
    public MutableScatterMap movableContentNestedExtractionsPending;
    public NestedContentMap movableContentNestedStatesAvailable;
    public MutableScatterMap movableContentRemoved;
    public MutableScatterMap movableContentStatesAvailable;
    public SnapshotThreadLocal pausedScopes;
    public Companion recomposerInfo;
    public Job runnerJob;
    public MutableScatterSet snapshotInvalidations;
    public Object stateLock;
    public CancellableContinuationImpl workContinuation;
    public static final StateFlowImpl _runningRecomposers = StateFlowKt.MutableStateFlow(PersistentOrderedSet.EMPTY);
    public static final AtomicReference _hotReloadEnabled = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$removeRunning(Companion companion) {
            StateFlowImpl stateFlowImpl;
            PersistentOrderedSet persistentOrderedSet;
            PersistentOrderedSet persistentOrderedSet2;
            Companion companion2 = Recomposer.Companion;
            do {
                stateFlowImpl = Recomposer._runningRecomposers;
                persistentOrderedSet = (PersistentOrderedSet) stateFlowImpl.getValue();
                Links links = (Links) persistentOrderedSet.hashMap.get(companion);
                if (links == null) {
                    persistentOrderedSet2 = persistentOrderedSet;
                } else {
                    Object obj = links.previous;
                    Object obj2 = links.next;
                    PersistentHashMap persistentHashMapPut = persistentOrderedSet.hashMap;
                    TrieNode trieNodeRemove = persistentHashMapPut.node.remove(companion != null ? companion.hashCode() : 0, 0, companion);
                    if (persistentHashMapPut.node != trieNodeRemove) {
                        persistentHashMapPut = trieNodeRemove == null ? PersistentHashMap.EMPTY : new PersistentHashMap(trieNodeRemove, persistentHashMapPut.size - 1);
                    }
                    EndOfChain endOfChain = EndOfChain.INSTANCE;
                    if (obj != endOfChain) {
                        Object obj3 = persistentHashMapPut.get(obj);
                        obj3.getClass();
                        persistentHashMapPut = persistentHashMapPut.put(obj, new Links(((Links) obj3).previous, obj2));
                    }
                    if (obj2 != endOfChain) {
                        Object obj4 = persistentHashMapPut.get(obj2);
                        obj4.getClass();
                        persistentHashMapPut = persistentHashMapPut.put(obj2, new Links(obj, ((Links) obj4).next));
                    }
                    Object obj5 = obj != endOfChain ? persistentOrderedSet.firstElement : obj2;
                    if (obj2 != endOfChain) {
                        obj = persistentOrderedSet.lastElement;
                    }
                    persistentOrderedSet2 = new PersistentOrderedSet(obj5, obj, persistentHashMapPut);
                }
                if (persistentOrderedSet == persistentOrderedSet2) {
                    return;
                }
            } while (!stateFlowImpl.compareAndSet(persistentOrderedSet, persistentOrderedSet2));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RecomposerErrorState {
        public final Throwable cause;

        public RecomposerErrorState(Throwable th) {
            this.cause = th;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State Idle;
        public static final State Inactive;
        public static final State InactivePendingWork;
        public static final State PendingWork;
        public static final State ShutDown;
        public static final State ShuttingDown;

        static {
            State state = new State("ShutDown", 0);
            ShutDown = state;
            State state2 = new State("ShuttingDown", 1);
            ShuttingDown = state2;
            State state3 = new State("Inactive", 2);
            Inactive = state3;
            State state4 = new State("InactivePendingWork", 3);
            InactivePendingWork = state4;
            State state5 = new State("Idle", 4);
            Idle = state5;
            State state6 = new State("PendingWork", 5);
            PendingWork = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$join$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((State) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(((State) this.L$0) == State.ShutDown);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05382 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        public C05382(Continuation continuation) {
            super(3, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final void invokeSuspend$clearRecompositionState(androidx.compose.runtime.Recomposer r22, java.util.List r23, java.util.List r24, java.util.List r25, androidx.collection.MutableScatterSet r26, androidx.collection.MutableScatterSet r27, androidx.collection.MutableScatterSet r28, androidx.collection.MutableScatterSet r29) {
            /*
                Method dump skipped, instruction units count: 265
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.C05382.invokeSuspend$clearRecompositionState(androidx.compose.runtime.Recomposer, java.util.List, java.util.List, java.util.List, androidx.collection.MutableScatterSet, androidx.collection.MutableScatterSet, androidx.collection.MutableScatterSet, androidx.collection.MutableScatterSet):void");
        }

        public static final void invokeSuspend$fillToInsert(List list, Recomposer recomposer) {
            list.clear();
            synchronized (recomposer.stateLock) {
                try {
                    List list2 = recomposer.movableContentAwaitingInsert;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        list.add((MovableContentStateReference) ((ArrayList) list2).get(i));
                    }
                    recomposer.movableContentAwaitingInsert.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C05382 c05382 = Recomposer.this.new C05382((Continuation) obj3);
            c05382.L$0 = (MonotonicFrameClock) obj2;
            c05382.invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0156, code lost:
        
            if (r2.withFrameNanos(r0, r14) == r1) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00c5 A[DONT_GENERATE] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x021f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0156 -> B:41:0x0159). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x021f -> B:11:0x00c0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 547
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.C05382.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static void applyAndCheck(MutableSnapshot mutableSnapshot) {
        try {
            if (mutableSnapshot.apply() instanceof SnapshotApplyResult.Failure) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            mutableSnapshot.dispose();
        }
    }

    public static final void deletedMovableContent$lambda$95$recordNestedStatesOf(Recomposer recomposer, MovableContentStateReference movableContentStateReference, MovableContentStateReference movableContentStateReference2) {
        List list = movableContentStateReference2.nestedReferences;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                MovableContentStateReference movableContentStateReference3 = (MovableContentStateReference) list.get(i);
                NestedContentMap nestedContentMap = recomposer.movableContentNestedStatesAvailable;
                MovableContent movableContent = movableContentStateReference3.content;
                NestedMovableContent nestedMovableContent = new NestedMovableContent();
                nestedMovableContent.content = movableContentStateReference3;
                nestedMovableContent.container = movableContentStateReference;
                VarHandle.storeStoreFence();
                MultiValueMap.m332addimpl(nestedContentMap.contentMap, movableContent, nestedMovableContent);
                MultiValueMap.m332addimpl(nestedContentMap.containerMap, movableContentStateReference, movableContent);
                deletedMovableContent$lambda$95$recordNestedStatesOf(recomposer, movableContentStateReference, movableContentStateReference3);
            }
        }
    }

    public static final void performInitialMovableContentInserts$fillToInsert(List list, Recomposer recomposer, CompositionImpl compositionImpl) {
        list.clear();
        synchronized (recomposer.stateLock) {
            Iterator it = recomposer.movableContentAwaitingInsert.iterator();
            while (it.hasNext()) {
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) it.next();
                if (movableContentStateReference.composition.equals(compositionImpl)) {
                    list.add(movableContentStateReference);
                    it.remove();
                }
            }
        }
    }

    public final void cancel() {
        synchronized (this.stateLock) {
            if (((State) this._state.getValue()).compareTo(State.Idle) >= 0) {
                StateFlowImpl stateFlowImpl = this._state;
                State state = State.ShuttingDown;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, state);
            }
        }
        this.effectJob.cancel(null);
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void composeInitial$runtime(CompositionImpl compositionImpl, Function2 function2) throws Throwable {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        boolean z = compositionImpl.composer.isComposing;
        try {
            int i = 0;
            Recomposer$$ExternalSyntheticLambda0 recomposer$$ExternalSyntheticLambda0 = new Recomposer$$ExternalSyntheticLambda0(i);
            recomposer$$ExternalSyntheticLambda0.f$0 = compositionImpl;
            VarHandle.storeStoreFence();
            Recomposer$$ExternalSyntheticLambda3 recomposer$$ExternalSyntheticLambda3 = new Recomposer$$ExternalSyntheticLambda3(i);
            recomposer$$ExternalSyntheticLambda3.f$0 = compositionImpl;
            recomposer$$ExternalSyntheticLambda3.f$1 = null;
            VarHandle.storeStoreFence();
            Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
            if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(recomposer$$ExternalSyntheticLambda0, recomposer$$ExternalSyntheticLambda3)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                try {
                    compositionImpl.composeContent(function2);
                    if (!z) {
                        SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime();
                    }
                    synchronized (this.stateLock) {
                        if (((State) this._state.getValue()).compareTo(State.ShuttingDown) > 0 && !knownCompositionsLocked().contains(compositionImpl)) {
                            this._knownCompositions.add(compositionImpl);
                            this._knownCompositionsCache = null;
                        }
                    }
                    try {
                        performInitialMovableContentInserts(compositionImpl);
                        try {
                            compositionImpl.applyChanges();
                            compositionImpl.applyLateChanges();
                            if (z) {
                                return;
                            }
                            SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime();
                        } catch (Throwable th) {
                            processCompositionError(th, null);
                        }
                    } catch (Throwable th2) {
                        processCompositionError(th2, compositionImpl);
                    }
                } finally {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                }
            } finally {
                applyAndCheck(mutableSnapshotTakeNestedMutableSnapshot);
            }
        } catch (Throwable th3) {
            processCompositionError(th3, compositionImpl);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final MutableScatterSet composeInitialPaused$runtime(CompositionImpl compositionImpl, LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, Function2 function2) {
        SnapshotThreadLocal snapshotThreadLocal = this.pausedScopes;
        try {
            LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda02 = compositionImpl.shouldPause;
            compositionImpl.shouldPause = layoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
            try {
                composeInitial$runtime(compositionImpl, function2);
                MutableScatterSet mutableScatterSet = (MutableScatterSet) snapshotThreadLocal.get();
                if (mutableScatterSet == null) {
                    mutableScatterSet = ScatterSetKt.EmptyScatterSet;
                }
                return mutableScatterSet;
            } finally {
                compositionImpl.shouldPause = layoutNodeSubcompositionsState$$ExternalSyntheticLambda02;
            }
        } finally {
            snapshotThreadLocal.set(null);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void deletedMovableContent$runtime(MovableContentStateReference movableContentStateReference) {
        CancellableContinuation cancellableContinuationDeriveStateLocked;
        synchronized (this.stateLock) {
            try {
                MultiValueMap.m332addimpl(this.movableContentRemoved, movableContentStateReference.content, movableContentStateReference);
                if (movableContentStateReference.nestedReferences != null) {
                    deletedMovableContent$lambda$95$recordNestedStatesOf(this, movableContentStateReference, movableContentStateReference);
                }
                cancellableContinuationDeriveStateLocked = deriveStateLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cancellableContinuationDeriveStateLocked != null) {
            ((CancellableContinuationImpl) cancellableContinuationDeriveStateLocked).resumeWith(Unit.INSTANCE);
        }
    }

    public final CancellableContinuation deriveStateLocked() {
        State state;
        MutableVector mutableVector = this.compositionInvalidations;
        StateFlowImpl stateFlowImpl = this._state;
        if (((State) stateFlowImpl.getValue()).compareTo(State.ShuttingDown) <= 0) {
            this._knownCompositions.clear();
            this._knownCompositionsCache = EmptyList.INSTANCE;
            this.snapshotInvalidations = new MutableScatterSet();
            mutableVector.clear();
            this.compositionsAwaitingApply.clear();
            this.movableContentAwaitingInsert.clear();
            this.failedCompositions = null;
            CancellableContinuationImpl cancellableContinuationImpl = this.workContinuation;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.cancel(null);
            }
            this.workContinuation = null;
            this.errorState = null;
            return null;
        }
        if (this.errorState != null) {
            state = State.Inactive;
        } else if (this.runnerJob == null) {
            this.snapshotInvalidations = new MutableScatterSet();
            mutableVector.clear();
            state = getHasBroadcastFrameClockAwaitersLocked() ? State.InactivePendingWork : State.Inactive;
        } else {
            state = (mutableVector.size == 0 && !this.snapshotInvalidations.isNotEmpty() && this.compositionsAwaitingApply.isEmpty() && this.movableContentAwaitingInsert.isEmpty() && !getHasBroadcastFrameClockAwaitersLocked() && !this.movableContentRemoved.isNotEmpty()) ? State.Idle : State.PendingWork;
        }
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, state);
        if (state != State.PendingWork) {
            return null;
        }
        CancellableContinuationImpl cancellableContinuationImpl2 = this.workContinuation;
        this.workContinuation = null;
        return cancellableContinuationImpl2;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final boolean getCollectingCallByInformation$runtime() {
        return ((Boolean) _hotReloadEnabled.get()).booleanValue();
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final boolean getCollectingParameterInformation$runtime() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final boolean getCollectingSourceInformation$runtime() {
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final long getCompositeKeyHashCode$runtime() {
        return 1000;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final Composition getComposition$runtime() {
        return null;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final CoroutineContext getEffectCoroutineContext() {
        return this.effectCoroutineContext;
    }

    public final boolean getHasBroadcastFrameClockAwaitersLocked() {
        return !this.frameClockPaused && (this.broadcastFrameClock.pendingAwaitersCountUnlocked.get() & 134217727) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean getHasSchedulingWork() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            androidx.collection.MutableScatterSet r1 = r2.snapshotInvalidations     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            androidx.compose.runtime.collection.MutableVector r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L1b
            int r1 = r1.size     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L12
            goto L1d
        L12:
            boolean r2 = r2.getHasBroadcastFrameClockAwaitersLocked()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L19
            goto L1d
        L19:
            r2 = 0
            goto L1e
        L1b:
            r2 = move-exception
            goto L20
        L1d:
            r2 = 1
        L1e:
            monitor-exit(r0)
            return r2
        L20:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.getHasSchedulingWork():boolean");
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void insertMovableContent$runtime(MovableContentStateReference movableContentStateReference) {
        CancellableContinuation cancellableContinuationDeriveStateLocked;
        synchronized (this.stateLock) {
            this.movableContentAwaitingInsert.add(movableContentStateReference);
            cancellableContinuationDeriveStateLocked = deriveStateLocked();
        }
        if (cancellableContinuationDeriveStateLocked != null) {
            ((CancellableContinuationImpl) cancellableContinuationDeriveStateLocked).resumeWith(Unit.INSTANCE);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void invalidate$runtime(CompositionImpl compositionImpl) {
        CancellableContinuation cancellableContinuationDeriveStateLocked;
        synchronized (this.stateLock) {
            if (this.compositionInvalidations.contains(compositionImpl)) {
                cancellableContinuationDeriveStateLocked = null;
            } else {
                this.compositionInvalidations.add(compositionImpl);
                cancellableContinuationDeriveStateLocked = deriveStateLocked();
            }
        }
        if (cancellableContinuationDeriveStateLocked != null) {
            ((CancellableContinuationImpl) cancellableContinuationDeriveStateLocked).resumeWith(Unit.INSTANCE);
        }
    }

    public final Object join(Continuation continuation) {
        Object objFirst = FlowKt.first(this._state, new AnonymousClass2(2, null), continuation);
        return objFirst == CoroutineSingletons.COROUTINE_SUSPENDED ? objFirst : Unit.INSTANCE;
    }

    public final List knownCompositionsLocked() {
        List list = this._knownCompositionsCache;
        if (list != null) {
            return list;
        }
        List list2 = this._knownCompositions;
        List arrayList = list2.isEmpty() ? EmptyList.INSTANCE : new ArrayList(list2);
        this._knownCompositionsCache = arrayList;
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    @Override // androidx.compose.runtime.CompositionContext
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void movableContentStateReleased$runtime(androidx.compose.runtime.MovableContentStateReference r18, androidx.compose.runtime.MovableContentState r19, androidx.compose.runtime.Applier r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.Object r3 = r0.stateLock
            monitor-enter(r3)
            androidx.collection.MutableScatterMap r4 = r0.movableContentStatesAvailable     // Catch: java.lang.Throwable -> L7b
            r4.set(r1, r2)     // Catch: java.lang.Throwable -> L7b
            androidx.collection.MutableScatterMap r4 = r0.movableContentNestedExtractionsPending     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r1 = r4.get(r1)     // Catch: java.lang.Throwable -> L7b
            if (r1 != 0) goto L19
            androidx.collection.MutableObjectList r1 = androidx.collection.ObjectListKt.EmptyObjectList     // Catch: java.lang.Throwable -> L7b
            goto L2c
        L19:
            boolean r4 = r1 instanceof androidx.collection.MutableObjectList     // Catch: java.lang.Throwable -> L7b
            if (r4 == 0) goto L20
            androidx.collection.ObjectList r1 = (androidx.collection.ObjectList) r1     // Catch: java.lang.Throwable -> L7b
            goto L2c
        L20:
            java.lang.Object[] r4 = androidx.collection.ObjectListKt.EmptyArray     // Catch: java.lang.Throwable -> L7b
            androidx.collection.MutableObjectList r4 = new androidx.collection.MutableObjectList     // Catch: java.lang.Throwable -> L7b
            r5 = 1
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L7b
            r4.add(r1)     // Catch: java.lang.Throwable -> L7b
            r1 = r4
        L2c:
            boolean r4 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L7b
            if (r4 == 0) goto L88
            r4 = r20
            androidx.collection.MutableScatterMap r1 = r2.extractNestedStates$runtime(r4, r1)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object[] r2 = r1.keys     // Catch: java.lang.Throwable -> L7b
            java.lang.Object[] r4 = r1.values     // Catch: java.lang.Throwable -> L7b
            long[] r1 = r1.metadata     // Catch: java.lang.Throwable -> L7b
            int r5 = r1.length     // Catch: java.lang.Throwable -> L7b
            int r5 = r5 + (-2)
            if (r5 < 0) goto L88
            r6 = 0
            r7 = r6
        L45:
            r8 = r1[r7]     // Catch: java.lang.Throwable -> L7b
            long r10 = ~r8     // Catch: java.lang.Throwable -> L7b
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L83
            int r10 = r7 - r5
            int r10 = ~r10     // Catch: java.lang.Throwable -> L7b
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L5f:
            if (r12 >= r10) goto L81
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L7d
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r2[r13]     // Catch: java.lang.Throwable -> L7b
            r13 = r4[r13]     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.MovableContentState r13 = (androidx.compose.runtime.MovableContentState) r13     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.MovableContentStateReference r14 = (androidx.compose.runtime.MovableContentStateReference) r14     // Catch: java.lang.Throwable -> L7b
            androidx.collection.MutableScatterMap r15 = r0.movableContentStatesAvailable     // Catch: java.lang.Throwable -> L7b
            r15.set(r14, r13)     // Catch: java.lang.Throwable -> L7b
            goto L7d
        L7b:
            r0 = move-exception
            goto L8a
        L7d:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L5f
        L81:
            if (r10 != r11) goto L88
        L83:
            if (r7 == r5) goto L88
            int r7 = r7 + 1
            goto L45
        L88:
            monitor-exit(r3)
            return
        L8a:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.movableContentStateReleased$runtime(androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState, androidx.compose.runtime.Applier):void");
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final MovableContentState movableContentStateResolve$runtime(MovableContentStateReference movableContentStateReference) {
        MovableContentState movableContentState;
        synchronized (this.stateLock) {
            movableContentState = (MovableContentState) this.movableContentStatesAvailable.remove(movableContentStateReference);
        }
        return movableContentState;
    }

    public final void performInitialMovableContentInserts(CompositionImpl compositionImpl) {
        synchronized (this.stateLock) {
            ArrayList arrayList = (ArrayList) this.movableContentAwaitingInsert;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((MovableContentStateReference) arrayList.get(i)).composition.equals(compositionImpl)) {
                    ArrayList arrayList2 = new ArrayList();
                    performInitialMovableContentInserts$fillToInsert(arrayList2, this, compositionImpl);
                    while (!arrayList2.isEmpty()) {
                        performInsertValues(arrayList2, null);
                        performInitialMovableContentInserts$fillToInsert(arrayList2, this, compositionImpl);
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0162, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0167, code lost:
    
        if (r4 >= r3) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0173, code lost:
    
        if (((kotlin.Pair) r10.get(r4)).getSecond() == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0175, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0178, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0186, code lost:
    
        if (r9 >= r4) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0188, code lost:
    
        r11 = (kotlin.Pair) r10.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0192, code lost:
    
        if (r11.getSecond() != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0194, code lost:
    
        r11 = (androidx.compose.runtime.MovableContentStateReference) r11.getFirst();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019d, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019e, code lost:
    
        if (r11 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a0, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a3, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a6, code lost:
    
        r4 = r16.stateLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a8, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a9, code lost:
    
        kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r3, r16.movableContentAwaitingInsert);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ae, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01af, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01bd, code lost:
    
        if (r9 >= r4) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01bf, code lost:
    
        r11 = r10.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ca, code lost:
    
        if (((kotlin.Pair) r11).getSecond() == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01cc, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01cf, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01d2, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List performInsertValues(java.util.List r17, androidx.collection.MutableScatterSet r18) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.performInsertValues(java.util.List, androidx.collection.MutableScatterSet):java.util.List");
    }

    public final CompositionImpl performRecompose(CompositionImpl compositionImpl, MutableScatterSet mutableScatterSet) {
        Set set;
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        if (!compositionImpl.composer.isComposing && !compositionImpl.isDisposed() && ((set = this.compositionsRemoved) == null || !set.contains(compositionImpl))) {
            int i = 0;
            Recomposer$$ExternalSyntheticLambda0 recomposer$$ExternalSyntheticLambda0 = new Recomposer$$ExternalSyntheticLambda0(i);
            recomposer$$ExternalSyntheticLambda0.f$0 = compositionImpl;
            VarHandle.storeStoreFence();
            Recomposer$$ExternalSyntheticLambda3 recomposer$$ExternalSyntheticLambda3 = new Recomposer$$ExternalSyntheticLambda3(i);
            recomposer$$ExternalSyntheticLambda3.f$0 = compositionImpl;
            recomposer$$ExternalSyntheticLambda3.f$1 = mutableScatterSet;
            VarHandle.storeStoreFence();
            Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
            if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(recomposer$$ExternalSyntheticLambda0, recomposer$$ExternalSyntheticLambda3)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                if (mutableScatterSet != null) {
                    try {
                        if (mutableScatterSet.isNotEmpty()) {
                            Recomposer$$ExternalSyntheticLambda5 recomposer$$ExternalSyntheticLambda5 = new Recomposer$$ExternalSyntheticLambda5();
                            recomposer$$ExternalSyntheticLambda5.f$0 = mutableScatterSet;
                            recomposer$$ExternalSyntheticLambda5.f$1 = compositionImpl;
                            VarHandle.storeStoreFence();
                            ComposerImpl composerImpl = compositionImpl.composer;
                            if (composerImpl.isComposing) {
                                ComposerKt.composeImmediateRuntimeError("Preparing a composition while composing is not supported");
                            }
                            composerImpl.isComposing = true;
                            try {
                                recomposer$$ExternalSyntheticLambda5.invoke();
                                composerImpl.isComposing = false;
                            } catch (Throwable th) {
                                composerImpl.isComposing = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        Snapshot.restoreCurrent(snapshotMakeCurrent);
                        throw th2;
                    }
                }
                boolean zRecompose = compositionImpl.recompose();
                Snapshot.restoreCurrent(snapshotMakeCurrent);
                if (zRecompose) {
                    return compositionImpl;
                }
            } finally {
                applyAndCheck(mutableSnapshotTakeNestedMutableSnapshot);
            }
        }
        return null;
    }

    public final void processCompositionError(Throwable th, CompositionImpl compositionImpl) throws Throwable {
        if (!((Boolean) _hotReloadEnabled.get()).booleanValue() || (th instanceof ComposeRuntimeError)) {
            synchronized (this.stateLock) {
                RecomposerErrorState recomposerErrorState = this.errorState;
                if (recomposerErrorState != null) {
                    throw recomposerErrorState.cause;
                }
                this.errorState = new RecomposerErrorState(th);
            }
            throw th;
        }
        synchronized (this.stateLock) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.compositionsAwaitingApply.clear();
                this.compositionInvalidations.clear();
                this.snapshotInvalidations = new MutableScatterSet();
                this.movableContentAwaitingInsert.clear();
                this.movableContentRemoved.clear();
                this.movableContentStatesAvailable.clear();
                this.errorState = new RecomposerErrorState(th);
                if (compositionImpl != null) {
                    recordFailedCompositionLocked(compositionImpl);
                }
                deriveStateLocked();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final MutableScatterSet recomposePaused$runtime(CompositionImpl compositionImpl, LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, MutableScatterSet mutableScatterSet) {
        SnapshotThreadLocal snapshotThreadLocal = this.pausedScopes;
        try {
            recordComposerModifications();
            compositionImpl.recordModificationsOf(ScatterSetWrapperKt.wrapIntoSet(mutableScatterSet));
            LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda02 = compositionImpl.shouldPause;
            compositionImpl.shouldPause = layoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
            try {
                CompositionImpl compositionImplPerformRecompose = performRecompose(compositionImpl, null);
                if (compositionImplPerformRecompose != null) {
                    performInitialMovableContentInserts(compositionImpl);
                    compositionImplPerformRecompose.applyChanges();
                    compositionImplPerformRecompose.applyLateChanges();
                }
                MutableScatterSet mutableScatterSet2 = (MutableScatterSet) snapshotThreadLocal.get();
                if (mutableScatterSet2 == null) {
                    mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
                }
                return mutableScatterSet2;
            } finally {
                compositionImpl.shouldPause = layoutNodeSubcompositionsState$$ExternalSyntheticLambda02;
            }
        } finally {
            snapshotThreadLocal.set(null);
        }
    }

    public final boolean recordComposerModifications() {
        EmptyList emptyList = EmptyList.INSTANCE;
        synchronized (this.stateLock) {
            boolean z = true;
            if (this.snapshotInvalidations.isEmpty()) {
                if (this.compositionInvalidations.size == 0 && !getHasBroadcastFrameClockAwaitersLocked() && !this.movableContentRemoved.isNotEmpty()) {
                    z = false;
                }
                return z;
            }
            List listKnownCompositionsLocked = knownCompositionsLocked();
            ScatterSetWrapper scatterSetWrapperWrapIntoSet = ScatterSetWrapperKt.wrapIntoSet(this.snapshotInvalidations);
            this.snapshotInvalidations = new MutableScatterSet();
            try {
                int size = listKnownCompositionsLocked.size();
                for (int i = 0; i < size; i++) {
                    ((CompositionImpl) listKnownCompositionsLocked.get(i)).recordModificationsOf(scatterSetWrapperWrapIntoSet);
                    if (((State) this._state.getValue()).compareTo(State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.stateLock) {
                    if (deriveStateLocked() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (this.compositionInvalidations.size == 0 && !getHasBroadcastFrameClockAwaitersLocked() && !this.movableContentRemoved.isNotEmpty()) {
                        z = false;
                    }
                }
                return z;
            } catch (Throwable th) {
                synchronized (this.stateLock) {
                    MutableScatterSet mutableScatterSet = this.snapshotInvalidations;
                    int i2 = mutableScatterSet._size;
                    Iterator it = scatterSetWrapperWrapIntoSet.iterator();
                    while (true) {
                        SequenceBuilderIterator sequenceBuilderIterator = (SequenceBuilderIterator) it;
                        if (!sequenceBuilderIterator.hasNext()) {
                            throw th;
                        }
                        mutableScatterSet.plusAssign(sequenceBuilderIterator.next());
                    }
                }
            }
        }
    }

    public final void recordFailedCompositionLocked(CompositionImpl compositionImpl) {
        List arrayList = this.failedCompositions;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.failedCompositions = arrayList;
        }
        if (!arrayList.contains(compositionImpl)) {
            arrayList.add(compositionImpl);
        }
        if (this._knownCompositions.remove(compositionImpl)) {
            this._knownCompositionsCache = null;
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void reportPausedScope$runtime(RecomposeScopeImpl recomposeScopeImpl) {
        SnapshotThreadLocal snapshotThreadLocal = this.pausedScopes;
        MutableScatterSet mutableScatterSet = (MutableScatterSet) snapshotThreadLocal.get();
        if (mutableScatterSet == null) {
            MutableScatterSet mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
            mutableScatterSet = new MutableScatterSet();
            snapshotThreadLocal.set(mutableScatterSet);
        }
        mutableScatterSet.add(recomposeScopeImpl);
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void reportRemovedComposition$runtime(CompositionImpl compositionImpl) {
        synchronized (this.stateLock) {
            try {
                Set linkedHashSet = this.compositionsRemoved;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.compositionsRemoved = linkedHashSet;
                }
                linkedHashSet.add(compositionImpl);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object runRecomposeAndApplyChanges(Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.broadcastFrameClock, new Recomposer$recompositionRunner$2(this, new C05382(null), MonotonicFrameClockKt.getMonotonicFrameClock(continuation.getContext()), null), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objWithContext != coroutineSingletons) {
            objWithContext = unit;
        }
        return objWithContext == coroutineSingletons ? objWithContext : unit;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void unregisterComposition$runtime(CompositionImpl compositionImpl) {
        synchronized (this.stateLock) {
            if (this._knownCompositions.remove(compositionImpl)) {
                this._knownCompositionsCache = null;
            }
            this.compositionInvalidations.remove(compositionImpl);
            this.compositionsAwaitingApply.remove(compositionImpl);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void recordInspectionTable$runtime(Set set) {
    }
}
