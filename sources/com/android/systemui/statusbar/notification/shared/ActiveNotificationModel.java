package com.android.systemui.statusbar.notification.shared;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.KeyguardActiveUnlockModel$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationModel extends ActiveNotificationEntryModel {
    public Icon aodIcon;
    public String appName;
    public int bucket;
    public CallType callType;
    public PendingIntent contentIntent;
    public String groupKey;
    public InstanceId instanceId;
    public boolean isAmbient;
    public boolean isForegroundService;
    public boolean isGroupSummary;
    public boolean isLastMessageFromReply;
    public boolean isOngoingEvent;
    public boolean isPulsing;
    public boolean isRowDismissed;
    public boolean isSilent;
    public boolean isSuppressedFromStatusBar;
    public String key;
    public String packageName;
    public PromotedNotificationContentModels promotedContent;
    public boolean requestedPromotion;
    public Icon shelfIcon;
    public StatusBarIconView statusBarChipIconView;
    public Icon statusBarIcon;
    public NotifStyle$Messaging style;
    public int uid;
    public long whenTime;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationModel)) {
            return false;
        }
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) obj;
        return Intrinsics.areEqual(this.key, activeNotificationModel.key) && Intrinsics.areEqual(this.groupKey, activeNotificationModel.groupKey) && this.whenTime == activeNotificationModel.whenTime && this.isForegroundService == activeNotificationModel.isForegroundService && this.isOngoingEvent == activeNotificationModel.isOngoingEvent && this.isAmbient == activeNotificationModel.isAmbient && this.isRowDismissed == activeNotificationModel.isRowDismissed && this.isSilent == activeNotificationModel.isSilent && this.isLastMessageFromReply == activeNotificationModel.isLastMessageFromReply && this.isSuppressedFromStatusBar == activeNotificationModel.isSuppressedFromStatusBar && this.isPulsing == activeNotificationModel.isPulsing && Intrinsics.areEqual(this.aodIcon, activeNotificationModel.aodIcon) && Intrinsics.areEqual(this.shelfIcon, activeNotificationModel.shelfIcon) && Intrinsics.areEqual(this.statusBarIcon, activeNotificationModel.statusBarIcon) && Intrinsics.areEqual(this.statusBarChipIconView, activeNotificationModel.statusBarChipIconView) && this.uid == activeNotificationModel.uid && Intrinsics.areEqual(this.packageName, activeNotificationModel.packageName) && this.appName.equals(activeNotificationModel.appName) && Intrinsics.areEqual(this.contentIntent, activeNotificationModel.contentIntent) && Intrinsics.areEqual(this.instanceId, activeNotificationModel.instanceId) && this.isGroupSummary == activeNotificationModel.isGroupSummary && this.bucket == activeNotificationModel.bucket && this.callType == activeNotificationModel.callType && Intrinsics.areEqual(this.promotedContent, activeNotificationModel.promotedContent) && this.requestedPromotion == activeNotificationModel.requestedPromotion && Intrinsics.areEqual(this.style, activeNotificationModel.style);
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        String str = this.groupKey;
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.whenTime), 31, this.isForegroundService), 31, this.isOngoingEvent), 31, this.isAmbient), 31, this.isRowDismissed), 31, this.isSilent), 31, this.isLastMessageFromReply), 31, this.isSuppressedFromStatusBar), 31, this.isPulsing);
        Icon icon = this.aodIcon;
        int iHashCode2 = (iM + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.shelfIcon;
        int iHashCode3 = (iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.statusBarIcon;
        int iHashCode4 = (iHashCode3 + (icon3 == null ? 0 : icon3.hashCode())) * 31;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.uid, (iHashCode4 + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31, 31), this.packageName, 31), this.appName, 31);
        PendingIntent pendingIntent = this.contentIntent;
        int iHashCode5 = (iM2 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        InstanceId instanceId = this.instanceId;
        int iHashCode6 = (this.callType.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bucket, TransitionData$$ExternalSyntheticOutline0.m((iHashCode5 + (instanceId == null ? 0 : instanceId.hashCode())) * 31, 31, this.isGroupSummary), 31)) * 31;
        PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
        int iM3 = TransitionData$$ExternalSyntheticOutline0.m((iHashCode6 + (promotedNotificationContentModels == null ? 0 : promotedNotificationContentModels.hashCode())) * 31, 31, this.requestedPromotion);
        NotifStyle$Messaging notifStyle$Messaging = this.style;
        return iM3 + (notifStyle$Messaging != null ? notifStyle$Messaging.hashCode() : 0);
    }

    public final String toString() {
        String str = this.key;
        String str2 = this.groupKey;
        long j = this.whenTime;
        boolean z = this.isForegroundService;
        boolean z2 = this.isOngoingEvent;
        boolean z3 = this.isAmbient;
        boolean z4 = this.isRowDismissed;
        boolean z5 = this.isSilent;
        boolean z6 = this.isLastMessageFromReply;
        boolean z7 = this.isSuppressedFromStatusBar;
        boolean z8 = this.isPulsing;
        Icon icon = this.aodIcon;
        Icon icon2 = this.shelfIcon;
        Icon icon3 = this.statusBarIcon;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        int i = this.uid;
        String str3 = this.packageName;
        String str4 = this.appName;
        PendingIntent pendingIntent = this.contentIntent;
        InstanceId instanceId = this.instanceId;
        boolean z9 = this.isGroupSummary;
        int i2 = this.bucket;
        CallType callType = this.callType;
        PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
        boolean z10 = this.requestedPromotion;
        NotifStyle$Messaging notifStyle$Messaging = this.style;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("ActiveNotificationModel(key=", str, ", groupKey=", str2, ", whenTime=");
        sbM.append(j);
        sbM.append(", isForegroundService=");
        sbM.append(z);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", isOngoingEvent=", ", isAmbient=", sbM, z2, z3);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", isRowDismissed=", ", isSilent=", sbM, z4, z5);
        KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", isLastMessageFromReply=", ", isSuppressedFromStatusBar=", sbM, z6, z7);
        sbM.append(", isPulsing=");
        sbM.append(z8);
        sbM.append(", aodIcon=");
        sbM.append(icon);
        sbM.append(", shelfIcon=");
        sbM.append(icon2);
        sbM.append(", statusBarIcon=");
        sbM.append(icon3);
        sbM.append(", statusBarChipIconView=");
        sbM.append(statusBarIconView);
        sbM.append(", uid=");
        sbM.append(i);
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, ", packageName=", str3, ", appName=", str4);
        sbM.append(", contentIntent=");
        sbM.append(pendingIntent);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(", isGroupSummary=");
        sbM.append(z9);
        sbM.append(", bucket=");
        sbM.append(i2);
        sbM.append(", callType=");
        sbM.append(callType);
        sbM.append(", promotedContent=");
        sbM.append(promotedNotificationContentModels);
        sbM.append(", requestedPromotion=");
        sbM.append(z10);
        sbM.append(", style=");
        sbM.append(notifStyle$Messaging);
        sbM.append(")");
        return sbM.toString();
    }
}
