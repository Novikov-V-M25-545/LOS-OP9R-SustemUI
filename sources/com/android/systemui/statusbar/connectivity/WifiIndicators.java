package com.android.systemui.statusbar.connectivity;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiIndicators {
    public boolean activityIn;
    public boolean activityOut;
    public String description;
    public boolean enabled;
    public IconState qsIcon;
    public IconState statusIcon;
    public String statusLabel;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiIndicators)) {
            return false;
        }
        WifiIndicators wifiIndicators = (WifiIndicators) obj;
        return this.enabled == wifiIndicators.enabled && this.statusIcon.equals(wifiIndicators.statusIcon) && Intrinsics.areEqual(this.qsIcon, wifiIndicators.qsIcon) && this.activityIn == wifiIndicators.activityIn && this.activityOut == wifiIndicators.activityOut && Intrinsics.areEqual(this.description, wifiIndicators.description) && Intrinsics.areEqual(this.statusLabel, wifiIndicators.statusLabel);
    }

    public final int hashCode() {
        int iHashCode = (this.statusIcon.hashCode() + (Boolean.hashCode(this.enabled) * 31)) * 31;
        IconState iconState = this.qsIcon;
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (iconState == null ? 0 : iconState.hashCode())) * 31, 31, this.activityIn), 31, this.activityOut);
        String str = this.description;
        int iM2 = TransitionData$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, false);
        String str2 = this.statusLabel;
        return iM2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WifiIndicators[enabled=");
        sb.append(this.enabled);
        sb.append(",statusIcon=");
        sb.append(this.statusIcon.toString());
        sb.append(",qsIcon=");
        IconState iconState = this.qsIcon;
        sb.append(iconState != null ? iconState.toString() : "");
        sb.append(",activityIn=");
        sb.append(this.activityIn);
        sb.append(",activityOut=");
        sb.append(this.activityOut);
        sb.append(",qsDescription=");
        sb.append(this.description);
        sb.append(",isTransient=false,statusLabel=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sb, this.statusLabel, ']');
    }
}
