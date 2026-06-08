package androidx.compose.runtime;

import android.os.Trace;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.MutableSetWrapper;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.FixupList;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CompositionImpl implements RecomposeScopeOwner, Composition {
    public final MutableSetWrapper abandonSet;
    public final AbstractApplier applier;
    public final ChangeList changes;
    public final ComposerImpl composer;
    public final MutableScatterSet conditionallyInvalidatedScopes;
    public final MutableScatterMap derivedStates;
    public final MutableScatterSet invalidatedScopes;
    public CompositionImpl invalidationDelegate;
    public int invalidationDelegateGroup;
    public MutableScatterMap invalidations;
    public final ChangeList lateChanges;
    public final MutableScatterMap observations;
    public final MutableScatterMap observationsProcessed;
    public final CompositionObserverHolder observerHolder;
    public final CompositionContext parent;
    public boolean pendingInvalidScopes;
    public PausedCompositionImpl pendingPausedComposition;
    public final RememberEventDispatcher rememberManager;
    public LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 shouldPause;
    public final SlotTable slotTable;
    public int state;
    public final AtomicReference pendingModifications = new AtomicReference(null);
    public final Object lock = new Object();

    public CompositionImpl(CompositionContext compositionContext, AbstractApplier abstractApplier) {
        this.parent = compositionContext;
        this.applier = abstractApplier;
        MutableScatterSet mutableScatterSet = new MutableScatterSet();
        MutableSetWrapper mutableSetWrapper = new MutableSetWrapper();
        mutableSetWrapper.parent$1 = mutableScatterSet;
        mutableSetWrapper.parent = mutableScatterSet;
        VarHandle.storeStoreFence();
        this.abandonSet = mutableSetWrapper;
        SlotTable slotTable = new SlotTable();
        if (compositionContext.getCollectingCallByInformation$runtime()) {
            slotTable.calledByMap = new MutableIntObjectMap((Object) null);
        }
        if (compositionContext.getCollectingSourceInformation$runtime()) {
            slotTable.collectSourceInformation();
        }
        this.slotTable = slotTable;
        this.observations = ScopeMap.m337constructorimpl$default();
        this.invalidatedScopes = new MutableScatterSet();
        this.conditionallyInvalidatedScopes = new MutableScatterSet();
        this.derivedStates = ScopeMap.m337constructorimpl$default();
        ChangeList changeList = new ChangeList();
        this.changes = changeList;
        ChangeList changeList2 = new ChangeList();
        this.lateChanges = changeList2;
        this.observationsProcessed = ScopeMap.m337constructorimpl$default();
        this.invalidations = ScopeMap.m337constructorimpl$default();
        CompositionObserverHolder compositionObserverHolder = new CompositionObserverHolder();
        compositionObserverHolder.parent = compositionContext;
        VarHandle.storeStoreFence();
        this.observerHolder = compositionObserverHolder;
        this.rememberManager = new RememberEventDispatcher();
        ComposerImpl composerImpl = new ComposerImpl();
        composerImpl.applier = abstractApplier;
        composerImpl.parentContext = compositionContext;
        composerImpl.slotTable = slotTable;
        composerImpl.abandonSet = mutableSetWrapper;
        composerImpl.changes = changeList;
        composerImpl.lateChanges = changeList2;
        composerImpl.observerHolder = compositionObserverHolder;
        composerImpl.composition = this;
        composerImpl.pendingStack = new ArrayList();
        composerImpl.parentStateStack = new IntStack();
        composerImpl.invalidations = new ArrayList();
        composerImpl.entersStack = new IntStack();
        composerImpl.rootProvider = PersistentCompositionLocalHashMap.Empty;
        composerImpl.providersInvalidStack = new IntStack();
        composerImpl.reusingGroup = -1;
        composerImpl.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation$runtime() || compositionContext.getCollectingCallByInformation$runtime();
        ComposerImpl$derivedStateObserver$1 composerImpl$derivedStateObserver$1 = new ComposerImpl$derivedStateObserver$1();
        composerImpl$derivedStateObserver$1.this$0 = composerImpl;
        VarHandle.storeStoreFence();
        composerImpl.derivedStateObserver = composerImpl$derivedStateObserver$1;
        composerImpl.invalidateStack = new ArrayList();
        SlotReader slotReaderOpenReader = slotTable.openReader();
        slotReaderOpenReader.close();
        composerImpl.reader = slotReaderOpenReader;
        SlotTable slotTable2 = new SlotTable();
        if (compositionContext.getCollectingSourceInformation$runtime()) {
            slotTable2.collectSourceInformation();
        }
        if (compositionContext.getCollectingCallByInformation$runtime()) {
            slotTable2.calledByMap = new MutableIntObjectMap((Object) null);
        }
        composerImpl.insertTable = slotTable2;
        SlotWriter slotWriterOpenWriter = slotTable2.openWriter();
        slotWriterOpenWriter.close(true);
        composerImpl.writer = slotWriterOpenWriter;
        ComposerChangeListWriter composerChangeListWriter = new ComposerChangeListWriter();
        composerChangeListWriter.composer = composerImpl;
        composerChangeListWriter.changeList = changeList;
        composerChangeListWriter.startedGroups = new IntStack();
        composerChangeListWriter.implicitRootStart = true;
        composerChangeListWriter.pendingDownNodes = new ArrayList();
        composerChangeListWriter.removeFrom = -1;
        composerChangeListWriter.moveFrom = -1;
        composerChangeListWriter.moveTo = -1;
        VarHandle.storeStoreFence();
        composerImpl.changeListWriter = composerChangeListWriter;
        SlotReader slotReaderOpenReader2 = composerImpl.insertTable.openReader();
        try {
            Anchor anchor = slotReaderOpenReader2.anchor(0);
            slotReaderOpenReader2.close();
            composerImpl.insertAnchor = anchor;
            composerImpl.insertFixups = new FixupList();
            CompositionErrorContextImpl compositionErrorContextImpl = new CompositionErrorContextImpl();
            compositionErrorContextImpl.composer = composerImpl;
            VarHandle.storeStoreFence();
            composerImpl.errorContext = compositionErrorContextImpl;
            CoroutineContext effectCoroutineContext = compositionContext.getEffectCoroutineContext();
            CoroutineContext errorContext$runtime = composerImpl.getErrorContext$runtime();
            composerImpl.applyCoroutineContext = effectCoroutineContext.plus(errorContext$runtime == null ? EmptyCoroutineContext.INSTANCE : errorContext$runtime);
            VarHandle.storeStoreFence();
            compositionContext.registerComposer$runtime(composerImpl);
            this.composer = composerImpl;
            ComposableLambda composableLambda = ComposableSingletons$CompositionKt.lambda$954879418;
        } catch (Throwable th) {
            slotReaderOpenReader2.close();
            throw th;
        }
    }

    public final void abandonChanges() {
        this.pendingModifications.set(null);
        this.changes.operations.clear();
        this.lateChanges.operations.clear();
        MutableSetWrapper mutableSetWrapper = this.abandonSet;
        if (mutableSetWrapper.parent$1.isEmpty()) {
            return;
        }
        RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
        try {
            rememberEventDispatcher.prepare(mutableSetWrapper, this.composer.getErrorContext$runtime());
            rememberEventDispatcher.dispatchAbandons();
        } finally {
            rememberEventDispatcher.clear();
        }
    }

    public final void addPendingInvalidationsLocked(Object obj, boolean z) {
        MutableScatterSet mutableScatterSet = this.invalidatedScopes;
        MutableScatterSet mutableScatterSet2 = this.conditionallyInvalidatedScopes;
        MutableScatterMap mutableScatterMap = this.observationsProcessed;
        Object obj2 = this.observations.get(obj);
        if (obj2 == null) {
            return;
        }
        if (!(obj2 instanceof MutableScatterSet)) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj2;
            if (ScopeMap.m338removeimpl(mutableScatterMap, obj, recomposeScopeImpl) || recomposeScopeImpl.invalidateForResult(obj) == InvalidationResult.IGNORED) {
                return;
            }
            if (recomposeScopeImpl.trackedDependencies == null || z) {
                mutableScatterSet.add(recomposeScopeImpl);
                return;
            } else {
                mutableScatterSet2.add(recomposeScopeImpl);
                return;
            }
        }
        MutableScatterSet mutableScatterSet3 = (MutableScatterSet) obj2;
        Object[] objArr = mutableScatterSet3.elements;
        long[] jArr = mutableScatterSet3.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objArr[(i << 3) + i3];
                        if (!ScopeMap.m338removeimpl(mutableScatterMap, obj, recomposeScopeImpl2) && recomposeScopeImpl2.invalidateForResult(obj) != InvalidationResult.IGNORED) {
                            if (recomposeScopeImpl2.trackedDependencies == null || z) {
                                mutableScatterSet.add(recomposeScopeImpl2);
                            } else {
                                mutableScatterSet2.add(recomposeScopeImpl2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void applyChanges() {
        synchronized (this.lock) {
            try {
                applyChangesInLocked(this.changes);
                drainPendingModificationsLocked();
            } catch (Throwable th) {
                try {
                    if (!this.abandonSet.parent$1.isEmpty()) {
                        RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                        try {
                            rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                            rememberEventDispatcher.dispatchAbandons();
                            rememberEventDispatcher.clear();
                        } catch (Throwable th2) {
                            rememberEventDispatcher.clear();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    abandonChanges();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01cb A[Catch: all -> 0x01d3, TryCatch #4 {all -> 0x01d3, blocks: (B:122:0x01c3, B:124:0x01cb, B:126:0x01cf), top: B:141:0x01c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyChangesInLocked(androidx.compose.runtime.changelist.ChangeList r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.applyChangesInLocked(androidx.compose.runtime.changelist.ChangeList):void");
    }

    public final void applyLateChanges() {
        synchronized (this.lock) {
            try {
                if (this.lateChanges.operations.isNotEmpty()) {
                    applyChangesInLocked(this.lateChanges);
                }
            } catch (Throwable th) {
                try {
                    if (!this.abandonSet.parent$1.isEmpty()) {
                        RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                        try {
                            rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                            rememberEventDispatcher.dispatchAbandons();
                            rememberEventDispatcher.clear();
                        } catch (Throwable th2) {
                            rememberEventDispatcher.clear();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public final void changesApplied() {
        RememberEventDispatcher rememberEventDispatcher;
        synchronized (this.lock) {
            try {
                this.composer.providerUpdates = null;
                if (!this.abandonSet.parent$1.isEmpty()) {
                    rememberEventDispatcher = this.rememberManager;
                    try {
                        rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                        rememberEventDispatcher.dispatchAbandons();
                        rememberEventDispatcher.clear();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.abandonSet.parent$1.isEmpty()) {
                        rememberEventDispatcher = this.rememberManager;
                        try {
                            rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                            rememberEventDispatcher.dispatchAbandons();
                            rememberEventDispatcher.clear();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    abandonChanges();
                    throw th2;
                }
            }
        }
    }

    public final void checkState() {
        int i = this.state;
        if (i != 0) {
            PreconditionsKt.throwIllegalStateException(i != 1 ? i != 2 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed.");
        }
        if (this.pendingPausedComposition == null) {
            return;
        }
        PreconditionsKt.throwIllegalStateException("A pausable composition is in progress");
    }

    public final void cleanUpDerivedStateObservations() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        char c2;
        long j5;
        int i;
        boolean zIsEmpty;
        long[] jArr3;
        long j6;
        MutableScatterSet mutableScatterSet = this.conditionallyInvalidatedScopes;
        MutableScatterMap mutableScatterMap = this.observations;
        MutableScatterMap mutableScatterMap2 = this.derivedStates;
        long[] jArr4 = mutableScatterMap2.metadata;
        int length = jArr4.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j2 = 128;
            while (true) {
                long j8 = jArr4[i3];
                j3 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            int i6 = (i3 << 3) + i5;
                            j5 = j7;
                            Object obj = mutableScatterMap2.keys[i6];
                            Object obj2 = mutableScatterMap2.values[i6];
                            if (obj2 instanceof MutableScatterSet) {
                                MutableScatterSet mutableScatterSet2 = (MutableScatterSet) obj2;
                                Object[] objArr = mutableScatterSet2.elements;
                                long[] jArr5 = mutableScatterSet2.metadata;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j4 = j8;
                                    int i7 = i2;
                                    int i8 = 0;
                                    while (true) {
                                        long j9 = jArr5[i8];
                                        Object[] objArr2 = objArr;
                                        long[] jArr6 = jArr5;
                                        if ((((~j9) << c2) & j9 & j5) != j5) {
                                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                if ((j9 & 255) < 128) {
                                                    jArr3 = jArr4;
                                                    int i11 = (i8 << 3) + i10;
                                                    j6 = j9;
                                                    if (!mutableScatterMap.containsKey((DerivedSnapshotState) objArr2[i11])) {
                                                        mutableScatterSet2.removeElementAt(i11);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    j6 = j9;
                                                }
                                                j9 = j6 >> i7;
                                                i10++;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            if (i9 != i7) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                        }
                                        if (i8 == length2) {
                                            break;
                                        }
                                        i8++;
                                        objArr = objArr2;
                                        jArr5 = jArr6;
                                        jArr4 = jArr2;
                                        i7 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j4 = j8;
                                }
                                zIsEmpty = mutableScatterSet2.isEmpty();
                            } else {
                                jArr2 = jArr4;
                                j4 = j8;
                                zIsEmpty = !mutableScatterMap.containsKey((DerivedSnapshotState) obj2);
                            }
                            if (zIsEmpty) {
                                mutableScatterMap2.removeValueAt(i6);
                            }
                            i = 8;
                        } else {
                            jArr2 = jArr4;
                            j4 = j8;
                            c2 = c3;
                            j5 = j7;
                            i = i2;
                        }
                        j8 = j4 >> i;
                        i5++;
                        c3 = c2;
                        i2 = i;
                        j7 = j5;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c = c3;
                    j = j7;
                    if (i4 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c = c3;
                    j = j7;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                c3 = c;
                j7 = j;
                jArr4 = jArr;
                i2 = 8;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        if (!mutableScatterSet.isNotEmpty()) {
            return;
        }
        Object[] objArr3 = mutableScatterSet.elements;
        long[] jArr7 = mutableScatterSet.metadata;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j10 = jArr7[i12];
            if ((((~j10) << c) & j10 & j) != j) {
                int i13 = 8 - ((~(i12 - length3)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((j10 & j3) < j2) {
                        int i15 = (i12 << 3) + i14;
                        if (!(((RecomposeScopeImpl) objArr3[i15]).trackedDependencies != null)) {
                            mutableScatterSet.removeElementAt(i15);
                        }
                    }
                    j10 >>= 8;
                }
                if (i13 != 8) {
                    return;
                }
            }
            if (i12 == length3) {
                return;
            } else {
                i12++;
            }
        }
    }

    public final void composeContent(Function2 function2) {
        try {
            synchronized (this.lock) {
                drainPendingModificationsForCompositionLocked();
                MutableScatterMap mutableScatterMap = this.invalidations;
                this.invalidations = ScopeMap.m337constructorimpl$default();
                try {
                    ComposerImpl composerImpl = this.composer;
                    LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0 = this.shouldPause;
                    if (!composerImpl.changes.operations.isEmpty()) {
                        ComposerKt.composeImmediateRuntimeError("Expected applyChanges() to have been called");
                    }
                    composerImpl.shouldPauseCallback = layoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
                    try {
                        composerImpl.m321doComposeaFTiNEg(mutableScatterMap, function2);
                    } finally {
                        composerImpl.shouldPauseCallback = null;
                    }
                } catch (Throwable th) {
                    this.invalidations = mutableScatterMap;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.abandonSet.parent$1.isEmpty()) {
                    RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                    try {
                        rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                        rememberEventDispatcher.dispatchAbandons();
                        rememberEventDispatcher.clear();
                    } catch (Throwable th3) {
                        rememberEventDispatcher.clear();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                abandonChanges();
                throw th4;
            }
        }
    }

    public final void deactivate() {
        synchronized (this.lock) {
            try {
                if (this.pendingPausedComposition != null) {
                    PreconditionsKt.throwIllegalStateException("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.slotTable.groupsSize > 0;
                if (z || !this.abandonSet.parent$1.isEmpty()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                        try {
                            rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                            if (z) {
                                SlotWriter slotWriterOpenWriter = this.slotTable.openWriter();
                                try {
                                    RememberEventDispatcher rememberEventDispatcher2 = this.rememberManager;
                                    EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
                                    int i = slotWriterOpenWriter.currentGroup;
                                    ComposerKt$$ExternalSyntheticLambda2 composerKt$$ExternalSyntheticLambda2 = new ComposerKt$$ExternalSyntheticLambda2();
                                    composerKt$$ExternalSyntheticLambda2.f$0 = rememberEventDispatcher2;
                                    composerKt$$ExternalSyntheticLambda2.f$1 = slotWriterOpenWriter;
                                    VarHandle.storeStoreFence();
                                    slotWriterOpenWriter.forAllDataInRememberOrder(i, composerKt$$ExternalSyntheticLambda2);
                                    slotWriterOpenWriter.close(true);
                                    this.applier.onEndChanges();
                                    rememberEventDispatcher.dispatchRememberObservers();
                                } catch (Throwable th) {
                                    slotWriterOpenWriter.close(false);
                                    throw th;
                                }
                            }
                            rememberEventDispatcher.dispatchAbandons();
                            rememberEventDispatcher.clear();
                        } catch (Throwable th2) {
                            rememberEventDispatcher.clear();
                            throw th2;
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
                this.observations.clear();
                this.derivedStates.clear();
                this.invalidations.clear();
                this.changes.operations.clear();
                this.lateChanges.operations.clear();
                ComposerImpl composerImpl = this.composer;
                composerImpl.invalidateStack.clear();
                composerImpl.invalidations.clear();
                composerImpl.changes.operations.clear();
                composerImpl.providerUpdates = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void dispose() {
        synchronized (this.lock) {
            try {
                if (this.composer.isComposing) {
                    PreconditionsKt.throwIllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.state != 2) {
                    this.state = 2;
                    ComposableLambda composableLambda = ComposableSingletons$CompositionKt.lambda$954879418;
                    ChangeList changeList = this.composer.deferredChanges;
                    if (changeList != null) {
                        applyChangesInLocked(changeList);
                    }
                    boolean z = this.slotTable.groupsSize > 0;
                    if (z || !this.abandonSet.parent$1.isEmpty()) {
                        RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                        try {
                            rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                            if (z) {
                                SlotWriter slotWriterOpenWriter = this.slotTable.openWriter();
                                try {
                                    ComposerKt.removeCurrentGroup(slotWriterOpenWriter, this.rememberManager);
                                    slotWriterOpenWriter.close(true);
                                    this.applier.clear();
                                    this.applier.onEndChanges();
                                    rememberEventDispatcher.dispatchRememberObservers();
                                } catch (Throwable th) {
                                    slotWriterOpenWriter.close(false);
                                    throw th;
                                }
                            }
                            rememberEventDispatcher.dispatchAbandons();
                            rememberEventDispatcher.clear();
                        } catch (Throwable th2) {
                            rememberEventDispatcher.clear();
                            throw th2;
                        }
                    }
                    ComposerImpl composerImpl = this.composer;
                    composerImpl.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        composerImpl.parentContext.unregisterComposer$runtime(composerImpl);
                        composerImpl.invalidateStack.clear();
                        composerImpl.invalidations.clear();
                        composerImpl.changes.operations.clear();
                        composerImpl.providerUpdates = null;
                        composerImpl.applier.clear();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.parent.unregisterComposition$runtime(this);
    }

    public final void drainPendingModificationsForCompositionLocked() {
        AtomicReference atomicReference = this.pendingModifications;
        Object obj = CompositionKt.PendingApplyNoModifications;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                ComposerKt.composeRuntimeError("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                addPendingInvalidationsLocked((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ComposerKt.composeRuntimeError("corrupt pendingModifications drain: " + this.pendingModifications);
                throw new KotlinNothingValueException();
            }
            for (Set set : (Set[]) andSet) {
                addPendingInvalidationsLocked(set, true);
            }
        }
    }

    public final void drainPendingModificationsLocked() {
        Object andSet = this.pendingModifications.getAndSet(null);
        if (Intrinsics.areEqual(andSet, CompositionKt.PendingApplyNoModifications)) {
            return;
        }
        if (andSet instanceof Set) {
            addPendingInvalidationsLocked((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                addPendingInvalidationsLocked(set, false);
            }
            return;
        }
        if (andSet == null) {
            ComposerKt.composeRuntimeError("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        ComposerKt.composeRuntimeError("corrupt pendingModifications drain: " + this.pendingModifications);
        throw new KotlinNothingValueException();
    }

    public final void drainPendingModificationsOutOfBandLocked() {
        Object andSet = this.pendingModifications.getAndSet(EmptySet.INSTANCE);
        if (Intrinsics.areEqual(andSet, CompositionKt.PendingApplyNoModifications) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            addPendingInvalidationsLocked((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            ComposerKt.composeRuntimeError("corrupt pendingModifications drain: " + this.pendingModifications);
            throw new KotlinNothingValueException();
        }
        for (Set set : (Set[]) andSet) {
            addPendingInvalidationsLocked(set, false);
        }
    }

    public final void insertMovableContent(List list) {
        MutableSetWrapper mutableSetWrapper = this.abandonSet;
        ComposerImpl composerImpl = this.composer;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (!((MovableContentStateReference) ((Pair) list.get(i)).getFirst()).composition.equals(this)) {
                    ComposerKt.composeImmediateRuntimeError("Check failed");
                    break;
                }
                i++;
            }
        }
        try {
            composerImpl.getClass();
            try {
                composerImpl.insertMovableContentGuarded(list);
                composerImpl.cleanUpCompose();
            } catch (Throwable th) {
                composerImpl.abortRoot();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!mutableSetWrapper.parent$1.isEmpty()) {
                    RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                    try {
                        rememberEventDispatcher.prepare(mutableSetWrapper, composerImpl.getErrorContext$runtime());
                        rememberEventDispatcher.dispatchAbandons();
                        rememberEventDispatcher.clear();
                    } catch (Throwable th3) {
                        rememberEventDispatcher.clear();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                abandonChanges();
                throw th4;
            }
        }
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final InvalidationResult invalidate(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        CompositionImpl compositionImpl;
        int i = recomposeScopeImpl.flags;
        if ((i & 2) != 0) {
            recomposeScopeImpl.flags = i | 4;
        }
        Anchor anchor = recomposeScopeImpl.anchor;
        if (anchor == null || !anchor.getValid()) {
            return InvalidationResult.IGNORED;
        }
        if (this.slotTable.ownsAnchor(anchor)) {
            if (recomposeScopeImpl.block == null) {
                return InvalidationResult.IGNORED;
            }
            InvalidationResult invalidationResultInvalidateChecked = invalidateChecked(recomposeScopeImpl, anchor, obj);
            if (invalidationResultInvalidateChecked != InvalidationResult.IGNORED) {
                this.observerHolder.current();
            }
            return invalidationResultInvalidateChecked;
        }
        synchronized (this.lock) {
            compositionImpl = this.invalidationDelegate;
        }
        if (compositionImpl != null) {
            ComposerImpl composerImpl = compositionImpl.composer;
            if (composerImpl.isComposing && composerImpl.tryImminentInvalidation$runtime(recomposeScopeImpl, obj)) {
                return InvalidationResult.IMMINENT;
            }
        }
        return InvalidationResult.IGNORED;
    }

    public final void invalidateAll() {
        RecomposeScopeOwner recomposeScopeOwner;
        synchronized (this.lock) {
            try {
                for (Object obj : this.slotTable.slots) {
                    RecomposeScopeImpl recomposeScopeImpl = obj instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) obj : null;
                    if (recomposeScopeImpl != null && (recomposeScopeOwner = recomposeScopeImpl.owner) != null) {
                        recomposeScopeOwner.invalidate(recomposeScopeImpl, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3 A[Catch: all -> 0x0040, EDGE_INSN: B:80:0x00d3->B:65:0x00d3 BREAK  A[LOOP:0: B:47:0x008a->B:61:0x00cb], EDGE_INSN: B:81:0x00d3->B:65:0x00d3 BREAK  A[LOOP:0: B:47:0x008a->B:61:0x00cb], TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0045, B:27:0x004b, B:32:0x0056, B:36:0x005c, B:37:0x0065, B:39:0x0069, B:40:0x0072, B:42:0x007a, B:44:0x007e, B:47:0x008a, B:49:0x009a, B:51:0x00a6, B:53:0x00b0, B:57:0x00bf, B:61:0x00cb, B:62:0x00ce, B:65:0x00d3), top: B:78:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.InvalidationResult invalidateChecked(androidx.compose.runtime.RecomposeScopeImpl r21, androidx.compose.runtime.Anchor r22, java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.invalidateChecked(androidx.compose.runtime.RecomposeScopeImpl, androidx.compose.runtime.Anchor, java.lang.Object):androidx.compose.runtime.InvalidationResult");
    }

    public final void invalidateScopeOfLocked(Object obj) {
        MutableScatterMap mutableScatterMap = this.observationsProcessed;
        Object obj2 = this.observations.get(obj);
        if (obj2 == null) {
            return;
        }
        if (!(obj2 instanceof MutableScatterSet)) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj2;
            if (recomposeScopeImpl.invalidateForResult(obj) == InvalidationResult.IMMINENT) {
                ScopeMap.m336addimpl(mutableScatterMap, obj, recomposeScopeImpl);
                return;
            }
            return;
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objArr[(i << 3) + i3];
                        if (recomposeScopeImpl2.invalidateForResult(obj) == InvalidationResult.IMMINENT) {
                            ScopeMap.m336addimpl(mutableScatterMap, obj, recomposeScopeImpl2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean isDisposed() {
        return this.state == 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean observesAnyOf(java.util.Set r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            androidx.collection.MutableScatterMap r2 = r0.derivedStates
            androidx.collection.MutableScatterMap r0 = r0.observations
            boolean r3 = r1 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L5e
            androidx.compose.runtime.collection.ScatterSetWrapper r1 = (androidx.compose.runtime.collection.ScatterSetWrapper) r1
            androidx.collection.MutableScatterSet r1 = r1.set
            java.lang.Object[] r3 = r1.elements
            long[] r1 = r1.metadata
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L7b
            r7 = r4
        L1c:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L36:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            boolean r14 = r0.containsKey(r13)
            if (r14 != 0) goto L52
            boolean r13 = r2.containsKey(r13)
            if (r13 == 0) goto L53
        L52:
            return r5
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L36
        L57:
            if (r10 != r11) goto L7b
        L59:
            if (r7 == r6) goto L7b
            int r7 = r7 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L7b
            java.lang.Object r3 = r1.next()
            boolean r6 = r0.containsKey(r3)
            if (r6 != 0) goto L7a
            boolean r3 = r2.containsKey(r3)
            if (r3 == 0) goto L64
        L7a:
            return r5
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.observesAnyOf(java.util.Set):boolean");
    }

    public final boolean recompose() {
        synchronized (this.lock) {
            PausedCompositionImpl pausedCompositionImpl = this.pendingPausedComposition;
            boolean zIsNotEmpty = false;
            if (pausedCompositionImpl != null && pausedCompositionImpl.state.get() != PausedCompositionState.Recomposing) {
                pausedCompositionImpl.markIncomplete$runtime();
                return false;
            }
            drainPendingModificationsForCompositionLocked();
            try {
                MutableScatterMap mutableScatterMap = this.invalidations;
                this.invalidations = ScopeMap.m337constructorimpl$default();
                try {
                    ComposerImpl composerImpl = this.composer;
                    LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0 = this.shouldPause;
                    Operations operations = composerImpl.changes.operations;
                    if (!operations.isEmpty()) {
                        ComposerKt.composeImmediateRuntimeError("Expected applyChanges() to have been called");
                    }
                    if (mutableScatterMap._size > 0 || !composerImpl.invalidations.isEmpty()) {
                        composerImpl.shouldPauseCallback = layoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
                        try {
                            composerImpl.m321doComposeaFTiNEg(mutableScatterMap, null);
                            composerImpl.shouldPauseCallback = null;
                            zIsNotEmpty = operations.isNotEmpty();
                        } catch (Throwable th) {
                            composerImpl.shouldPauseCallback = null;
                            throw th;
                        }
                    }
                    if (!zIsNotEmpty) {
                        drainPendingModificationsLocked();
                    }
                    return zIsNotEmpty;
                } catch (Throwable th2) {
                    this.invalidations = mutableScatterMap;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.abandonSet.parent$1.isEmpty()) {
                        RememberEventDispatcher rememberEventDispatcher = this.rememberManager;
                        try {
                            rememberEventDispatcher.prepare(this.abandonSet, this.composer.getErrorContext$runtime());
                            rememberEventDispatcher.dispatchAbandons();
                            rememberEventDispatcher.clear();
                        } catch (Throwable th4) {
                            rememberEventDispatcher.clear();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    abandonChanges();
                    throw th5;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void recomposeScopeReleased() {
        this.pendingInvalidScopes = true;
        this.observerHolder.current();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void recordModificationsOf(ScatterSetWrapper scatterSetWrapper) {
        Object obj;
        Object obj2;
        do {
            obj = this.pendingModifications.get();
            if (obj == null || obj.equals(CompositionKt.PendingApplyNoModifications)) {
                obj2 = scatterSetWrapper;
            } else if (obj instanceof Set) {
                obj2 = new Set[]{obj, scatterSetWrapper};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.pendingModifications).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = scatterSetWrapper;
                obj2 = objArrCopyOf;
            }
        } while (!this.pendingModifications.compareAndSet(obj, obj2));
        if (obj == null) {
            synchronized (this.lock) {
                drainPendingModificationsLocked();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // androidx.compose.runtime.RecomposeScopeOwner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recordReadOf(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.recordReadOf(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void recordWriteOf(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.lock
            monitor-enter(r0)
            r14.invalidateScopeOfLocked(r15)     // Catch: java.lang.Throwable -> L4f
            androidx.collection.MutableScatterMap r1 = r14.derivedStates     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r1.get(r15)     // Catch: java.lang.Throwable -> L4f
            if (r15 == 0) goto L61
            boolean r1 = r15 instanceof androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L5c
            androidx.collection.MutableScatterSet r15 = (androidx.collection.MutableScatterSet) r15     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r1 = r15.elements     // Catch: java.lang.Throwable -> L4f
            long[] r15 = r15.metadata     // Catch: java.lang.Throwable -> L4f
            int r2 = r15.length     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + (-2)
            if (r2 < 0) goto L61
            r3 = 0
            r4 = r3
        L1f:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L4f
            long r7 = ~r5     // Catch: java.lang.Throwable -> L4f
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L4f
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L4f
            androidx.compose.runtime.DerivedSnapshotState r10 = (androidx.compose.runtime.DerivedSnapshotState) r10     // Catch: java.lang.Throwable -> L4f
            r14.invalidateScopeOfLocked(r10)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r14 = move-exception
            goto L63
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L55:
            if (r7 != r8) goto L61
        L57:
            if (r4 == r2) goto L61
            int r4 = r4 + 1
            goto L1f
        L5c:
            androidx.compose.runtime.DerivedSnapshotState r15 = (androidx.compose.runtime.DerivedSnapshotState) r15     // Catch: java.lang.Throwable -> L4f
            r14.invalidateScopeOfLocked(r15)     // Catch: java.lang.Throwable -> L4f
        L61:
            monitor-exit(r0)
            return
        L63:
            monitor-exit(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.recordWriteOf(java.lang.Object):void");
    }

    @Override // androidx.compose.runtime.Composition
    public final void setContent(Function2 function2) {
        checkState();
        this.parent.composeInitial$runtime(this, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0177 A[EDGE_INSN: B:73:0x0177->B:226:0x0116 BREAK  A[LOOP:13: B:63:0x0145->B:74:0x0179]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addPendingInvalidationsLocked(java.util.Set r34, boolean r35) {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.addPendingInvalidationsLocked(java.util.Set, boolean):void");
    }
}
