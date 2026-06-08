package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DerivedSnapshotState extends StateObjectImpl implements State {
    public final Function0 calculation;
    public ResultRecord first = new ResultRecord(SnapshotKt.currentSnapshot().getSnapshotId());
    public final SnapshotMutationPolicy policy;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResultRecord extends StateRecord {
        public static final Object Unset = new Object();
        public MutableObjectIntMap dependencies;
        public Object result;
        public int resultHash;
        public long validSnapshotId;
        public int validSnapshotWriteCount;

        public ResultRecord(long j) {
            super(j);
            this.dependencies = ObjectIntMapKt.EmptyObjectIntMap;
            this.result = Unset;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void assign(StateRecord stateRecord) {
            ResultRecord resultRecord = (ResultRecord) stateRecord;
            this.dependencies = resultRecord.dependencies;
            this.result = resultRecord.result;
            this.resultHash = resultRecord.resultHash;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord create(long j) {
            return new ResultRecord(j);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isValid(androidx.compose.runtime.DerivedSnapshotState r7, androidx.compose.runtime.snapshots.Snapshot r8) {
            /*
                r6 = this;
                java.lang.Object r0 = androidx.compose.runtime.snapshots.SnapshotKt.lock
                monitor-enter(r0)
                long r1 = r6.validSnapshotId     // Catch: java.lang.Throwable -> L1a
                long r3 = r8.getSnapshotId()     // Catch: java.lang.Throwable -> L1a
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L1c
                int r1 = r6.validSnapshotWriteCount     // Catch: java.lang.Throwable -> L1a
                int r4 = r8.getWriteCount$runtime()     // Catch: java.lang.Throwable -> L1a
                if (r1 == r4) goto L18
                goto L1c
            L18:
                r1 = r3
                goto L1d
            L1a:
                r6 = move-exception
                goto L47
            L1c:
                r1 = r2
            L1d:
                monitor-exit(r0)
                java.lang.Object r4 = r6.result
                java.lang.Object r5 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.Unset
                if (r4 == r5) goto L2f
                if (r1 == 0) goto L30
                int r4 = r6.resultHash
                int r7 = r6.readableHash(r7, r8)
                if (r4 != r7) goto L2f
                goto L30
            L2f:
                r2 = r3
            L30:
                if (r2 == 0) goto L46
                if (r1 == 0) goto L46
                monitor-enter(r0)
                long r3 = r8.getSnapshotId()     // Catch: java.lang.Throwable -> L43
                r6.validSnapshotId = r3     // Catch: java.lang.Throwable -> L43
                int r7 = r8.getWriteCount$runtime()     // Catch: java.lang.Throwable -> L43
                r6.validSnapshotWriteCount = r7     // Catch: java.lang.Throwable -> L43
                monitor-exit(r0)
                return r2
            L43:
                r6 = move-exception
                monitor-exit(r0)
                throw r6
            L46:
                return r2
            L47:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.ResultRecord.isValid(androidx.compose.runtime.DerivedSnapshotState, androidx.compose.runtime.snapshots.Snapshot):boolean");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1 */
        /* JADX WARN: Type inference failed for: r14v2, types: [int] */
        /* JADX WARN: Type inference failed for: r14v4 */
        public final int readableHash(DerivedSnapshotState derivedSnapshotState, Snapshot snapshot) {
            MutableObjectIntMap mutableObjectIntMap;
            int iIdentityHashCode;
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            StateRecord stateRecordCurrent;
            synchronized (SnapshotKt.lock) {
                mutableObjectIntMap = this.dependencies;
            }
            int i6 = 7;
            if (mutableObjectIntMap._size == 0) {
                return 7;
            }
            MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt.derivedStateObservers();
            Object[] objArr = mutableVectorDerivedStateObservers.content;
            int i7 = mutableVectorDerivedStateObservers.size;
            boolean z = false;
            for (int i8 = 0; i8 < i7; i8++) {
                ((DerivedStateObserver) objArr[i8]).start();
            }
            try {
                Object[] objArr2 = mutableObjectIntMap.keys;
                int[] iArr = mutableObjectIntMap.values;
                long[] jArr = mutableObjectIntMap.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iIdentityHashCode = 7;
                    int i9 = 0;
                    while (true) {
                        long j = jArr[i9];
                        if ((((~j) << i6) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8;
                            int i11 = 8 - ((~(i9 - length)) >>> 31);
                            for (?? r14 = z; r14 < i11; r14++) {
                                if ((255 & j) < 128) {
                                    int i12 = (i9 << 3) + r14;
                                    i3 = i6;
                                    StateObject stateObject = (StateObject) objArr2[i12];
                                    i5 = i10;
                                    if (iArr[i12] != 1) {
                                        i4 = length;
                                    } else {
                                        if (stateObject instanceof DerivedSnapshotState) {
                                            DerivedSnapshotState derivedSnapshotState2 = (DerivedSnapshotState) stateObject;
                                            stateRecordCurrent = derivedSnapshotState2.currentRecord((ResultRecord) SnapshotKt.current(derivedSnapshotState2.first, snapshot), snapshot, z, derivedSnapshotState2.calculation);
                                        } else {
                                            stateRecordCurrent = SnapshotKt.current(stateObject.getFirstStateRecord(), snapshot);
                                        }
                                        i4 = length;
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(stateRecordCurrent)) * 31) + Long.hashCode(stateRecordCurrent.snapshotId);
                                    }
                                } else {
                                    i3 = i6;
                                    i4 = length;
                                    i5 = i10;
                                }
                                j >>= i5;
                                i6 = i3;
                                i10 = i5;
                                length = i4;
                                z = false;
                            }
                            i = i6;
                            i2 = length;
                            if (i11 != i10) {
                                break;
                            }
                        } else {
                            i = i6;
                            i2 = length;
                        }
                        if (i9 == i2) {
                            i6 = iIdentityHashCode;
                            break;
                        }
                        i9++;
                        i6 = i;
                        length = i2;
                        z = false;
                    }
                }
                iIdentityHashCode = i6;
                Object[] objArr3 = mutableVectorDerivedStateObservers.content;
                int i13 = mutableVectorDerivedStateObservers.size;
                for (int i14 = 0; i14 < i13; i14++) {
                    ((DerivedStateObserver) objArr3[i14]).done();
                }
                return iIdentityHashCode;
            } catch (Throwable th) {
                Object[] objArr4 = mutableVectorDerivedStateObservers.content;
                int i15 = mutableVectorDerivedStateObservers.size;
                for (int i16 = 0; i16 < i15; i16++) {
                    ((DerivedStateObserver) objArr4[i16]).done();
                }
                throw th;
            }
        }
    }

    public DerivedSnapshotState(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        this.calculation = function0;
        this.policy = snapshotMutationPolicy;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.DerivedSnapshotState.ResultRecord currentRecord(androidx.compose.runtime.DerivedSnapshotState.ResultRecord r21, androidx.compose.runtime.snapshots.Snapshot r22, boolean r23, kotlin.jvm.functions.Function0 r24) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.currentRecord(androidx.compose.runtime.DerivedSnapshotState$ResultRecord, androidx.compose.runtime.snapshots.Snapshot, boolean, kotlin.jvm.functions.Function0):androidx.compose.runtime.DerivedSnapshotState$ResultRecord");
    }

    public final ResultRecord getCurrentRecord() {
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, snapshotCurrentSnapshot), snapshotCurrentSnapshot, false, this.calculation);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.first;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        Function1 readObserver = SnapshotKt.currentSnapshot().getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(this);
        }
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        return currentRecord((ResultRecord) SnapshotKt.current(this.first, snapshotCurrentSnapshot), snapshotCurrentSnapshot, true, this.calculation).result;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        this.first = (ResultRecord) stateRecord;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.current(this.first);
        sb.append(resultRecord.isValid(this, SnapshotKt.currentSnapshot()) ? String.valueOf(resultRecord.result) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
