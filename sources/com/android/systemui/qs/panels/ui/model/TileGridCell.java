package com.android.systemui.qs.panels.ui.model;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.shared.model.CategoryAndName;
import com.android.systemui.qs.shared.model.TileCategory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileGridCell implements GridCell, SizedTile, CategoryAndName {
    public final int column;
    public final String key;
    public final int row;
    public final long span;
    public final EditTileViewModel tile;
    public final int width;

    public TileGridCell(EditTileViewModel editTileViewModel, int i, int i2, long j, int i3) {
        this.tile = editTileViewModel;
        this.row = i;
        this.width = i2;
        this.span = j;
        this.column = i3;
        this.key = editTileViewModel.tileSpec.getSpec() + "-" + i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TileGridCell) {
            TileGridCell tileGridCell = (TileGridCell) obj;
            if (Intrinsics.areEqual(this.tile, tileGridCell.tile) && this.row == tileGridCell.row && this.width == tileGridCell.width && this.span == tileGridCell.span && this.column == tileGridCell.column) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public final TileCategory getCategory() {
        return this.tile.category;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public final String getName() {
        return this.tile.label.text;
    }

    @Override // com.android.systemui.qs.panels.ui.model.GridCell
    public final int getRow() {
        return this.row;
    }

    @Override // com.android.systemui.qs.panels.ui.model.GridCell
    /* JADX INFO: renamed from: getSpan-hRN5aJ8 */
    public final long mo2532getSpanhRN5aJ8() {
        return this.span;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public final Object getTile() {
        return this.tile;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Integer.hashCode(this.column) + Scale$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.width, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.row, this.tile.hashCode() * 31, 31), 31), 31, this.span);
    }

    public final String toString() {
        String strM156toStringimpl = GridItemSpan.m156toStringimpl(this.span);
        StringBuilder sb = new StringBuilder("TileGridCell(tile=");
        sb.append(this.tile);
        sb.append(", row=");
        sb.append(this.row);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", span=");
        sb.append(strM156toStringimpl);
        sb.append(", column=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.column, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TileGridCell(SizedTile sizedTile, int i, int i2) {
        EditTileViewModel editTileViewModel = (EditTileViewModel) sizedTile.getTile();
        int width = sizedTile.getWidth();
        this(editTileViewModel, i, width, LazyGridSpanKt.GridItemSpan(width), i2);
    }
}
