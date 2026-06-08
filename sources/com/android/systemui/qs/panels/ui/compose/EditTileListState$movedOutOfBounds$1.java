package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileListState$movedOutOfBounds$1 implements Predicate {
    public /* synthetic */ SizedTile $draggedTile;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        GridCell gridCell = (GridCell) obj;
        return (gridCell instanceof TileGridCell) && ((TileGridCell) gridCell).tile.tileSpec.equals(((EditTileViewModel) this.$draggedTile.getTile()).tileSpec);
    }
}
