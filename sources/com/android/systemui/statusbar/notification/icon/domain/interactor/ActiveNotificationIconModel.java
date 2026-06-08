package com.android.systemui.statusbar.notification.icon.domain.interactor;

import android.graphics.drawable.Icon;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationIconModel {
    public final Icon aodIcon;
    public final String groupKey;
    public final boolean isAmbient;
    public final String notifKey;
    public final Icon shelfIcon;
    public final Icon statusBarIcon;

    public ActiveNotificationIconModel(String str, String str2, Icon icon, Icon icon2, Icon icon3, boolean z) {
        this.notifKey = str;
        this.groupKey = str2;
        this.shelfIcon = icon;
        this.statusBarIcon = icon2;
        this.aodIcon = icon3;
        this.isAmbient = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationIconModel)) {
            return false;
        }
        ActiveNotificationIconModel activeNotificationIconModel = (ActiveNotificationIconModel) obj;
        return Intrinsics.areEqual(this.notifKey, activeNotificationIconModel.notifKey) && Intrinsics.areEqual(this.groupKey, activeNotificationIconModel.groupKey) && Intrinsics.areEqual(this.shelfIcon, activeNotificationIconModel.shelfIcon) && Intrinsics.areEqual(this.statusBarIcon, activeNotificationIconModel.statusBarIcon) && Intrinsics.areEqual(this.aodIcon, activeNotificationIconModel.aodIcon) && this.isAmbient == activeNotificationIconModel.isAmbient;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.notifKey.hashCode() * 31, this.groupKey, 31);
        Icon icon = this.shelfIcon;
        int iHashCode = (iM + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.statusBarIcon;
        int iHashCode2 = (iHashCode + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.aodIcon;
        return Boolean.hashCode(this.isAmbient) + ((iHashCode2 + (icon3 != null ? icon3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Icon icon = this.shelfIcon;
        Icon icon2 = this.statusBarIcon;
        Icon icon3 = this.aodIcon;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("ActiveNotificationIconModel(notifKey=", this.notifKey, ", groupKey=", this.groupKey, ", shelfIcon=");
        sbM.append(icon);
        sbM.append(", statusBarIcon=");
        sbM.append(icon2);
        sbM.append(", aodIcon=");
        sbM.append(icon3);
        sbM.append(", isAmbient=");
        sbM.append(this.isAmbient);
        sbM.append(")");
        return sbM.toString();
    }
}
