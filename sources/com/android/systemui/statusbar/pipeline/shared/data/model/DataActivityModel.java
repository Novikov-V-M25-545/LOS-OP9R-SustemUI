package com.android.systemui.statusbar.pipeline.shared.data.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataActivityModel implements Diffable {
    public final boolean hasActivityIn;
    public final boolean hasActivityOut;

    public DataActivityModel(boolean z, boolean z2) {
        this.hasActivityIn = z;
        this.hasActivityOut = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataActivityModel)) {
            return false;
        }
        DataActivityModel dataActivityModel = (DataActivityModel) obj;
        return this.hasActivityIn == dataActivityModel.hasActivityIn && this.hasActivityOut == dataActivityModel.hasActivityOut;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasActivityOut) + (Boolean.hashCode(this.hasActivityIn) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        DataActivityModel dataActivityModel = (DataActivityModel) diffable;
        boolean z = dataActivityModel.hasActivityIn;
        boolean z2 = this.hasActivityIn;
        if (z != z2) {
            tableRowLogger.logChange("in", z2);
        }
        boolean z3 = dataActivityModel.hasActivityOut;
        boolean z4 = this.hasActivityOut;
        if (z3 != z4) {
            tableRowLogger.logChange("out", z4);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("in", this.hasActivityIn);
        tableRowLogger.logChange("out", this.hasActivityOut);
    }

    public final String toString() {
        return "DataActivityModel(hasActivityIn=" + this.hasActivityIn + ", hasActivityOut=" + this.hasActivityOut + ")";
    }
}
