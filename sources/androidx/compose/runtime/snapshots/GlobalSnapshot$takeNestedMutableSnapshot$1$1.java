package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalSnapshot$takeNestedMutableSnapshot$1$1 implements Function1 {
    public /* synthetic */ Function1 $actualReadObserver;
    public /* synthetic */ Function1 $actualWriteObserver;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        SnapshotIdSet snapshotIdSet = (SnapshotIdSet) obj;
        synchronized (SnapshotKt.lock) {
            j = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = ((long) 1) + j;
        }
        return new MutableSnapshot(j, snapshotIdSet, this.$actualReadObserver, this.$actualWriteObserver);
    }
}
