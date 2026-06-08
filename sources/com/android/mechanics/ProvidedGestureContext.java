package com.android.mechanics;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.mechanics.spec.InputDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ProvidedGestureContext implements MutableDragOffsetGestureContext {
    public final ParcelableSnapshotMutableState direction$delegate;
    public final ParcelableSnapshotMutableFloatState dragOffset$delegate = new ParcelableSnapshotMutableFloatState(0.0f);

    public ProvidedGestureContext(InputDirection inputDirection) {
        this.direction$delegate = SnapshotStateKt.mutableStateOf$default(inputDirection);
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final InputDirection getDirection() {
        return (InputDirection) this.direction$delegate.getValue();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final float getDragOffset() {
        return this.dragOffset$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final void setDragOffset(float f) {
        this.dragOffset$delegate.setFloatValue(f);
    }
}
