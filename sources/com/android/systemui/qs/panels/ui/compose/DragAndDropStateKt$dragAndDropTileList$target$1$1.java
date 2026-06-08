package com.android.systemui.qs.panels.ui.compose;

import android.view.DragEvent;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntRectKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragAndDropStateKt$dragAndDropTileList$target$1$1 implements DragAndDropTarget {
    public /* synthetic */ Function0 $contentOffset;
    public /* synthetic */ EditTileListState $dragAndDropState;
    public /* synthetic */ LazyGridState $gridState;
    public /* synthetic */ Function1 $onDrop;

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
        return onDropInternal();
    }

    public final boolean onDropInternal() {
        EditTileListState editTileListState = this.$dragAndDropState;
        SizedTile draggedCell = editTileListState.getDraggedCell();
        if (draggedCell == null) {
            return false;
        }
        this.$onDrop.invoke(((EditTileViewModel) draggedCell.getTile()).tileSpec);
        editTileListState.draggedCell$delegate.setValue(null);
        editTileListState.m2525setDraggedPositionk4lQ0M(9205357640488583168L);
        editTileListState.dragType$delegate.setValue(null);
        editTileListState.regenerateGrid();
        return true;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onEnded(DragAndDropEvent dragAndDropEvent) {
        onDropInternal();
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onExited(DragAndDropEvent dragAndDropEvent) {
        SizedTile draggedCell;
        EditTileListState editTileListState = this.$dragAndDropState;
        if (editTileListState.isDraggedCellRemovable() && (draggedCell = editTileListState.getDraggedCell()) != null) {
            SnapshotStateList snapshotStateList = editTileListState._tiles;
            EditTileListState$movedOutOfBounds$1 editTileListState$movedOutOfBounds$1 = new EditTileListState$movedOutOfBounds$1();
            editTileListState$movedOutOfBounds$1.$draggedTile = draggedCell;
            VarHandle.storeStoreFence();
            snapshotStateList.removeIf(editTileListState$movedOutOfBounds$1);
            editTileListState.m2525setDraggedPositionk4lQ0M(9205357640488583168L);
            editTileListState.regenerateGrid();
        }
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onMoved(DragAndDropEvent dragAndDropEvent) {
        Object next;
        int iIndexOf;
        DragEvent dragEvent = dragAndDropEvent.dragEvent;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dragEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(dragEvent.getY())) & 4294967295L);
        EditTileListState editTileListState = this.$dragAndDropState;
        editTileListState.m2525setDraggedPositionk4lQ0M(jFloatToRawIntBits);
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(jFloatToRawIntBits, ((Offset) this.$contentOffset.invoke()).packedValue);
        Iterator it = this.$gridState.getLayoutInfo().visibleItemsInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) next);
            if (IntRectKt.toRect(IntRectKt.m759IntRectVbeCjmY(lazyGridMeasuredItem.offset, lazyGridMeasuredItem.size)).m388containsk4lQ0M(jM383minusMKHz9U)) {
                break;
            }
        }
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) next;
        if (lazyGridItemInfo != null) {
            LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) lazyGridItemInfo;
            int i = lazyGridMeasuredItem2.index;
            boolean z = lazyGridMeasuredItem2.span != 1 && ((double) Float.intBitsToFloat((int) (jM383minusMKHz9U >> 32))) > (((double) ((int) (lazyGridMeasuredItem2.size >> 32))) * 0.5d) + ((double) ((int) (lazyGridMeasuredItem2.offset >> 32)));
            SnapshotStateList snapshotStateList = editTileListState._tiles;
            SizedTile draggedCell = editTileListState.getDraggedCell();
            if (draggedCell == null || (iIndexOf = editTileListState.indexOf(((EditTileViewModel) draggedCell.getTile()).tileSpec)) == i) {
                return;
            }
            if (z) {
                i++;
            }
            if (iIndexOf != -1) {
                GridCell gridCell = (GridCell) snapshotStateList.remove(iIndexOf);
                editTileListState.regenerateGrid();
                snapshotStateList.add(RangesKt.coerceIn(i, 0, snapshotStateList.size()), gridCell);
            } else {
                snapshotStateList.add(RangesKt.coerceIn(i, 0, snapshotStateList.size()), new TileGridCell(draggedCell, 0, 0));
            }
            editTileListState.regenerateGrid();
        }
    }
}
