package com.android.systemui.statusbar.pipeline.shared.ui.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.util.DumpUtilsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisibilityModel implements Diffable {
    public final boolean shouldAnimateChange;
    public final int visibility;

    public VisibilityModel(int i, boolean z) {
        this.visibility = i;
        this.shouldAnimateChange = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibilityModel)) {
            return false;
        }
        VisibilityModel visibilityModel = (VisibilityModel) obj;
        return this.visibility == visibilityModel.visibility && this.shouldAnimateChange == visibilityModel.shouldAnimateChange;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldAnimateChange) + (Integer.hashCode(this.visibility) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        VisibilityModel visibilityModel = (VisibilityModel) diffable;
        int i = visibilityModel.visibility;
        int i2 = this.visibility;
        if (i2 != i) {
            tableRowLogger.logChange("vis", DumpUtilsKt.visibilityString(i2));
        }
        boolean z = visibilityModel.shouldAnimateChange;
        boolean z2 = this.shouldAnimateChange;
        if (z2 != z) {
            tableRowLogger.logChange("animate", z2);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("vis", DumpUtilsKt.visibilityString(this.visibility));
        tableRowLogger.logChange("animate", this.shouldAnimateChange);
    }

    public final String toString() {
        return "VisibilityModel(visibility=" + this.visibility + ", shouldAnimateChange=" + this.shouldAnimateChange + ")";
    }
}
