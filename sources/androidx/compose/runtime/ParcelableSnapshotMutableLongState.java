package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelableSnapshotMutableLongState extends StateObjectImpl implements Parcelable, MutableLongState, SnapshotMutableState {
    public static final Parcelable.Creator CREATOR = new ParcelableSnapshotMutableLongState$Companion$CREATOR$1();
    public SnapshotMutableLongStateImpl$LongStateStateRecord next;

    public ParcelableSnapshotMutableLongState(long j) {
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord = new SnapshotMutableLongStateImpl$LongStateStateRecord(snapshotCurrentSnapshot.getSnapshotId(), j);
        if (!(snapshotCurrentSnapshot instanceof GlobalSnapshot)) {
            snapshotMutableLongStateImpl$LongStateStateRecord.next = new SnapshotMutableLongStateImpl$LongStateStateRecord(1, j);
        }
        this.next = snapshotMutableLongStateImpl$LongStateStateRecord;
    }

    @Override // androidx.compose.runtime.MutableState
    public final Object component1() {
        return Long.valueOf(getLongValue());
    }

    @Override // androidx.compose.runtime.MutableState
    public final Function1 component2() {
        SnapshotMutableLongStateImpl$$ExternalSyntheticLambda0 snapshotMutableLongStateImpl$$ExternalSyntheticLambda0 = new SnapshotMutableLongStateImpl$$ExternalSyntheticLambda0();
        snapshotMutableLongStateImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return snapshotMutableLongStateImpl$$ExternalSyntheticLambda0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.next;
    }

    public final long getLongValue() {
        return ((SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.readable(this.next, this)).value;
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public final SnapshotMutationPolicy getPolicy() {
        return StructuralEqualityPolicy.INSTANCE;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord mergeRecords(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        if (((SnapshotMutableLongStateImpl$LongStateStateRecord) stateRecord2).value == ((SnapshotMutableLongStateImpl$LongStateStateRecord) stateRecord3).value) {
            return stateRecord2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        this.next = (SnapshotMutableLongStateImpl$LongStateStateRecord) stateRecord;
    }

    public final void setLongValue(long j) {
        Snapshot snapshotCurrentSnapshot;
        SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord = (SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.current(this.next);
        if (snapshotMutableLongStateImpl$LongStateStateRecord.value != j) {
            SnapshotMutableLongStateImpl$LongStateStateRecord snapshotMutableLongStateImpl$LongStateStateRecord2 = this.next;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                ((SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.overwritableRecord(snapshotMutableLongStateImpl$LongStateStateRecord2, this, snapshotCurrentSnapshot, snapshotMutableLongStateImpl$LongStateStateRecord)).value = j;
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        }
    }

    public final String toString() {
        return "MutableLongState(value=" + ((SnapshotMutableLongStateImpl$LongStateStateRecord) SnapshotKt.current(this.next)).value + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(getLongValue());
    }
}
