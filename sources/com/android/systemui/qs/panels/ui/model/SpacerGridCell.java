package com.android.systemui.qs.panels.ui.model;

import androidx.compose.foundation.lazy.grid.GridItemSpan;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SpacerGridCell implements GridCell {
    public int row;
    public long span;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpacerGridCell) {
            SpacerGridCell spacerGridCell = (SpacerGridCell) obj;
            return this.row == spacerGridCell.row && this.span == spacerGridCell.span;
        }
        return false;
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

    public final int hashCode() {
        return Long.hashCode(this.span) + (Integer.hashCode(this.row) * 31);
    }

    public final String toString() {
        return "SpacerGridCell(row=" + this.row + ", span=" + GridItemSpan.m156toStringimpl(this.span) + ")";
    }
}
