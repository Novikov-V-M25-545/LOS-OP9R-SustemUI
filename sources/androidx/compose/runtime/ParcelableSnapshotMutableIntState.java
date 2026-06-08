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
public final class ParcelableSnapshotMutableIntState extends StateObjectImpl implements Parcelable, MutableIntState, SnapshotMutableState {
    public static final Parcelable.Creator CREATOR = new ParcelableSnapshotMutableIntState$Companion$CREATOR$1();
    public SnapshotMutableIntStateImpl$IntStateStateRecord next;

    public ParcelableSnapshotMutableIntState(int i) {
        Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
        SnapshotMutableIntStateImpl$IntStateStateRecord snapshotMutableIntStateImpl$IntStateStateRecord = new SnapshotMutableIntStateImpl$IntStateStateRecord(i, snapshotCurrentSnapshot.getSnapshotId());
        if (!(snapshotCurrentSnapshot instanceof GlobalSnapshot)) {
            snapshotMutableIntStateImpl$IntStateStateRecord.next = new SnapshotMutableIntStateImpl$IntStateStateRecord(i, 1);
        }
        this.next = snapshotMutableIntStateImpl$IntStateStateRecord;
    }

    @Override // androidx.compose.runtime.MutableState
    public final Object component1() {
        return Integer.valueOf(getIntValue());
    }

    @Override // androidx.compose.runtime.MutableState
    public final Function1 component2() {
        SnapshotMutableIntStateImpl$$ExternalSyntheticLambda0 snapshotMutableIntStateImpl$$ExternalSyntheticLambda0 = new SnapshotMutableIntStateImpl$$ExternalSyntheticLambda0();
        snapshotMutableIntStateImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return snapshotMutableIntStateImpl$$ExternalSyntheticLambda0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.next;
    }

    public final int getIntValue() {
        return ((SnapshotMutableIntStateImpl$IntStateStateRecord) SnapshotKt.readable(this.next, this)).value;
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public final SnapshotMutationPolicy getPolicy() {
        return StructuralEqualityPolicy.INSTANCE;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord mergeRecords(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        if (((SnapshotMutableIntStateImpl$IntStateStateRecord) stateRecord2).value == ((SnapshotMutableIntStateImpl$IntStateStateRecord) stateRecord3).value) {
            return stateRecord2;
        }
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        this.next = (SnapshotMutableIntStateImpl$IntStateStateRecord) stateRecord;
    }

    public final void setIntValue(int i) {
        Snapshot snapshotCurrentSnapshot;
        SnapshotMutableIntStateImpl$IntStateStateRecord snapshotMutableIntStateImpl$IntStateStateRecord = (SnapshotMutableIntStateImpl$IntStateStateRecord) SnapshotKt.current(this.next);
        if (snapshotMutableIntStateImpl$IntStateStateRecord.value != i) {
            SnapshotMutableIntStateImpl$IntStateStateRecord snapshotMutableIntStateImpl$IntStateStateRecord2 = this.next;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                ((SnapshotMutableIntStateImpl$IntStateStateRecord) SnapshotKt.overwritableRecord(snapshotMutableIntStateImpl$IntStateStateRecord2, this, snapshotCurrentSnapshot, snapshotMutableIntStateImpl$IntStateStateRecord)).value = i;
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        }
    }

    public final String toString() {
        return "MutableIntState(value=" + ((SnapshotMutableIntStateImpl$IntStateStateRecord) SnapshotKt.current(this.next)).value + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(getIntValue());
    }
}
