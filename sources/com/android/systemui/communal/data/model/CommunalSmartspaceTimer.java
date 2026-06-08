package com.android.systemui.communal.data.model;

import android.widget.RemoteViews;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSmartspaceTimer {
    public long createdTimestampMillis;
    public RemoteViews remoteViews;
    public String smartspaceTargetId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalSmartspaceTimer)) {
            return false;
        }
        CommunalSmartspaceTimer communalSmartspaceTimer = (CommunalSmartspaceTimer) obj;
        return Intrinsics.areEqual(this.smartspaceTargetId, communalSmartspaceTimer.smartspaceTargetId) && this.createdTimestampMillis == communalSmartspaceTimer.createdTimestampMillis && Intrinsics.areEqual(this.remoteViews, communalSmartspaceTimer.remoteViews);
    }

    public final int hashCode() {
        return this.remoteViews.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.smartspaceTargetId.hashCode() * 31, 31, this.createdTimestampMillis);
    }

    public final String toString() {
        return "CommunalSmartspaceTimer(smartspaceTargetId=" + this.smartspaceTargetId + ", createdTimestampMillis=" + this.createdTimestampMillis + ", remoteViews=" + this.remoteViews + ")";
    }
}
