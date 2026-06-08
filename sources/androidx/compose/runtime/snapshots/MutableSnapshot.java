package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MutableSnapshot extends Snapshot {
    public static final int[] EmptyIntArray = new int[0];
    public boolean applied;
    public List merged;
    public MutableScatterSet modified;
    public SnapshotIdSet previousIds;
    public int[] previousPinnedSnapshots;
    public final Function1 readObserver;
    public int snapshots;
    public int writeCount;
    public final Function1 writeObserver;

    public MutableSnapshot(long j, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function12) {
        super(j, snapshotIdSet);
        this.readObserver = function1;
        this.writeObserver = function12;
        this.previousIds = SnapshotIdSet.EMPTY;
        this.previousPinnedSnapshots = EmptyIntArray;
        this.snapshots = 1;
    }

    public final void advance$runtime() {
        long j;
        recordPrevious$runtime(getSnapshotId());
        if (this.applied || this.disposed) {
            return;
        }
        long snapshotId = getSnapshotId();
        synchronized (SnapshotKt.lock) {
            long j2 = SnapshotKt.nextSnapshotId;
            j = 1;
            SnapshotKt.nextSnapshotId = j2 + j;
            setSnapshotId$runtime(j2);
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getSnapshotId());
        }
        setInvalid$runtime(SnapshotKt.addRange(getInvalid$runtime(), snapshotId + j, getSnapshotId()));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.compose.runtime.snapshots.SnapshotApplyResult apply() {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.MutableSnapshot.apply():androidx.compose.runtime.snapshots.SnapshotApplyResult");
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void closeLocked$runtime() {
        SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.clear(getSnapshotId()).andNot(this.previousIds);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        synchronized (SnapshotKt.lock) {
            releasePinnedSnapshotLocked$runtime();
        }
        nestedDeactivated$runtime();
    }

    public MutableScatterSet getModified$runtime() {
        return this.modified;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: getReadObserver$runtime, reason: merged with bridge method [inline-methods] */
    public Function1 getReadObserver() {
        return this.readObserver;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean getReadOnly() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public int getWriteCount$runtime() {
        return this.writeCount;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Function1 getWriteObserver$runtime() {
        return this.writeObserver;
    }

    public final SnapshotApplyResult innerApplyLocked$runtime(long j, MutableScatterSet mutableScatterSet, Map map, SnapshotIdSet snapshotIdSet) {
        ArrayList arrayList;
        List listPlus;
        ArrayList arrayList2;
        SnapshotIdSet snapshotIdSet2;
        Object[] objArr;
        long[] jArr;
        SnapshotIdSet snapshotIdSet3;
        Object[] objArr2;
        long[] jArr2;
        int i;
        long j2;
        List list;
        StateRecord stateRecordMergeRecords;
        SnapshotIdSet snapshotIdSetOr = getInvalid$runtime().set(getSnapshotId()).or(this.previousIds);
        Object[] objArr3 = mutableScatterSet.elements;
        long[] jArr3 = mutableScatterSet.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            arrayList2 = null;
            listPlus = null;
            while (true) {
                long j3 = jArr3[i2];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            StateObject stateObject = (StateObject) objArr3[(i2 << 3) + i4];
                            jArr2 = jArr3;
                            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
                            i = i4;
                            ArrayList arrayList3 = arrayList2;
                            StateRecord stateRecord = SnapshotKt.readable(firstStateRecord, j, snapshotIdSet);
                            if (stateRecord == null) {
                                snapshotIdSet3 = snapshotIdSetOr;
                                list = listPlus;
                                j2 = j3;
                            } else {
                                list = listPlus;
                                j2 = j3;
                                StateRecord stateRecord2 = SnapshotKt.readable(firstStateRecord, getSnapshotId(), snapshotIdSetOr);
                                if (stateRecord2 == null) {
                                    snapshotIdSet3 = snapshotIdSetOr;
                                } else {
                                    snapshotIdSet3 = snapshotIdSetOr;
                                    if (stateRecord2.snapshotId != 1 && !stateRecord.equals(stateRecord2)) {
                                        StateRecord stateRecord3 = SnapshotKt.readable(firstStateRecord, getSnapshotId(), getInvalid$runtime());
                                        if (stateRecord3 == null) {
                                            SnapshotKt.readError();
                                            throw null;
                                        }
                                        if (map == null || (stateRecordMergeRecords = (StateRecord) map.get(stateRecord)) == null) {
                                            stateRecordMergeRecords = stateObject.mergeRecords(stateRecord2, stateRecord, stateRecord3);
                                        }
                                        if (stateRecordMergeRecords == null) {
                                            return new SnapshotApplyResult.Failure(this);
                                        }
                                        if (!stateRecordMergeRecords.equals(stateRecord3)) {
                                            if (stateRecordMergeRecords.equals(stateRecord)) {
                                                ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                                arrayList4.add(new Pair(stateObject, stateRecord.create(getSnapshotId())));
                                                listPlus = list == null ? new ArrayList() : list;
                                                listPlus.add(stateObject);
                                                arrayList2 = arrayList4;
                                            } else {
                                                arrayList2 = arrayList3 == null ? new ArrayList() : arrayList3;
                                                arrayList2.add(!stateRecordMergeRecords.equals(stateRecord2) ? new Pair(stateObject, stateRecordMergeRecords) : new Pair(stateObject, stateRecord2.create(getSnapshotId())));
                                            }
                                        }
                                        listPlus = list;
                                    }
                                }
                            }
                            arrayList2 = arrayList3;
                            listPlus = list;
                        } else {
                            snapshotIdSet3 = snapshotIdSetOr;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i = i4;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i4 = i + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        snapshotIdSetOr = snapshotIdSet3;
                    }
                    snapshotIdSet2 = snapshotIdSetOr;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    snapshotIdSet2 = snapshotIdSetOr;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i2 == length) {
                    arrayList = arrayList2;
                    break;
                }
                i2++;
                jArr3 = jArr;
                objArr3 = objArr;
                snapshotIdSetOr = snapshotIdSet2;
            }
        } else {
            arrayList = null;
            listPlus = null;
        }
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            advance$runtime();
            int size = arrayList2.size();
            for (int i5 = 0; i5 < size; i5++) {
                Pair pair = (Pair) arrayList2.get(i5);
                StateObject stateObject2 = (StateObject) pair.component1();
                StateRecord stateRecord4 = (StateRecord) pair.component2();
                stateRecord4.snapshotId = j;
                synchronized (SnapshotKt.lock) {
                    stateRecord4.next = stateObject2.getFirstStateRecord();
                    stateObject2.prependStateRecord(stateRecord4);
                }
            }
        }
        if (listPlus != null) {
            int size2 = listPlus.size();
            for (int i6 = 0; i6 < size2; i6++) {
                mutableScatterSet.remove((StateObject) listPlus.get(i6));
            }
            List list2 = this.merged;
            if (list2 != null) {
                listPlus = CollectionsKt.plus((Iterable) listPlus, (Collection) list2);
            }
            this.merged = listPlus;
        }
        return SnapshotApplyResult.Success.INSTANCE;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void nestedActivated$runtime() {
        this.snapshots++;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    @Override // androidx.compose.runtime.snapshots.Snapshot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void nestedDeactivated$runtime() {
        /*
            r17 = this;
            r0 = r17
            int r1 = r0.snapshots
            if (r1 <= 0) goto L7
            goto Ld
        L7:
            java.lang.String r1 = "no pending nested snapshots"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r1)
        Ld:
            int r1 = r0.snapshots
            int r1 = r1 + (-1)
            r0.snapshots = r1
            if (r1 != 0) goto L95
            boolean r1 = r0.applied
            if (r1 != 0) goto L95
            androidx.collection.MutableScatterSet r1 = r0.getModified$runtime()
            if (r1 == 0) goto L92
            boolean r2 = r0.applied
            if (r2 == 0) goto L28
            java.lang.String r2 = "Unsupported operation on a snapshot that has been applied"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r2)
        L28:
            r2 = 0
            r0.setModified$runtime(r2)
            long r2 = r0.getSnapshotId()
            java.lang.Object[] r4 = r1.elements
            long[] r1 = r1.metadata
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L92
            r7 = 0
        L3a:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L8d
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L54:
            if (r12 >= r10) goto L8b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L87
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            androidx.compose.runtime.snapshots.StateObject r13 = (androidx.compose.runtime.snapshots.StateObject) r13
            androidx.compose.runtime.snapshots.StateRecord r13 = r13.getFirstStateRecord()
        L6a:
            if (r13 == 0) goto L87
            long r14 = r13.snapshotId
            int r16 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r16 == 0) goto L7e
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = r0.previousIds
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            boolean r6 = kotlin.collections.CollectionsKt.contains(r6, r14)
            if (r6 == 0) goto L84
        L7e:
            androidx.compose.runtime.snapshots.SnapshotKt$$ExternalSyntheticLambda1 r6 = androidx.compose.runtime.snapshots.SnapshotKt.emptyLambda
            r14 = 0
            r13.snapshotId = r14
        L84:
            androidx.compose.runtime.snapshots.StateRecord r13 = r13.next
            goto L6a
        L87:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L54
        L8b:
            if (r10 != r11) goto L92
        L8d:
            if (r7 == r5) goto L92
            int r7 = r7 + 1
            goto L3a
        L92:
            r0.closeAndReleasePinning$runtime()
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.MutableSnapshot.nestedDeactivated$runtime():void");
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime() {
        if (this.applied || this.disposed) {
            return;
        }
        advance$runtime();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void recordModified$runtime(StateObject stateObject) {
        MutableScatterSet modified$runtime = getModified$runtime();
        if (modified$runtime == null) {
            MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
            modified$runtime = new MutableScatterSet();
            setModified$runtime(modified$runtime);
        }
        modified$runtime.add(stateObject);
    }

    public final void recordPrevious$runtime(long j) {
        synchronized (SnapshotKt.lock) {
            this.previousIds = this.previousIds.set(j);
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void releasePinnedSnapshotsForCloseLocked$runtime() {
        int length = this.previousPinnedSnapshots.length;
        for (int i = 0; i < length; i++) {
            SnapshotKt.releasePinningLocked(this.previousPinnedSnapshots[i]);
        }
        releasePinnedSnapshotLocked$runtime();
    }

    public void setModified$runtime(MutableScatterSet mutableScatterSet) {
        this.modified = mutableScatterSet;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void setWriteCount$runtime(int i) {
        this.writeCount = i;
    }

    public MutableSnapshot takeNestedMutableSnapshot(Function1 function1, Function1 function12) {
        long j;
        NestedMutableSnapshot nestedMutableSnapshot;
        if (this.disposed) {
            PreconditionsKt.throwIllegalArgumentException("Cannot use a disposed snapshot");
        }
        if (this.applied && this.pinningTrackingHandle < 0) {
            PreconditionsKt.throwIllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        recordPrevious$runtime(getSnapshotId());
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            long j2 = SnapshotKt.nextSnapshotId;
            j = 1;
            SnapshotKt.nextSnapshotId = j2 + j;
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(j2);
            SnapshotIdSet invalid$runtime = getInvalid$runtime();
            setInvalid$runtime(invalid$runtime.set(j2));
            nestedMutableSnapshot = new NestedMutableSnapshot(j2, SnapshotKt.addRange(invalid$runtime, getSnapshotId() + j, j2), SnapshotKt.mergedReadObserver(function1, getReadObserver(), true), SnapshotKt.access$mergedWriteObserver(function12, getWriteObserver$runtime()));
            nestedMutableSnapshot.parent = this;
            nestedActivated$runtime();
            VarHandle.storeStoreFence();
        }
        if (this.applied || this.disposed) {
            return nestedMutableSnapshot;
        }
        long snapshotId = getSnapshotId();
        synchronized (obj) {
            long j3 = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = j3 + j;
            setSnapshotId$runtime(j3);
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getSnapshotId());
        }
        setInvalid$runtime(SnapshotKt.addRange(getInvalid$runtime(), snapshotId + j, getSnapshotId()));
        return nestedMutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Snapshot takeNestedSnapshot(Function1 function1) {
        long j;
        NestedReadonlySnapshot nestedReadonlySnapshot;
        if (this.disposed) {
            PreconditionsKt.throwIllegalArgumentException("Cannot use a disposed snapshot");
        }
        if (this.applied && this.pinningTrackingHandle < 0) {
            PreconditionsKt.throwIllegalStateException("Unsupported operation on a disposed or applied snapshot");
        }
        long snapshotId = getSnapshotId();
        recordPrevious$runtime(getSnapshotId());
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            long j2 = SnapshotKt.nextSnapshotId;
            j = 1;
            SnapshotKt.nextSnapshotId = j2 + j;
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(j2);
            nestedReadonlySnapshot = new NestedReadonlySnapshot(j2, SnapshotKt.addRange(getInvalid$runtime(), snapshotId + j, j2), SnapshotKt.mergedReadObserver(function1, getReadObserver(), true), this);
        }
        if (this.applied || this.disposed) {
            return nestedReadonlySnapshot;
        }
        long snapshotId2 = getSnapshotId();
        synchronized (obj) {
            long j3 = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = j3 + j;
            setSnapshotId$runtime(j3);
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getSnapshotId());
        }
        setInvalid$runtime(SnapshotKt.addRange(getInvalid$runtime(), snapshotId2 + j, getSnapshotId()));
        return nestedReadonlySnapshot;
    }
}
