package com.android.systemui.communal.data.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalMediaModel implements Diffable {
    public static final CommunalMediaModel INACTIVE = new CommunalMediaModel(0, false);
    public final long createdTimestampMillis;
    public final boolean hasAnyMedia;

    public CommunalMediaModel(long j, boolean z) {
        this.hasAnyMedia = z;
        this.createdTimestampMillis = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalMediaModel)) {
            return false;
        }
        CommunalMediaModel communalMediaModel = (CommunalMediaModel) obj;
        return this.hasAnyMedia == communalMediaModel.hasAnyMedia && this.createdTimestampMillis == communalMediaModel.createdTimestampMillis;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdTimestampMillis) + (Boolean.hashCode(this.hasAnyMedia) * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        CommunalMediaModel communalMediaModel = (CommunalMediaModel) diffable;
        boolean z = communalMediaModel.hasAnyMedia;
        boolean z2 = this.hasAnyMedia;
        if (z2 != z) {
            tableRowLogger.logChange("isMediaActive", z2);
        }
        long j = communalMediaModel.createdTimestampMillis;
        long j2 = this.createdTimestampMillis;
        if (j2 != j) {
            tableRowLogger.logChange("mediaCreationTimestamp", String.valueOf(j2));
        }
    }

    public final String toString() {
        return "CommunalMediaModel(hasAnyMedia=" + this.hasAnyMedia + ", createdTimestampMillis=" + this.createdTimestampMillis + ")";
    }
}
