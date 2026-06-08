package com.android.systemui.qs.panels.ui.compose;

import android.view.DragEvent;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragAndDropStateKt$dragAndDropRemoveZone$target$1$1 implements DragAndDropTarget {
    public /* synthetic */ EditTileListState $dragAndDropState;
    public /* synthetic */ Function2 $onDrop;

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
        EditTileListState editTileListState = this.$dragAndDropState;
        SizedTile draggedCell = editTileListState.getDraggedCell();
        if (draggedCell == null) {
            return false;
        }
        this.$onDrop.invoke(((EditTileViewModel) draggedCell.getTile()).tileSpec, Boolean.valueOf(editTileListState.isDraggedCellRemovable()));
        editTileListState.draggedCell$delegate.setValue(null);
        editTileListState.m2525setDraggedPositionk4lQ0M(9205357640488583168L);
        editTileListState.dragType$delegate.setValue(null);
        editTileListState.regenerateGrid();
        return true;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onMoved(DragAndDropEvent dragAndDropEvent) {
        EditTileListState editTileListState = this.$dragAndDropState;
        DragEvent dragEvent = dragAndDropEvent.dragEvent;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        editTileListState.m2525setDraggedPositionk4lQ0M((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L));
    }
}
