package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SnapshotApplyResult {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Failure extends SnapshotApplyResult {
        public final MutableSnapshot snapshot;

        public Failure(MutableSnapshot mutableSnapshot) {
            this.snapshot = mutableSnapshot;
        }

        @Override // androidx.compose.runtime.snapshots.SnapshotApplyResult
        public final void check() throws SnapshotApplyConflictException {
            MutableSnapshot mutableSnapshot = this.snapshot;
            mutableSnapshot.dispose();
            throw new SnapshotApplyConflictException(mutableSnapshot);
        }
    }

    public abstract void check();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Success extends SnapshotApplyResult {
        public static final Success INSTANCE = new Success();

        @Override // androidx.compose.runtime.snapshots.SnapshotApplyResult
        public final void check() {
        }
    }
}
