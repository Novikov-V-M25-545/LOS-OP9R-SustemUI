package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.SnapshotThreadLocal;
import androidx.compose.runtime.internal.WeakReference;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SnapshotKt {
    public static List applyObservers;
    public static final SnapshotWeakSet extraStateObjects;
    public static final GlobalSnapshot globalSnapshot;
    public static List globalWriteObservers;
    public static long nextSnapshotId;
    public static SnapshotIdSet openSnapshots;
    public static final AtomicInt pendingApplyObserverCount;
    public static final SnapshotDoubleIndexHeap pinningTable;
    public static final SnapshotKt$$ExternalSyntheticLambda1 emptyLambda = new SnapshotKt$$ExternalSyntheticLambda1();
    public static final SnapshotThreadLocal threadSnapshot = new SnapshotThreadLocal();
    public static final Object lock = new Object();

    static {
        openSnapshots = SnapshotIdSet.EMPTY;
        long j = 1;
        nextSnapshotId = j + j;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = new SnapshotDoubleIndexHeap();
        snapshotDoubleIndexHeap.values = new long[16];
        snapshotDoubleIndexHeap.index = new int[16];
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        snapshotDoubleIndexHeap.handles = iArr;
        pinningTable = snapshotDoubleIndexHeap;
        SnapshotWeakSet snapshotWeakSet = new SnapshotWeakSet();
        snapshotWeakSet.hashes = new int[16];
        snapshotWeakSet.values = new WeakReference[16];
        extraStateObjects = snapshotWeakSet;
        EmptyList emptyList = EmptyList.INSTANCE;
        applyObservers = emptyList;
        globalWriteObservers = emptyList;
        long j2 = nextSnapshotId;
        nextSnapshotId = j + j2;
        GlobalSnapshot globalSnapshot2 = new GlobalSnapshot(j2, SnapshotIdSet.EMPTY, null, new GlobalSnapshot$$ExternalSyntheticLambda0());
        openSnapshots = openSnapshots.set(globalSnapshot2.snapshotId);
        globalSnapshot = globalSnapshot2;
        pendingApplyObserverCount = new AtomicInt(0);
    }

    public static final Function1 access$mergedWriteObserver(Function1 function1, Function1 function12) {
        if (function1 == null || function12 == null || function1 == function12) {
            return function1 == null ? function12 : function1;
        }
        SnapshotKt$$ExternalSyntheticLambda0 snapshotKt$$ExternalSyntheticLambda0 = new SnapshotKt$$ExternalSyntheticLambda0(1);
        snapshotKt$$ExternalSyntheticLambda0.f$0 = function1;
        snapshotKt$$ExternalSyntheticLambda0.f$1 = function12;
        VarHandle.storeStoreFence();
        return snapshotKt$$ExternalSyntheticLambda0;
    }

    public static final Map access$optimisticMerges(long j, MutableSnapshot mutableSnapshot, SnapshotIdSet snapshotIdSet) {
        long[] jArr;
        SnapshotIdSet snapshotIdSet2;
        long[] jArr2;
        SnapshotIdSet snapshotIdSet3;
        int i;
        StateRecord stateRecord;
        long j2 = j;
        MutableScatterSet modified$runtime = mutableSnapshot.getModified$runtime();
        if (modified$runtime != null) {
            SnapshotIdSet snapshotIdSetOr = mutableSnapshot.getInvalid$runtime().set(mutableSnapshot.getSnapshotId()).or(mutableSnapshot.previousIds);
            Object[] objArr = modified$runtime.elements;
            long[] jArr3 = modified$runtime.metadata;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i2 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i2];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j3 & 255) < 128) {
                                StateObject stateObject = (StateObject) objArr[(i2 << 3) + i5];
                                StateRecord firstStateRecord = stateObject.getFirstStateRecord();
                                jArr2 = jArr3;
                                i = i3;
                                StateRecord stateRecord2 = readable(firstStateRecord, j2, snapshotIdSet);
                                if (stateRecord2 == null || (stateRecord = readable(firstStateRecord, j2, snapshotIdSetOr)) == null || stateRecord2.equals(stateRecord)) {
                                    snapshotIdSet3 = snapshotIdSetOr;
                                } else {
                                    snapshotIdSet3 = snapshotIdSetOr;
                                    StateRecord stateRecord3 = readable(firstStateRecord, mutableSnapshot.getSnapshotId(), mutableSnapshot.getInvalid$runtime());
                                    if (stateRecord3 == null) {
                                        readError();
                                        throw null;
                                    }
                                    StateRecord stateRecordMergeRecords = stateObject.mergeRecords(stateRecord, stateRecord2, stateRecord3);
                                    if (stateRecordMergeRecords == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(stateRecord2, stateRecordMergeRecords);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                snapshotIdSet3 = snapshotIdSetOr;
                                i = i3;
                            }
                            j3 >>= i;
                            i5++;
                            j2 = j;
                            i3 = i;
                            jArr3 = jArr2;
                            snapshotIdSetOr = snapshotIdSet3;
                        }
                        jArr = jArr3;
                        snapshotIdSet2 = snapshotIdSetOr;
                        if (i4 != i3) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        snapshotIdSet2 = snapshotIdSetOr;
                    }
                    if (i2 == length) {
                        return map;
                    }
                    i2++;
                    j2 = j;
                    jArr3 = jArr;
                    snapshotIdSetOr = snapshotIdSet2;
                }
            }
        }
        return null;
    }

    public static final void access$validateOpen(Snapshot snapshot) {
        long j;
        if (openSnapshots.get(snapshot.getSnapshotId())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(snapshot.getSnapshotId());
        sb.append(", disposed=");
        sb.append(snapshot.disposed);
        sb.append(", applied=");
        MutableSnapshot mutableSnapshot = snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null;
        sb.append(mutableSnapshot != null ? Boolean.valueOf(mutableSnapshot.applied) : "read-only");
        sb.append(", lowestPin=");
        synchronized (lock) {
            SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = pinningTable;
            j = snapshotDoubleIndexHeap.size > 0 ? snapshotDoubleIndexHeap.values[0] : -1L;
        }
        sb.append(j);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final SnapshotIdSet addRange(SnapshotIdSet snapshotIdSet, long j, long j2) {
        while (Intrinsics.compare(j, j2) < 0) {
            snapshotIdSet = snapshotIdSet.set(j);
            j += (long) 1;
        }
        return snapshotIdSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object advanceGlobalSnapshot(kotlin.jvm.functions.Function1 r15) {
        /*
            androidx.compose.runtime.snapshots.GlobalSnapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.globalSnapshot
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotKt.lock
            monitor-enter(r1)
            androidx.collection.MutableScatterSet r2 = r0.modified     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L13
            androidx.compose.runtime.internal.AtomicInt r3 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount     // Catch: java.lang.Throwable -> L10
            r4 = 1
            r3.addAndGet(r4)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r15 = move-exception
            goto L96
        L13:
            java.lang.Object r15 = resetGlobalSnapshotLocked(r0, r15)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L43
            r3 = -1
            java.util.List r4 = androidx.compose.runtime.snapshots.SnapshotKt.applyObservers     // Catch: java.lang.Throwable -> L35
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L35
            r6 = r1
        L23:
            if (r6 >= r5) goto L37
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L35
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Throwable -> L35
            androidx.compose.runtime.collection.ScatterSetWrapper r8 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r2)     // Catch: java.lang.Throwable -> L35
            r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L35
            int r6 = r6 + 1
            goto L23
        L35:
            r15 = move-exception
            goto L3d
        L37:
            androidx.compose.runtime.internal.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount
            r0.addAndGet(r3)
            goto L43
        L3d:
            androidx.compose.runtime.internal.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount
            r0.addAndGet(r3)
            throw r15
        L43:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.lock
            monitor-enter(r0)
            checkAndOverwriteUnusedRecordsLocked()     // Catch: java.lang.Throwable -> L85
            if (r2 == 0) goto L92
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L85
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L85
            int r4 = r2.length     // Catch: java.lang.Throwable -> L85
            int r4 = r4 + (-2)
            if (r4 < 0) goto L92
            r5 = r1
        L55:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L85
            long r8 = ~r6     // Catch: java.lang.Throwable -> L85
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L8d
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L85
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L6f:
            if (r10 >= r8) goto L8b
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L87
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L85
            androidx.compose.runtime.snapshots.StateObject r11 = (androidx.compose.runtime.snapshots.StateObject) r11     // Catch: java.lang.Throwable -> L85
            processForUnusedRecordsLocked(r11)     // Catch: java.lang.Throwable -> L85
            goto L87
        L85:
            r15 = move-exception
            goto L94
        L87:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L6f
        L8b:
            if (r8 != r9) goto L92
        L8d:
            if (r5 == r4) goto L92
            int r5 = r5 + 1
            goto L55
        L92:
            monitor-exit(r0)
            return r15
        L94:
            monitor-exit(r0)
            throw r15
        L96:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.advanceGlobalSnapshot(kotlin.jvm.functions.Function1):java.lang.Object");
    }

    public static final void checkAndOverwriteUnusedRecordsLocked() {
        SnapshotWeakSet snapshotWeakSet = extraStateObjects;
        int i = snapshotWeakSet.size;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            WeakReference weakReference = snapshotWeakSet.values[i2];
            Object obj = weakReference != null ? weakReference.get() : null;
            if (obj != null && overwriteUnusedRecordsLocked((StateObject) obj)) {
                if (i3 != i2) {
                    snapshotWeakSet.values[i3] = weakReference;
                    int[] iArr = snapshotWeakSet.hashes;
                    iArr[i3] = iArr[i2];
                }
                i3++;
            }
            i2++;
        }
        for (int i4 = i3; i4 < i; i4++) {
            snapshotWeakSet.values[i4] = null;
            snapshotWeakSet.hashes[i4] = 0;
        }
        if (i3 != i) {
            snapshotWeakSet.size = i3;
        }
    }

    public static final Snapshot createTransparentSnapshotWithNoParentReadObserver(Snapshot snapshot, Function1 function1, boolean z) {
        boolean z2 = snapshot instanceof MutableSnapshot;
        if (z2 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z2 ? (MutableSnapshot) snapshot : null, function1, null, false, z);
        }
        return new TransparentObserverSnapshot(snapshot, function1, false, z);
    }

    public static final StateRecord current(StateRecord stateRecord) {
        StateRecord stateRecord2;
        Snapshot snapshotCurrentSnapshot = currentSnapshot();
        StateRecord stateRecord3 = readable(stateRecord, snapshotCurrentSnapshot.getSnapshotId(), snapshotCurrentSnapshot.getInvalid$runtime());
        if (stateRecord3 != null) {
            return stateRecord3;
        }
        synchronized (lock) {
            Snapshot snapshotCurrentSnapshot2 = currentSnapshot();
            stateRecord2 = readable(stateRecord, snapshotCurrentSnapshot2.getSnapshotId(), snapshotCurrentSnapshot2.getInvalid$runtime());
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        readError();
        throw null;
    }

    public static final Snapshot currentSnapshot() {
        Snapshot snapshot = (Snapshot) threadSnapshot.get();
        return snapshot == null ? globalSnapshot : snapshot;
    }

    public static final Function1 mergedReadObserver(Function1 function1, Function1 function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        if (function1 == null || function12 == null || function1 == function12) {
            return function1 == null ? function12 : function1;
        }
        SnapshotKt$$ExternalSyntheticLambda0 snapshotKt$$ExternalSyntheticLambda0 = new SnapshotKt$$ExternalSyntheticLambda0(0);
        snapshotKt$$ExternalSyntheticLambda0.f$0 = function1;
        snapshotKt$$ExternalSyntheticLambda0.f$1 = function12;
        VarHandle.storeStoreFence();
        return snapshotKt$$ExternalSyntheticLambda0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r4 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.runtime.snapshots.StateRecord newOverwritableRecordLocked(androidx.compose.runtime.snapshots.StateRecord r11, androidx.compose.runtime.snapshots.StateObject r12) {
        /*
            androidx.compose.runtime.snapshots.StateRecord r0 = r12.getFirstStateRecord()
            long r1 = androidx.compose.runtime.snapshots.SnapshotKt.nextSnapshotId
            androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap r3 = androidx.compose.runtime.snapshots.SnapshotKt.pinningTable
            int r4 = r3.size
            if (r4 <= 0) goto L11
            long[] r1 = r3.values
            r2 = 0
            r1 = r1[r2]
        L11:
            r3 = 1
            long r3 = (long) r3
            long r1 = r1 - r3
            androidx.compose.runtime.snapshots.SnapshotIdSet r3 = androidx.compose.runtime.snapshots.SnapshotIdSet.EMPTY
            r4 = 0
            r5 = r4
        L18:
            if (r0 == 0) goto L48
            long r6 = r0.snapshotId
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 != 0) goto L23
            goto L41
        L23:
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 == 0) goto L45
            int r8 = kotlin.jvm.internal.Intrinsics.compare(r6, r1)
            if (r8 > 0) goto L45
            boolean r6 = r3.get(r6)
            if (r6 != 0) goto L45
            if (r5 != 0) goto L37
            r5 = r0
            goto L45
        L37:
            long r1 = r0.snapshotId
            long r3 = r5.snapshotId
            int r1 = kotlin.jvm.internal.Intrinsics.compare(r1, r3)
            if (r1 >= 0) goto L43
        L41:
            r4 = r0
            goto L48
        L43:
            r4 = r5
            goto L48
        L45:
            androidx.compose.runtime.snapshots.StateRecord r0 = r0.next
            goto L18
        L48:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r4 == 0) goto L52
            r4.snapshotId = r0
            return r4
        L52:
            androidx.compose.runtime.snapshots.StateRecord r11 = r11.create(r0)
            androidx.compose.runtime.snapshots.StateRecord r0 = r12.getFirstStateRecord()
            r11.next = r0
            r12.prependStateRecord(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked(androidx.compose.runtime.snapshots.StateRecord, androidx.compose.runtime.snapshots.StateObject):androidx.compose.runtime.snapshots.StateRecord");
    }

    public static final void notifyWrite(Snapshot snapshot, StateObject stateObject) {
        snapshot.setWriteCount$runtime(snapshot.getWriteCount$runtime() + 1);
        Function1 writeObserver$runtime = snapshot.getWriteObserver$runtime();
        if (writeObserver$runtime != null) {
            writeObserver$runtime.invoke(stateObject);
        }
    }

    public static final StateRecord overwritableRecord(StateRecord stateRecord, StateObjectImpl stateObjectImpl, Snapshot snapshot, StateRecord stateRecord2) {
        StateRecord stateRecordNewOverwritableRecordLocked;
        if (snapshot.getReadOnly()) {
            snapshot.recordModified$runtime(stateObjectImpl);
        }
        long snapshotId = snapshot.getSnapshotId();
        if (stateRecord2.snapshotId == snapshotId) {
            return stateRecord2;
        }
        synchronized (lock) {
            stateRecordNewOverwritableRecordLocked = newOverwritableRecordLocked(stateRecord, stateObjectImpl);
        }
        stateRecordNewOverwritableRecordLocked.snapshotId = snapshotId;
        if (stateRecord2.snapshotId != 1) {
            snapshot.recordModified$runtime(stateObjectImpl);
        }
        return stateRecordNewOverwritableRecordLocked;
    }

    public static final boolean overwriteUnusedRecordsLocked(StateObject stateObject) {
        StateRecord stateRecord;
        long j = nextSnapshotId;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = pinningTable;
        if (snapshotDoubleIndexHeap.size > 0) {
            j = snapshotDoubleIndexHeap.values[0];
        }
        StateRecord stateRecord2 = null;
        StateRecord firstStateRecord = null;
        int i = 0;
        for (StateRecord firstStateRecord2 = stateObject.getFirstStateRecord(); firstStateRecord2 != null; firstStateRecord2 = firstStateRecord2.next) {
            long j2 = firstStateRecord2.snapshotId;
            if (j2 != 0) {
                if (Intrinsics.compare(j2, j) >= 0) {
                    i++;
                } else if (stateRecord2 == null) {
                    i++;
                    stateRecord2 = firstStateRecord2;
                } else {
                    if (Intrinsics.compare(firstStateRecord2.snapshotId, stateRecord2.snapshotId) < 0) {
                        stateRecord = stateRecord2;
                        stateRecord2 = firstStateRecord2;
                    } else {
                        stateRecord = firstStateRecord2;
                    }
                    if (firstStateRecord == null) {
                        firstStateRecord = stateObject.getFirstStateRecord();
                        StateRecord stateRecord3 = firstStateRecord;
                        while (true) {
                            if (firstStateRecord == null) {
                                firstStateRecord = stateRecord3;
                                break;
                            }
                            if (Intrinsics.compare(firstStateRecord.snapshotId, j) >= 0) {
                                break;
                            }
                            if (Intrinsics.compare(stateRecord3.snapshotId, firstStateRecord.snapshotId) < 0) {
                                stateRecord3 = firstStateRecord;
                            }
                            firstStateRecord = firstStateRecord.next;
                        }
                    }
                    stateRecord2.snapshotId = 0L;
                    stateRecord2.assign(firstStateRecord);
                    stateRecord2 = stateRecord;
                }
            }
        }
        return i > 1;
    }

    public static final void processForUnusedRecordsLocked(StateObject stateObject) {
        if (overwriteUnusedRecordsLocked(stateObject)) {
            SnapshotWeakSet snapshotWeakSet = extraStateObjects;
            int i = snapshotWeakSet.size;
            int iIdentityHashCode = System.identityHashCode(stateObject);
            int i2 = -1;
            if (i > 0) {
                int i3 = snapshotWeakSet.size - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > i3) {
                        i2 = -(i4 + 1);
                        break;
                    }
                    int i5 = (i4 + i3) >>> 1;
                    int i6 = snapshotWeakSet.hashes[i5];
                    if (i6 < iIdentityHashCode) {
                        i4 = i5 + 1;
                    } else if (i6 > iIdentityHashCode) {
                        i3 = i5 - 1;
                    } else {
                        WeakReference weakReference = snapshotWeakSet.values[i5];
                        if (stateObject == (weakReference != null ? weakReference.get() : null)) {
                            i2 = i5;
                        } else {
                            for (int i7 = i5 - 1; -1 < i7 && snapshotWeakSet.hashes[i7] == iIdentityHashCode; i7--) {
                                WeakReference weakReference2 = snapshotWeakSet.values[i7];
                                if ((weakReference2 != null ? weakReference2.get() : null) == stateObject) {
                                    i2 = i7;
                                    break;
                                }
                            }
                            i5++;
                            int i8 = snapshotWeakSet.size;
                            while (true) {
                                if (i5 >= i8) {
                                    i2 = -(snapshotWeakSet.size + 1);
                                    break;
                                } else {
                                    if (snapshotWeakSet.hashes[i5] != iIdentityHashCode) {
                                        i2 = -(i5 + 1);
                                        break;
                                    }
                                    WeakReference weakReference3 = snapshotWeakSet.values[i5];
                                    if ((weakReference3 != null ? weakReference3.get() : null) == stateObject) {
                                        break;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            i2 = i5;
                        }
                    }
                }
                if (i2 >= 0) {
                    return;
                }
            }
            int i9 = -(i2 + 1);
            WeakReference[] weakReferenceArr = snapshotWeakSet.values;
            int length = weakReferenceArr.length;
            if (i == length) {
                int i10 = length * 2;
                WeakReference[] weakReferenceArr2 = new WeakReference[i10];
                int[] iArr = new int[i10];
                int i11 = i9 + 1;
                System.arraycopy(weakReferenceArr, i9, weakReferenceArr2, i11, i - i9);
                System.arraycopy(snapshotWeakSet.values, 0, weakReferenceArr2, 0, i9);
                ArraysKt.copyInto(i11, i9, i, snapshotWeakSet.hashes, iArr);
                ArraysKt.copyInto$default(0, i9, 6, snapshotWeakSet.hashes, iArr);
                snapshotWeakSet.values = weakReferenceArr2;
                snapshotWeakSet.hashes = iArr;
            } else {
                int i12 = i9 + 1;
                System.arraycopy(weakReferenceArr, i9, weakReferenceArr, i12, i - i9);
                int[] iArr2 = snapshotWeakSet.hashes;
                ArraysKt.copyInto(i12, i9, i, iArr2, iArr2);
            }
            snapshotWeakSet.values[i9] = new WeakReference(stateObject);
            snapshotWeakSet.hashes[i9] = iIdentityHashCode;
            snapshotWeakSet.size++;
        }
    }

    public static final void readError() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final StateRecord readable(StateRecord stateRecord, StateObject stateObject) {
        StateRecord stateRecord2;
        Snapshot snapshotCurrentSnapshot = currentSnapshot();
        Function1 readObserver = snapshotCurrentSnapshot.getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(stateObject);
        }
        StateRecord stateRecord3 = readable(stateRecord, snapshotCurrentSnapshot.getSnapshotId(), snapshotCurrentSnapshot.getInvalid$runtime());
        if (stateRecord3 != null) {
            return stateRecord3;
        }
        synchronized (lock) {
            Snapshot snapshotCurrentSnapshot2 = currentSnapshot();
            stateRecord2 = readable(stateObject.getFirstStateRecord(), snapshotCurrentSnapshot2.getSnapshotId(), snapshotCurrentSnapshot2.getInvalid$runtime());
            if (stateRecord2 == null) {
                readError();
                throw null;
            }
        }
        return stateRecord2;
    }

    public static final void releasePinningLocked(int i) {
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = pinningTable;
        int i2 = snapshotDoubleIndexHeap.handles[i];
        snapshotDoubleIndexHeap.swap(i2, snapshotDoubleIndexHeap.size - 1);
        snapshotDoubleIndexHeap.size--;
        long[] jArr = snapshotDoubleIndexHeap.values;
        long j = jArr[i2];
        int i3 = i2;
        while (i3 > 0) {
            int i4 = ((i3 + 1) >> 1) - 1;
            if (Intrinsics.compare(jArr[i4], j) <= 0) {
                break;
            }
            snapshotDoubleIndexHeap.swap(i4, i3);
            i3 = i4;
        }
        long[] jArr2 = snapshotDoubleIndexHeap.values;
        int i5 = snapshotDoubleIndexHeap.size >> 1;
        while (i2 < i5) {
            int i6 = (i2 + 1) << 1;
            int i7 = i6 - 1;
            if (i6 < snapshotDoubleIndexHeap.size && Intrinsics.compare(jArr2[i6], jArr2[i7]) < 0) {
                if (Intrinsics.compare(jArr2[i6], jArr2[i2]) >= 0) {
                    break;
                }
                snapshotDoubleIndexHeap.swap(i6, i2);
                i2 = i6;
            } else {
                if (Intrinsics.compare(jArr2[i7], jArr2[i2]) >= 0) {
                    break;
                }
                snapshotDoubleIndexHeap.swap(i7, i2);
                i2 = i7;
            }
        }
        snapshotDoubleIndexHeap.handles[i] = snapshotDoubleIndexHeap.firstFreeHandle;
        snapshotDoubleIndexHeap.firstFreeHandle = i;
    }

    public static final Object resetGlobalSnapshotLocked(GlobalSnapshot globalSnapshot2, Function1 function1) {
        long j = globalSnapshot2.snapshotId;
        Object objInvoke = function1.invoke(openSnapshots.clear(j));
        long j2 = nextSnapshotId;
        nextSnapshotId = ((long) 1) + j2;
        SnapshotIdSet snapshotIdSetClear = openSnapshots.clear(j);
        openSnapshots = snapshotIdSetClear;
        globalSnapshot2.snapshotId = j2;
        globalSnapshot2.invalid = snapshotIdSetClear;
        globalSnapshot2.writeCount = 0;
        globalSnapshot2.modified = null;
        globalSnapshot2.releasePinnedSnapshotLocked$runtime();
        openSnapshots = openSnapshots.set(j2);
        return objInvoke;
    }

    public static final StateRecord writableRecord(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot) {
        StateRecord stateRecord2;
        if (snapshot.getReadOnly()) {
            snapshot.recordModified$runtime(stateObject);
        }
        long snapshotId = snapshot.getSnapshotId();
        StateRecord stateRecord3 = readable(stateRecord, snapshotId, snapshot.getInvalid$runtime());
        if (stateRecord3 == null) {
            readError();
            throw null;
        }
        if (stateRecord3.snapshotId == snapshot.getSnapshotId()) {
            return stateRecord3;
        }
        synchronized (lock) {
            stateRecord2 = readable(stateObject.getFirstStateRecord(), snapshotId, snapshot.getInvalid$runtime());
            if (stateRecord2 == null) {
                readError();
                throw null;
            }
            if (stateRecord2.snapshotId != snapshotId) {
                StateRecord stateRecordNewOverwritableRecordLocked = newOverwritableRecordLocked(stateRecord2, stateObject);
                stateRecordNewOverwritableRecordLocked.assign(stateRecord2);
                stateRecordNewOverwritableRecordLocked.snapshotId = snapshot.getSnapshotId();
                stateRecord2 = stateRecordNewOverwritableRecordLocked;
            }
        }
        if (stateRecord3.snapshotId != 1) {
            snapshot.recordModified$runtime(stateObject);
        }
        return stateRecord2;
    }

    public static final StateRecord current(StateRecord stateRecord, Snapshot snapshot) {
        StateRecord stateRecord2;
        StateRecord stateRecord3 = readable(stateRecord, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        if (stateRecord3 != null) {
            return stateRecord3;
        }
        synchronized (lock) {
            stateRecord2 = readable(stateRecord, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        readError();
        throw null;
    }

    public static final StateRecord readable(StateRecord stateRecord, long j, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord2 = null;
        while (stateRecord != null) {
            long j2 = stateRecord.snapshotId;
            if (j2 != 0 && Intrinsics.compare(j2, j) <= 0 && !snapshotIdSet.get(j2) && (stateRecord2 == null || Intrinsics.compare(stateRecord2.snapshotId, stateRecord.snapshotId) < 0)) {
                stateRecord2 = stateRecord;
            }
            stateRecord = stateRecord.next;
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        return null;
    }
}
