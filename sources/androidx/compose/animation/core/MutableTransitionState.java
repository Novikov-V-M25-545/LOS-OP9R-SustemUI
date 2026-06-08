package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MutableTransitionState {
    public final ParcelableSnapshotMutableState currentState$delegate;
    public ParcelableSnapshotMutableState isRunning$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
    public final ParcelableSnapshotMutableState targetState$delegate;

    public MutableTransitionState(Object obj) {
        this.currentState$delegate = SnapshotStateKt.mutableStateOf$default(obj);
        this.targetState$delegate = SnapshotStateKt.mutableStateOf$default(obj);
    }

    public final boolean isIdle() {
        return Intrinsics.areEqual(this.currentState$delegate.getValue(), this.targetState$delegate.getValue()) && !((Boolean) this.isRunning$delegate.getValue()).booleanValue();
    }

    public final void setTargetState(Object obj) {
        this.targetState$delegate.setValue(obj);
    }
}
