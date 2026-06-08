package androidx.compose.runtime.snapshots;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.Thread_jvmKt;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateObserver {
    public final SnapshotStateObserver$$ExternalSyntheticLambda0 applyObserver;
    public Snapshot$Companion$$ExternalSyntheticLambda0 applyUnsubscribe;
    public ObservedScopeMap currentMap;
    public long currentMapThreadId;
    public final MutableVector observedScopeMaps;
    public final Object observedScopeMapsLock;
    public final Function1 onChangedExecutor;
    public final AtomicReference pendingChanges = new AtomicReference(null);
    public final SnapshotStateObserver$$ExternalSyntheticLambda1 readObserver;
    public boolean sendingNotifications;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ObservedScopeMap {
        public Object currentScope;
        public MutableObjectIntMap currentScopeReads;
        public int currentToken;
        public MutableScatterMap dependencyToDerivedStates;
        public int deriveStateScopeCount;
        public SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 derivedStateObserver;
        public MutableScatterSet invalidated;
        public Function1 onChanged;
        public HashMap recordedDerivedStateValues;
        public MutableScatterMap scopeToValues;
        public MutableVector statesToReread;
        public MutableScatterMap valueToScopes;

        public final void observe(Object obj, SnapshotStateObserver$$ExternalSyntheticLambda1 snapshotStateObserver$$ExternalSyntheticLambda1, Function0 function0) {
            boolean z;
            int i;
            int i2;
            Object obj2 = this.currentScope;
            MutableObjectIntMap mutableObjectIntMap = this.currentScopeReads;
            int i3 = this.currentToken;
            this.currentScope = obj;
            this.currentScopeReads = (MutableObjectIntMap) this.scopeToValues.get(obj);
            if (this.currentToken == -1) {
                this.currentToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            }
            SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 = this.derivedStateObserver;
            MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
            boolean z2 = true;
            try {
                mutableVectorDerivedStateObservers.add(snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1);
                Snapshot.Companion.observe(function0, snapshotStateObserver$$ExternalSyntheticLambda1);
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                Object obj3 = this.currentScope;
                obj3.getClass();
                int i4 = this.currentToken;
                MutableObjectIntMap mutableObjectIntMap2 = this.currentScopeReads;
                if (mutableObjectIntMap2 != null) {
                    long[] jArr = mutableObjectIntMap2.metadata;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                z = z2;
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        i2 = i6;
                                        Object obj4 = mutableObjectIntMap2.keys[i9];
                                        i = i8;
                                        boolean z3 = mutableObjectIntMap2.values[i9] != i4 ? z : false;
                                        if (z3) {
                                            removeObservation(obj3, obj4);
                                        }
                                        if (z3) {
                                            mutableObjectIntMap2.removeValueAt(i9);
                                        }
                                    } else {
                                        i = i8;
                                        i2 = i6;
                                    }
                                    j >>= i2;
                                    i8 = i + 1;
                                    i6 = i2;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                            } else {
                                z = z2;
                            }
                            if (i5 == length) {
                                break;
                            }
                            i5++;
                            z2 = z;
                        }
                    }
                }
                this.currentScope = obj2;
                this.currentScopeReads = mutableObjectIntMap;
                this.currentToken = i3;
            } catch (Throwable th) {
                mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x022c  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0291 A[PHI: r12
  0x0291: PHI (r12v44 boolean) = (r12v43 boolean), (r12v45 boolean) binds: [B:111:0x0269, B:119:0x028f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:186:0x0402  */
        /* JADX WARN: Removed duplicated region for block: B:221:0x04bd A[PHI: r12
  0x04bd: PHI (r12v14 boolean) = (r12v13 boolean), (r12v15 boolean) binds: [B:212:0x0495, B:220:0x04bb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:225:0x04cb  */
        /* JADX WARN: Removed duplicated region for block: B:228:0x04d5  */
        /* JADX WARN: Removed duplicated region for block: B:243:0x051a A[EDGE_INSN: B:243:0x051a->B:321:0x0523 BREAK  A[LOOP:18: B:233:0x04e8->B:244:0x051c], PHI: r12
  0x051a: PHI (r12v5 boolean) = (r12v4 boolean), (r12v6 boolean) binds: [B:234:0x04f2, B:242:0x0518] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:318:0x0523 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x021e A[PHI: r12
  0x021e: PHI (r12v54 boolean) = (r12v53 boolean), (r12v55 boolean) binds: [B:87:0x01f6, B:95:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean recordInvalidation(java.util.Set r46) {
            /*
                Method dump skipped, instruction units count: 1542
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.recordInvalidation(java.util.Set):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void recordRead(java.lang.Object r21, int r22, java.lang.Object r23, androidx.collection.MutableObjectIntMap r24) {
            /*
                r20 = this;
                r0 = r20
                r1 = r21
                r2 = r22
                r3 = r24
                int r4 = r0.deriveStateScopeCount
                if (r4 <= 0) goto Le
                goto La4
            Le:
                int r4 = r3.findIndex(r1)
                if (r4 >= 0) goto L17
                int r4 = ~r4
                r6 = -1
                goto L1b
            L17:
                int[] r6 = r3.values
                r6 = r6[r4]
            L1b:
                java.lang.Object[] r7 = r3.keys
                r7[r4] = r1
                int[] r3 = r3.values
                r3[r4] = r2
                boolean r3 = r1 instanceof androidx.compose.runtime.DerivedSnapshotState
                r4 = 2
                if (r3 == 0) goto L90
                if (r6 == r2) goto L90
                r2 = r1
                androidx.compose.runtime.DerivedSnapshotState r2 = (androidx.compose.runtime.DerivedSnapshotState) r2
                androidx.compose.runtime.DerivedSnapshotState$ResultRecord r2 = r2.getCurrentRecord()
                java.util.HashMap r3 = r0.recordedDerivedStateValues
                java.lang.Object r7 = r2.result
                r3.put(r1, r7)
                androidx.collection.MutableObjectIntMap r2 = r2.dependencies
                androidx.collection.MutableScatterMap r3 = r0.dependencyToDerivedStates
                androidx.compose.runtime.collection.ScopeMap.m339removeScopeimpl(r3, r1)
                java.lang.Object[] r7 = r2.keys
                long[] r2 = r2.metadata
                int r8 = r2.length
                int r8 = r8 - r4
                if (r8 < 0) goto L90
                r10 = 0
            L48:
                r11 = r2[r10]
                long r13 = ~r11
                r15 = 7
                long r13 = r13 << r15
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto L8b
                int r13 = r10 - r8
                int r13 = ~r13
                int r13 = r13 >>> 31
                r14 = 8
                int r13 = 8 - r13
                r15 = 0
            L62:
                if (r15 >= r13) goto L89
                r16 = 255(0xff, double:1.26E-321)
                long r16 = r11 & r16
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto L85
                int r16 = r10 << 3
                int r16 = r16 + r15
                r16 = r7[r16]
                r9 = r16
                androidx.compose.runtime.snapshots.StateObject r9 = (androidx.compose.runtime.snapshots.StateObject) r9
                boolean r5 = r9 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r5 == 0) goto L82
                r5 = r9
                androidx.compose.runtime.snapshots.StateObjectImpl r5 = (androidx.compose.runtime.snapshots.StateObjectImpl) r5
                r5.m341recordReadInh_f27i8$runtime(r4)
            L82:
                androidx.compose.runtime.collection.ScopeMap.m336addimpl(r3, r9, r1)
            L85:
                long r11 = r11 >> r14
                int r15 = r15 + 1
                goto L62
            L89:
                if (r13 != r14) goto L90
            L8b:
                if (r10 == r8) goto L90
                int r10 = r10 + 1
                goto L48
            L90:
                r2 = -1
                if (r6 != r2) goto La4
                boolean r2 = r1 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r2 == 0) goto L9d
                r2 = r1
                androidx.compose.runtime.snapshots.StateObjectImpl r2 = (androidx.compose.runtime.snapshots.StateObjectImpl) r2
                r2.m341recordReadInh_f27i8$runtime(r4)
            L9d:
                androidx.collection.MutableScatterMap r0 = r0.valueToScopes
                r2 = r23
                androidx.compose.runtime.collection.ScopeMap.m336addimpl(r0, r1, r2)
            La4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.recordRead(java.lang.Object, int, java.lang.Object, androidx.collection.MutableObjectIntMap):void");
        }

        public final void removeObservation(Object obj, Object obj2) {
            MutableScatterMap mutableScatterMap = this.valueToScopes;
            ScopeMap.m338removeimpl(mutableScatterMap, obj2, obj);
            if (!(obj2 instanceof DerivedSnapshotState) || mutableScatterMap.containsKey(obj2)) {
                return;
            }
            ScopeMap.m339removeScopeimpl(this.dependencyToDerivedStates, obj2);
            this.recordedDerivedStateValues.remove(obj2);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void removeScopeIf(kotlin.jvm.functions.Function1 r34) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.removeScopeIf(kotlin.jvm.functions.Function1):void");
        }
    }

    public SnapshotStateObserver(Function1 function1) {
        this.onChangedExecutor = function1;
        SnapshotStateObserver$$ExternalSyntheticLambda0 snapshotStateObserver$$ExternalSyntheticLambda0 = new SnapshotStateObserver$$ExternalSyntheticLambda0();
        snapshotStateObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.applyObserver = snapshotStateObserver$$ExternalSyntheticLambda0;
        SnapshotStateObserver$$ExternalSyntheticLambda1 snapshotStateObserver$$ExternalSyntheticLambda1 = new SnapshotStateObserver$$ExternalSyntheticLambda1();
        snapshotStateObserver$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.readObserver = snapshotStateObserver$$ExternalSyntheticLambda1;
        this.observedScopeMaps = new MutableVector(0, new ObservedScopeMap[16]);
        this.observedScopeMapsLock = new Object();
        this.currentMapThreadId = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void clear(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            java.lang.Object r2 = r0.observedScopeMapsLock
            monitor-enter(r2)
            androidx.compose.runtime.collection.MutableVector r0 = r0.observedScopeMaps     // Catch: java.lang.Throwable -> L8e
            int r3 = r0.size     // Catch: java.lang.Throwable -> L8e
            r5 = 0
            r6 = 0
        Ld:
            if (r5 >= r3) goto L94
            java.lang.Object[] r7 = r0.content     // Catch: java.lang.Throwable -> L8e
            r7 = r7[r5]     // Catch: java.lang.Throwable -> L8e
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r7 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r7     // Catch: java.lang.Throwable -> L8e
            androidx.collection.MutableScatterMap r8 = r7.scopeToValues     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r8 = r8.remove(r1)     // Catch: java.lang.Throwable -> L8e
            androidx.collection.MutableObjectIntMap r8 = (androidx.collection.MutableObjectIntMap) r8     // Catch: java.lang.Throwable -> L8e
            if (r8 != 0) goto L21
        L1f:
            r15 = r5
            goto L78
        L21:
            java.lang.Object[] r9 = r8.keys     // Catch: java.lang.Throwable -> L8e
            int[] r10 = r8.values     // Catch: java.lang.Throwable -> L8e
            long[] r8 = r8.metadata     // Catch: java.lang.Throwable -> L8e
            int r11 = r8.length     // Catch: java.lang.Throwable -> L8e
            int r11 = r11 + (-2)
            if (r11 < 0) goto L1f
            r12 = 0
        L2d:
            r13 = r8[r12]     // Catch: java.lang.Throwable -> L8e
            r15 = r5
            long r4 = ~r13     // Catch: java.lang.Throwable -> L8e
            r16 = 7
            long r4 = r4 << r16
            long r4 = r4 & r13
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r16
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto L72
            int r4 = r12 - r11
            int r4 = ~r4     // Catch: java.lang.Throwable -> L8e
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r16 = r5
            r5 = 0
        L4d:
            if (r5 >= r4) goto L6e
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r13 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L67
            int r17 = r12 << 3
            int r17 = r17 + r5
            r18 = r5
            r5 = r9[r17]     // Catch: java.lang.Throwable -> L8e
            r17 = r10[r17]     // Catch: java.lang.Throwable -> L8e
            r7.removeObservation(r1, r5)     // Catch: java.lang.Throwable -> L8e
            goto L69
        L67:
            r18 = r5
        L69:
            long r13 = r13 >> r16
            int r5 = r18 + 1
            goto L4d
        L6e:
            r5 = r16
            if (r4 != r5) goto L78
        L72:
            if (r12 == r11) goto L78
            int r12 = r12 + 1
            r5 = r15
            goto L2d
        L78:
            androidx.collection.MutableScatterMap r4 = r7.scopeToValues     // Catch: java.lang.Throwable -> L8e
            boolean r4 = r4.isNotEmpty()     // Catch: java.lang.Throwable -> L8e
            if (r4 != 0) goto L83
            int r6 = r6 + 1
            goto L90
        L83:
            if (r6 <= 0) goto L90
            java.lang.Object[] r4 = r0.content     // Catch: java.lang.Throwable -> L8e
            int r5 = r15 - r6
            r7 = r4[r15]     // Catch: java.lang.Throwable -> L8e
            r4[r5] = r7     // Catch: java.lang.Throwable -> L8e
            goto L90
        L8e:
            r0 = move-exception
            goto La0
        L90:
            int r5 = r15 + 1
            goto Ld
        L94:
            java.lang.Object[] r1 = r0.content     // Catch: java.lang.Throwable -> L8e
            int r4 = r3 - r6
            r5 = 0
            java.util.Arrays.fill(r1, r4, r3, r5)     // Catch: java.lang.Throwable -> L8e
            r0.size = r4     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r2)
            return
        La0:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.clear(java.lang.Object):void");
    }

    public final boolean drainChanges() {
        boolean z;
        Set set;
        synchronized (this.observedScopeMapsLock) {
            z = this.sendingNotifications;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            Object obj = this.pendingChanges.get();
            Set set2 = null;
            Object obj2 = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ComposerKt.composeRuntimeError("Unexpected notification");
                        throw new KotlinNothingValueException();
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set = set3;
                    obj2 = objSubList;
                }
                if (this.pendingChanges.compareAndSet(obj, obj2)) {
                    set2 = set;
                } else {
                    continue;
                }
            }
            if (set2 == null) {
                return z2;
            }
            synchronized (this.observedScopeMapsLock) {
                MutableVector mutableVector = this.observedScopeMaps;
                Object[] objArr = mutableVector.content;
                int i = mutableVector.size;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((ObservedScopeMap) objArr[i2]).recordInvalidation(set2) || z2;
                }
            }
        }
    }

    public final ObservedScopeMap ensureMap(Function1 function1) {
        Object obj;
        MutableVector mutableVector = this.observedScopeMaps;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                obj = null;
                break;
            }
            obj = objArr[i2];
            if (((ObservedScopeMap) obj).onChanged == function1) {
                break;
            }
            i2++;
        }
        ObservedScopeMap observedScopeMap = (ObservedScopeMap) obj;
        if (observedScopeMap != null) {
            return observedScopeMap;
        }
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function1);
        ObservedScopeMap observedScopeMap2 = new ObservedScopeMap();
        observedScopeMap2.onChanged = function1;
        observedScopeMap2.currentToken = -1;
        observedScopeMap2.valueToScopes = ScopeMap.m337constructorimpl$default();
        observedScopeMap2.scopeToValues = new MutableScatterMap();
        observedScopeMap2.invalidated = new MutableScatterSet();
        observedScopeMap2.statesToReread = new MutableVector(0, new DerivedSnapshotState[16]);
        SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 = new SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1();
        snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1.this$0 = observedScopeMap2;
        VarHandle.storeStoreFence();
        observedScopeMap2.derivedStateObserver = snapshotStateObserver$ObservedScopeMap$derivedStateObserver$1;
        observedScopeMap2.dependencyToDerivedStates = ScopeMap.m337constructorimpl$default();
        observedScopeMap2.recordedDerivedStateValues = new HashMap();
        VarHandle.storeStoreFence();
        mutableVector.add(observedScopeMap2);
        return observedScopeMap2;
    }

    public final void observeReads(Object obj, Function1 function1, Function0 function0) {
        ObservedScopeMap observedScopeMapEnsureMap;
        synchronized (this.observedScopeMapsLock) {
            observedScopeMapEnsureMap = ensureMap(function1);
        }
        ObservedScopeMap observedScopeMap = this.currentMap;
        long j = this.currentMapThreadId;
        if (j != -1 && j != Thread_jvmKt.currentThreadId()) {
            PreconditionsKt.throwIllegalArgumentException("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + Thread_jvmKt.currentThreadId() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        }
        try {
            this.currentMap = observedScopeMapEnsureMap;
            this.currentMapThreadId = Thread_jvmKt.currentThreadId();
            observedScopeMapEnsureMap.observe(obj, this.readObserver, function0);
        } finally {
            this.currentMap = observedScopeMap;
            this.currentMapThreadId = j;
        }
    }

    public final void start() {
        SnapshotStateObserver$$ExternalSyntheticLambda0 snapshotStateObserver$$ExternalSyntheticLambda0 = this.applyObserver;
        SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
        synchronized (SnapshotKt.lock) {
            SnapshotKt.applyObservers = CollectionsKt.plus(SnapshotKt.applyObservers, snapshotStateObserver$$ExternalSyntheticLambda0);
        }
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = new Snapshot$Companion$$ExternalSyntheticLambda0();
        snapshot$Companion$$ExternalSyntheticLambda0.f$0 = snapshotStateObserver$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.applyUnsubscribe = snapshot$Companion$$ExternalSyntheticLambda0;
    }

    public final void clear() {
        synchronized (this.observedScopeMapsLock) {
            MutableVector mutableVector = this.observedScopeMaps;
            Object[] objArr = mutableVector.content;
            int i = mutableVector.size;
            for (int i2 = 0; i2 < i; i2++) {
                ObservedScopeMap observedScopeMap = (ObservedScopeMap) objArr[i2];
                observedScopeMap.valueToScopes.clear();
                observedScopeMap.scopeToValues.clear();
                observedScopeMap.dependencyToDerivedStates.clear();
                observedScopeMap.recordedDerivedStateValues.clear();
            }
        }
    }
}
