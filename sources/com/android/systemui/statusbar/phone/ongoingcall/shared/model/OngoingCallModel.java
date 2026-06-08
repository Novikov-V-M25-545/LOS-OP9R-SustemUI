package com.android.systemui.statusbar.phone.ongoingcall.shared.model;

import android.app.PendingIntent;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface OngoingCallModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InCall implements OngoingCallModel {
        public String appName;
        public PendingIntent intent;
        public boolean isAppVisible;
        public StatusBarIconView notificationIconView;
        public InstanceId notificationInstanceId;
        public String notificationKey;
        public String packageName;
        public PromotedNotificationContentModels promotedContent;
        public boolean requestedPromotion;
        public long startTimeMs;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InCall)) {
                return false;
            }
            InCall inCall = (InCall) obj;
            return this.startTimeMs == inCall.startTimeMs && Intrinsics.areEqual(this.notificationIconView, inCall.notificationIconView) && Intrinsics.areEqual(this.intent, inCall.intent) && Intrinsics.areEqual(this.notificationKey, inCall.notificationKey) && Intrinsics.areEqual(this.appName, inCall.appName) && this.requestedPromotion == inCall.requestedPromotion && Intrinsics.areEqual(this.promotedContent, inCall.promotedContent) && this.isAppVisible == inCall.isAppVisible && Intrinsics.areEqual(this.notificationInstanceId, inCall.notificationInstanceId) && Intrinsics.areEqual(this.packageName, inCall.packageName);
        }

        public final int hashCode() {
            int iHashCode = Long.hashCode(this.startTimeMs) * 31;
            StatusBarIconView statusBarIconView = this.notificationIconView;
            int iHashCode2 = (iHashCode + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31;
            PendingIntent pendingIntent = this.intent;
            int iM = TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode2 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, this.notificationKey, 31), this.appName, 31), 31, this.requestedPromotion);
            PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
            int iM2 = TransitionData$$ExternalSyntheticOutline0.m((iM + (promotedNotificationContentModels == null ? 0 : promotedNotificationContentModels.hashCode())) * 31, 31, this.isAppVisible);
            InstanceId instanceId = this.notificationInstanceId;
            return this.packageName.hashCode() + ((iM2 + (instanceId != null ? instanceId.hashCode() : 0)) * 31);
        }

        @Override // com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel
        public final String logString() {
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(" isAppVisible=", ")", CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("InCall(notifKey=", this.notificationKey, " requestedPromotion=", this.requestedPromotion, " hasPromotedContent="), this.promotedContent != null, this.isAppVisible);
        }

        public final String toString() {
            return "InCall(startTimeMs=" + this.startTimeMs + ", notificationIconView=" + this.notificationIconView + ", intent=" + this.intent + ", notificationKey=" + this.notificationKey + ", appName=" + this.appName + ", requestedPromotion=" + this.requestedPromotion + ", promotedContent=" + this.promotedContent + ", isAppVisible=" + this.isAppVisible + ", notificationInstanceId=" + this.notificationInstanceId + ", packageName=" + this.packageName + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoCall implements OngoingCallModel {
        public static final NoCall INSTANCE = new NoCall();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoCall);
        }

        public final int hashCode() {
            return 2137519088;
        }

        @Override // com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel
        public final String logString() {
            return "NoCall";
        }

        public final String toString() {
            return "NoCall";
        }
    }

    String logString();
}
