package com.android.mechanics;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.mechanics.spec.InputDirection;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DistanceGestureContext implements MutableDragOffsetGestureContext {
    public final ParcelableSnapshotMutableFloatState _directionChangeSlop$delegate;
    public final ParcelableSnapshotMutableFloatState _dragOffset$delegate;
    public final ParcelableSnapshotMutableState direction$delegate;
    public final ParcelableSnapshotMutableFloatState furthestDragOffset$delegate;

    public DistanceGestureContext(float f, InputDirection inputDirection) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException(("directionChangeSlop must be greater than 0, was " + f).toString());
        }
        this.direction$delegate = SnapshotStateKt.mutableStateOf$default(inputDirection);
        this.furthestDragOffset$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
        this._dragOffset$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
        this._directionChangeSlop$delegate = new ParcelableSnapshotMutableFloatState(f);
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final InputDirection getDirection() {
        return (InputDirection) this.direction$delegate.getValue();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final float getDragOffset() {
        return this._dragOffset$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final void setDragOffset(float f) {
        InputDirection inputDirection;
        this._dragOffset$delegate.setFloatValue(f);
        int iOrdinal = getDirection().ordinal();
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this._directionChangeSlop$delegate;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = this.furthestDragOffset$delegate;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (parcelableSnapshotMutableFloatState2.getFloatValue() - f > parcelableSnapshotMutableFloatState.getFloatValue()) {
                setFurthestDragOffset(f);
                inputDirection = InputDirection.Min;
            } else {
                setFurthestDragOffset(Math.max(f, parcelableSnapshotMutableFloatState2.getFloatValue()));
                inputDirection = InputDirection.Max;
            }
        } else if (f - parcelableSnapshotMutableFloatState2.getFloatValue() > parcelableSnapshotMutableFloatState.getFloatValue()) {
            setFurthestDragOffset(f);
            inputDirection = InputDirection.Max;
        } else {
            setFurthestDragOffset(Math.min(f, parcelableSnapshotMutableFloatState2.getFloatValue()));
            inputDirection = InputDirection.Min;
        }
        this.direction$delegate.setValue(inputDirection);
    }

    public final void setFurthestDragOffset(float f) {
        this.furthestDragOffset$delegate.setFloatValue(f);
    }
}
