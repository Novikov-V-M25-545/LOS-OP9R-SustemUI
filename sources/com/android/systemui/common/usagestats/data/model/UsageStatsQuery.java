package com.android.systemui.common.usagestats.data.model;

import android.os.UserHandle;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UsageStatsQuery {
    public long endTime;
    public List packageNames;
    public long startTime;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UsageStatsQuery)) {
            return false;
        }
        UsageStatsQuery usageStatsQuery = (UsageStatsQuery) obj;
        return Intrinsics.areEqual(this.user, usageStatsQuery.user) && this.startTime == usageStatsQuery.startTime && this.endTime == usageStatsQuery.endTime && Intrinsics.areEqual(this.packageNames, usageStatsQuery.packageNames);
    }

    public final int hashCode() {
        return this.packageNames.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.user.hashCode() * 31, 31, this.startTime), 31, this.endTime);
    }

    public final String toString() {
        return "UsageStatsQuery(user=" + this.user + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", packageNames=" + this.packageNames + ")";
    }
}
