package com.android.systemui.statusbar.chips.notification.domain.model;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationChipModel {
    public String appName;
    public long creationTime;
    public InstanceId instanceId;
    public boolean isAppVisible;
    public String key;
    public Long lastAppVisibleTime;
    public String packageName;
    public PromotedNotificationContentModels promotedContent;
    public StatusBarIconView statusBarChipIconView;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationChipModel)) {
            return false;
        }
        NotificationChipModel notificationChipModel = (NotificationChipModel) obj;
        return Intrinsics.areEqual(this.key, notificationChipModel.key) && Intrinsics.areEqual(this.appName, notificationChipModel.appName) && Intrinsics.areEqual(this.packageName, notificationChipModel.packageName) && Intrinsics.areEqual(this.statusBarChipIconView, notificationChipModel.statusBarChipIconView) && Intrinsics.areEqual(this.promotedContent, notificationChipModel.promotedContent) && this.creationTime == notificationChipModel.creationTime && this.isAppVisible == notificationChipModel.isAppVisible && Intrinsics.areEqual(this.lastAppVisibleTime, notificationChipModel.lastAppVisibleTime) && Intrinsics.areEqual(this.instanceId, notificationChipModel.instanceId);
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, this.appName, 31), this.packageName, 31);
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        int iM2 = TransitionData$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((this.promotedContent.hashCode() + ((iM + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31)) * 31, 31, this.creationTime), 31, this.isAppVisible);
        Long l = this.lastAppVisibleTime;
        int iHashCode = (iM2 + (l == null ? 0 : l.hashCode())) * 31;
        InstanceId instanceId = this.instanceId;
        return iHashCode + (instanceId != null ? instanceId.hashCode() : 0);
    }

    public final String toString() {
        String str = this.key;
        String str2 = this.appName;
        String str3 = this.packageName;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
        long j = this.creationTime;
        boolean z = this.isAppVisible;
        Long l = this.lastAppVisibleTime;
        InstanceId instanceId = this.instanceId;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("NotificationChipModel(key=", str, ", appName=", str2, ", packageName=");
        sbM.append(str3);
        sbM.append(", statusBarChipIconView=");
        sbM.append(statusBarIconView);
        sbM.append(", promotedContent=");
        sbM.append(promotedNotificationContentModels);
        sbM.append(", creationTime=");
        sbM.append(j);
        sbM.append(", isAppVisible=");
        sbM.append(z);
        sbM.append(", lastAppVisibleTime=");
        sbM.append(l);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(")");
        return sbM.toString();
    }
}
