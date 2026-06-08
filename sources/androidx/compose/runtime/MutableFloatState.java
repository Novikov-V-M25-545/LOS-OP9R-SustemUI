package androidx.compose.runtime;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MutableFloatState extends FloatState, MutableState {
    @Override // androidx.compose.runtime.MutableState
    default void setValue(Object obj) {
        ((ParcelableSnapshotMutableFloatState) this).setFloatValue(((Number) obj).floatValue());
    }

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    default Float getValue() {
        return Float.valueOf(((ParcelableSnapshotMutableFloatState) this).getFloatValue());
    }
}
