package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntRect;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridDragDropState {
    public GridDragDropStateV2 dragDropState;

    public final void onDragInterrupted() {
        GridDragDropStateV2 gridDragDropStateV2 = this.dragDropState;
        ContentListState contentListState = gridDragDropStateV2.contentListState;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = gridDragDropStateV2.isDraggingToRemove$delegate;
        if (gridDragDropStateV2.getDraggingItemKey() != null) {
            if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                ListIterator listIterator = contentListState.list.listIterator();
                int i = 0;
                while (true) {
                    StateListIterator stateListIterator = (StateListIterator) listIterator;
                    if (!stateListIterator.hasNext()) {
                        i = -1;
                        break;
                    } else if (Intrinsics.areEqual(((CommunalContentModel) stateListIterator.next()).getKey(), gridDragDropStateV2.getDraggingItemKey())) {
                        break;
                    } else {
                        i++;
                    }
                }
                contentListState.onRemove(i);
                parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                gridDragDropStateV2.updateDragPositionForRemove.invoke(IntRect.Zero);
            }
            gridDragDropStateV2.contentListState.onSaveList(null, null, null);
            gridDragDropStateV2.draggingItemKey$delegate.setValue(null);
        }
        gridDragDropStateV2.previousTargetItemKey = null;
        gridDragDropStateV2.draggingItemDraggedDelta$delegate.setValue(Offset.m379boximpl(0L));
        gridDragDropStateV2.draggingItemInitialOffset$delegate.setValue(Offset.m379boximpl(0L));
        gridDragDropStateV2.currentDragPositionOnScreen$delegate.setValue(Offset.m379boximpl(0L));
        gridDragDropStateV2.draggingItemWhileScrolling$delegate.setValue(null);
        SnapshotStateList snapshotStateList = contentListState.list;
        if (snapshotStateList.isEmpty() || !(CollectionsKt.last(snapshotStateList) instanceof CommunalContentModel.Spacer)) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeLast(snapshotStateList);
    }
}
