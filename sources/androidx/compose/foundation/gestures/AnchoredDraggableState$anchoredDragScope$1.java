package androidx.compose.foundation.gestures;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$anchoredDragScope$1 {
    public float distance;
    public Object leftBound;
    public Object rightBound;
    public /* synthetic */ AnchoredDraggableState this$0;

    public final void dragTo(float f, float f2) {
        AnchoredDraggableState anchoredDraggableState = this.this$0;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.offset$delegate;
        float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
        parcelableSnapshotMutableFloatState.setFloatValue(f);
        anchoredDraggableState.lastVelocity$delegate.setFloatValue(f2);
        if (Float.isNaN(floatValue)) {
            return;
        }
        boolean z = f >= floatValue;
        DefaultDraggableAnchors anchors = anchoredDraggableState.getAnchors();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = anchoredDraggableState.currentValue$delegate;
        if (parcelableSnapshotMutableFloatState.getFloatValue() == anchors.positionOf(parcelableSnapshotMutableState.getValue())) {
            Object objClosestAnchor = anchoredDraggableState.getAnchors().closestAnchor(parcelableSnapshotMutableFloatState.getFloatValue() + (z ? 1.0f : -1.0f), z);
            if (objClosestAnchor == null) {
                objClosestAnchor = parcelableSnapshotMutableState.getValue();
            }
            if (z) {
                this.leftBound = parcelableSnapshotMutableState.getValue();
                this.rightBound = objClosestAnchor;
            } else {
                this.leftBound = objClosestAnchor;
                this.rightBound = parcelableSnapshotMutableState.getValue();
            }
        } else {
            Object objClosestAnchor2 = anchoredDraggableState.getAnchors().closestAnchor(parcelableSnapshotMutableFloatState.getFloatValue(), false);
            if (objClosestAnchor2 == null) {
                objClosestAnchor2 = parcelableSnapshotMutableState.getValue();
            }
            Object objClosestAnchor3 = anchoredDraggableState.getAnchors().closestAnchor(parcelableSnapshotMutableFloatState.getFloatValue(), true);
            if (objClosestAnchor3 == null) {
                objClosestAnchor3 = parcelableSnapshotMutableState.getValue();
            }
            this.leftBound = objClosestAnchor2;
            this.rightBound = objClosestAnchor3;
        }
        DefaultDraggableAnchors anchors2 = anchoredDraggableState.getAnchors();
        Object obj = this.leftBound;
        obj.getClass();
        float fPositionOf = anchors2.positionOf(obj);
        DefaultDraggableAnchors anchors3 = anchoredDraggableState.getAnchors();
        Object obj2 = this.rightBound;
        obj2.getClass();
        this.distance = Math.abs(fPositionOf - anchors3.positionOf(obj2));
        if (Math.abs(parcelableSnapshotMutableFloatState.getFloatValue() - anchoredDraggableState.getAnchors().positionOf(parcelableSnapshotMutableState.getValue())) >= this.distance / 2.0f) {
            Object value = z ? this.rightBound : this.leftBound;
            if (value == null) {
                value = parcelableSnapshotMutableState.getValue();
            }
            anchoredDraggableState.confirmValueChange.getClass();
            anchoredDraggableState.setCurrentValue(value);
        }
    }
}
