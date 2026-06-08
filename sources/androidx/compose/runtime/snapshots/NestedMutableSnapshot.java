package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedMutableSnapshot extends MutableSnapshot {
    public boolean deactivated;
    public MutableSnapshot parent;

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final SnapshotApplyResult apply() {
        NestedMutableSnapshot nestedMutableSnapshot;
        MutableSnapshot mutableSnapshot = this.parent;
        if (mutableSnapshot.applied || mutableSnapshot.disposed) {
            return new SnapshotApplyResult.Failure(this);
        }
        MutableScatterSet mutableScatterSet = this.modified;
        long j = this.snapshotId;
        Map mapAccess$optimisticMerges = mutableScatterSet != null ? SnapshotKt.access$optimisticMerges(mutableSnapshot.getSnapshotId(), this, this.parent.getInvalid$runtime()) : null;
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            try {
                SnapshotKt.access$validateOpen(this);
                if (mutableScatterSet == null || mutableScatterSet._size == 0) {
                    nestedMutableSnapshot = this;
                    nestedMutableSnapshot.closeAndReleasePinning$runtime();
                } else {
                    nestedMutableSnapshot = this;
                    SnapshotApplyResult snapshotApplyResultInnerApplyLocked$runtime = nestedMutableSnapshot.innerApplyLocked$runtime(this.parent.getSnapshotId(), mutableScatterSet, mapAccess$optimisticMerges, this.parent.getInvalid$runtime());
                    if (!snapshotApplyResultInnerApplyLocked$runtime.equals(SnapshotApplyResult.Success.INSTANCE)) {
                        return snapshotApplyResultInnerApplyLocked$runtime;
                    }
                    MutableScatterSet modified$runtime = nestedMutableSnapshot.parent.getModified$runtime();
                    if (modified$runtime != null) {
                        modified$runtime.plusAssign(mutableScatterSet);
                    } else {
                        nestedMutableSnapshot.parent.setModified$runtime(mutableScatterSet);
                        nestedMutableSnapshot.modified = null;
                    }
                }
                if (Intrinsics.compare(nestedMutableSnapshot.parent.getSnapshotId(), j) < 0) {
                    nestedMutableSnapshot.parent.advance$runtime();
                }
                MutableSnapshot mutableSnapshot2 = nestedMutableSnapshot.parent;
                mutableSnapshot2.setInvalid$runtime(mutableSnapshot2.getInvalid$runtime().clear(j).andNot(nestedMutableSnapshot.previousIds));
                nestedMutableSnapshot.parent.recordPrevious$runtime(j);
                MutableSnapshot mutableSnapshot3 = nestedMutableSnapshot.parent;
                int i = nestedMutableSnapshot.pinningTrackingHandle;
                nestedMutableSnapshot.pinningTrackingHandle = -1;
                if (i >= 0) {
                    int[] iArr = mutableSnapshot3.previousPinnedSnapshots;
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    mutableSnapshot3.previousPinnedSnapshots = iArrCopyOf;
                } else {
                    mutableSnapshot3.getClass();
                }
                MutableSnapshot mutableSnapshot4 = nestedMutableSnapshot.parent;
                SnapshotIdSet snapshotIdSet = nestedMutableSnapshot.previousIds;
                mutableSnapshot4.getClass();
                synchronized (obj) {
                    mutableSnapshot4.previousIds = mutableSnapshot4.previousIds.or(snapshotIdSet);
                    MutableSnapshot mutableSnapshot5 = nestedMutableSnapshot.parent;
                    int[] iArr2 = nestedMutableSnapshot.previousPinnedSnapshots;
                    mutableSnapshot5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = mutableSnapshot5.previousPinnedSnapshots;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        mutableSnapshot5.previousPinnedSnapshots = iArr2;
                    }
                }
                nestedMutableSnapshot.applied = true;
                if (!nestedMutableSnapshot.deactivated) {
                    nestedMutableSnapshot.deactivated = true;
                    nestedMutableSnapshot.parent.nestedDeactivated$runtime();
                }
                return SnapshotApplyResult.Success.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void dispose() {
        if (this.disposed) {
            return;
        }
        super.dispose();
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.nestedDeactivated$runtime();
    }
}
