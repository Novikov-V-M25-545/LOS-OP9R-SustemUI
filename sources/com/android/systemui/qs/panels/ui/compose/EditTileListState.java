package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.geometry.Offset;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.shared.model.TileRowKt;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCellKt$$ExternalSyntheticLambda0;
import com.android.systemui.qs.panels.ui.viewmodel.AvailableEditActions;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileListState implements DragAndDropState {
    public SnapshotStateList _tiles;
    public int columns;
    public ParcelableSnapshotMutableState dragType$delegate;
    public ParcelableSnapshotMutableState draggedCell$delegate;
    public ParcelableSnapshotMutableState draggedPosition$delegate;
    public int largeTilesSpan;
    public Set largeTilesSpecs;
    public SnapshotStateList tiles;

    public final boolean getDragInProgress() {
        return getDraggedCell() != null;
    }

    public final SizedTile getDraggedCell() {
        return (SizedTile) this.draggedCell$delegate.getValue();
    }

    public final int indexOf(TileSpec tileSpec) {
        int i = 0;
        for (GridCell gridCell : this._tiles) {
            if ((gridCell instanceof TileGridCell) && Intrinsics.areEqual(((TileGridCell) gridCell).tile.tileSpec, tileSpec)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean isDraggedCellRemovable() {
        EditTileViewModel editTileViewModel;
        if (((DragType) this.dragType$delegate.getValue()) == DragType.Add) {
            return true;
        }
        SizedTile draggedCell = getDraggedCell();
        return (draggedCell == null || (editTileViewModel = (EditTileViewModel) draggedCell.getTile()) == null) ? false : editTileViewModel.availableEditActions.contains(AvailableEditActions.REMOVE);
    }

    public final void regenerateGrid() {
        SnapshotStateList snapshotStateList = this._tiles;
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = snapshotStateList.listIterator();
        while (true) {
            StateListIterator stateListIterator = (StateListIterator) listIterator;
            if (!stateListIterator.hasNext()) {
                int i = this.columns;
                SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1SplitInRowsSequence = TileRowKt.splitInRowsSequence(i, arrayList);
                TileGridCellKt$$ExternalSyntheticLambda0 tileGridCellKt$$ExternalSyntheticLambda0 = new TileGridCellKt$$ExternalSyntheticLambda0();
                tileGridCellKt$$ExternalSyntheticLambda0.f$0 = 0;
                tileGridCellKt$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                List list = SequencesKt.toList(SequencesKt.flatMapIndexedIterable(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1SplitInRowsSequence, tileGridCellKt$$ExternalSyntheticLambda0));
                snapshotStateList.clear();
                snapshotStateList.addAll(list);
                return;
            }
            Object next = stateListIterator.next();
            if (next instanceof TileGridCell) {
                arrayList.add(next);
            }
        }
    }

    /* JADX INFO: renamed from: setDraggedPosition-k-4lQ0M, reason: not valid java name */
    public final void m2525setDraggedPositionk4lQ0M(long j) {
        this.draggedPosition$delegate.setValue(Offset.m379boximpl(j));
    }

    public final List tileSpecs() {
        SnapshotStateList snapshotStateList = this._tiles;
        ArrayList arrayList = new ArrayList();
        for (Object obj : snapshotStateList) {
            if (obj instanceof TileGridCell) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((TileGridCell) obj2).tile.tileSpec);
        }
        return arrayList2;
    }

    public final List toGridCells(List list, Set set) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EditTileViewModel editTileViewModel = (EditTileViewModel) it.next();
            arrayList.add(new SizedTileImpl(set.contains(editTileViewModel.tileSpec) ? this.largeTilesSpan : 1, editTileViewModel));
        }
        int i = this.columns;
        SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1SplitInRowsSequence = TileRowKt.splitInRowsSequence(i, arrayList);
        TileGridCellKt$$ExternalSyntheticLambda0 tileGridCellKt$$ExternalSyntheticLambda0 = new TileGridCellKt$$ExternalSyntheticLambda0();
        tileGridCellKt$$ExternalSyntheticLambda0.f$0 = 0;
        tileGridCellKt$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        return SequencesKt.toList(SequencesKt.flatMapIndexedIterable(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1SplitInRowsSequence, tileGridCellKt$$ExternalSyntheticLambda0));
    }
}
