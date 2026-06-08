package com.android.systemui.statusbar.notification.collection;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EntryWithDismissStats {
    public final int entryHashCode;
    public final String key;
    public final DismissedByUserStats stats;

    public EntryWithDismissStats(DismissedByUserStats dismissedByUserStats, String str, int i) {
        this.stats = dismissedByUserStats;
        this.key = str;
        this.entryHashCode = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryWithDismissStats)) {
            return false;
        }
        EntryWithDismissStats entryWithDismissStats = (EntryWithDismissStats) obj;
        return Intrinsics.areEqual(this.stats, entryWithDismissStats.stats) && Intrinsics.areEqual(this.key, entryWithDismissStats.key) && this.entryHashCode == entryWithDismissStats.entryHashCode;
    }

    public final int hashCode() {
        return Integer.hashCode(this.entryHashCode) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.stats.hashCode() * 31, this.key, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntryWithDismissStats(_entry=null, stats=");
        sb.append(this.stats);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", entryHashCode=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.entryHashCode, ")");
    }
}
