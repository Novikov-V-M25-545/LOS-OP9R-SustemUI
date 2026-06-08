package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DualSim implements Diffable {
    public SignalIconModel.Cellular primary;
    public int primarySubId;
    public SignalIconModel.Cellular secondary;
    public int secondarySubId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TableRowLoggerWithPrefix implements TableRowLogger {
        public final String prefix;
        public final TableRowLogger row;

        public TableRowLoggerWithPrefix(TableRowLogger tableRowLogger, String str) {
            this.row = tableRowLogger;
            this.prefix = str;
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public final void logChange(String str, String str2) {
            this.row.logChange(this.prefix + "." + str, str2);
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public final void logChange(String str, boolean z) {
            this.row.logChange(this.prefix + "." + str, z);
        }

        @Override // com.android.systemui.log.table.TableRowLogger
        public final void logChange(int i, String str) {
            this.row.logChange(i, this.prefix + "." + str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualSim)) {
            return false;
        }
        DualSim dualSim = (DualSim) obj;
        return this.primarySubId == dualSim.primarySubId && this.secondarySubId == dualSim.secondarySubId && Intrinsics.areEqual(this.primary, dualSim.primary) && Intrinsics.areEqual(this.secondary, dualSim.secondary);
    }

    public final int hashCode() {
        return this.secondary.hashCode() + ((this.primary.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.secondarySubId, Integer.hashCode(this.primarySubId) * 31, 31)) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange(this.primarySubId, "primarySubId");
        tableRowLogger.logChange(this.secondarySubId, "secondarySubId");
        this.primary.logFully(new TableRowLoggerWithPrefix(tableRowLogger, "primary"));
        this.secondary.logFully(new TableRowLoggerWithPrefix(tableRowLogger, "secondary"));
    }

    public final String toString() {
        int i = this.primarySubId;
        int i2 = this.secondarySubId;
        SignalIconModel.Cellular cellular = this.primary;
        SignalIconModel.Cellular cellular2 = this.secondary;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "DualSim(primarySubId=", ", secondarySubId=", ", primary=");
        sbM.append(cellular);
        sbM.append(", secondary=");
        sbM.append(cellular2);
        sbM.append(")");
        return sbM.toString();
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(DualSim dualSim, TableRowLogger tableRowLogger) {
        if (!Intrinsics.areEqual(dualSim, this)) {
            logFull(tableRowLogger);
            return;
        }
        int i = this.primarySubId;
        if (i != dualSim.primarySubId) {
            tableRowLogger.logChange(i, "primarySubId");
        }
        int i2 = this.secondarySubId;
        if (i2 != dualSim.secondarySubId) {
            tableRowLogger.logChange(i2, "secondarySubId");
        }
        this.primary.logPartial(dualSim.primary, new TableRowLoggerWithPrefix(tableRowLogger, "primary"));
        this.secondary.logPartial(dualSim.secondary, new TableRowLoggerWithPrefix(tableRowLogger, "secondary"));
    }
}
