package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Snapshot snapshot = (Snapshot) this.f$0.invoke((SnapshotIdSet) obj);
        synchronized (SnapshotKt.lock) {
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(snapshot.getSnapshotId());
        }
        return snapshot;
    }
}
