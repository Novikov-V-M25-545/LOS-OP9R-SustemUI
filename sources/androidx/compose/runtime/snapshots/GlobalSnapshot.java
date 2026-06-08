package androidx.compose.runtime.snapshots;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalSnapshot extends MutableSnapshot {
    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final SnapshotApplyResult apply() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void dispose() {
        synchronized (SnapshotKt.lock) {
            releasePinnedSnapshotLocked$runtime();
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void nestedActivated$runtime() {
        SnapshotStateMapKt.unsupported();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void nestedDeactivated$runtime() {
        SnapshotStateMapKt.unsupported();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void notifyObjectsInitialized$runtime() {
        SnapshotKt.advanceGlobalSnapshot(SnapshotKt.emptyLambda);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final MutableSnapshot takeNestedMutableSnapshot(Function1 function1, Function1 function12) {
        GlobalSnapshot$takeNestedMutableSnapshot$1$1 globalSnapshot$takeNestedMutableSnapshot$1$1 = new GlobalSnapshot$takeNestedMutableSnapshot$1$1();
        globalSnapshot$takeNestedMutableSnapshot$1$1.$actualReadObserver = function1;
        globalSnapshot$takeNestedMutableSnapshot$1$1.$actualWriteObserver = function12;
        VarHandle.storeStoreFence();
        SnapshotKt$$ExternalSyntheticLambda3 snapshotKt$$ExternalSyntheticLambda3 = new SnapshotKt$$ExternalSyntheticLambda3();
        snapshotKt$$ExternalSyntheticLambda3.f$0 = globalSnapshot$takeNestedMutableSnapshot$1$1;
        VarHandle.storeStoreFence();
        return (MutableSnapshot) ((Snapshot) SnapshotKt.advanceGlobalSnapshot(snapshotKt$$ExternalSyntheticLambda3));
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final Snapshot takeNestedSnapshot(Function1 function1) {
        GlobalSnapshot$takeNestedSnapshot$1$1 globalSnapshot$takeNestedSnapshot$1$1 = new GlobalSnapshot$takeNestedSnapshot$1$1();
        globalSnapshot$takeNestedSnapshot$1$1.$actualReadObserver = function1;
        VarHandle.storeStoreFence();
        SnapshotKt$$ExternalSyntheticLambda3 snapshotKt$$ExternalSyntheticLambda3 = new SnapshotKt$$ExternalSyntheticLambda3();
        snapshotKt$$ExternalSyntheticLambda3.f$0 = globalSnapshot$takeNestedSnapshot$1$1;
        VarHandle.storeStoreFence();
        return (ReadonlySnapshot) ((Snapshot) SnapshotKt.advanceGlobalSnapshot(snapshotKt$$ExternalSyntheticLambda3));
    }
}
