package androidx.compose.runtime;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MutableLongState extends MutableState, State {
    @Override // androidx.compose.runtime.State
    default Object getValue() {
        return Long.valueOf(((ParcelableSnapshotMutableLongState) this).getLongValue());
    }

    @Override // androidx.compose.runtime.MutableState
    default void setValue(Object obj) {
        ((ParcelableSnapshotMutableLongState) this).setLongValue(((Number) obj).longValue());
    }
}
