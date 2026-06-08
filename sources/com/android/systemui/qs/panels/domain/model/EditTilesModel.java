package com.android.systemui.qs.panels.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTilesModel {
    public List customTiles;
    public List stockTiles;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTilesModel)) {
            return false;
        }
        EditTilesModel editTilesModel = (EditTilesModel) obj;
        return Intrinsics.areEqual(this.stockTiles, editTilesModel.stockTiles) && Intrinsics.areEqual(this.customTiles, editTilesModel.customTiles);
    }

    public final int hashCode() {
        return this.customTiles.hashCode() + (this.stockTiles.hashCode() * 31);
    }

    public final String toString() {
        return "EditTilesModel(stockTiles=" + this.stockTiles + ", customTiles=" + this.customTiles + ")";
    }
}
