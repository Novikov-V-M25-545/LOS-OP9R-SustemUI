package com.android.systemui.statusbar.pipeline.mobile.data.model;

import android.os.ParcelUuid;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SubscriptionModel {
    public final String carrierName;
    public final ParcelUuid groupUuid;
    public final boolean isExclusivelyNonTerrestrial;
    public final boolean isOpportunistic;
    public final int profileClass;
    public final int subscriptionId;

    public /* synthetic */ SubscriptionModel(int i) {
        this(i, false, false, null, "demo carrier", -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionModel)) {
            return false;
        }
        SubscriptionModel subscriptionModel = (SubscriptionModel) obj;
        return this.subscriptionId == subscriptionModel.subscriptionId && this.isOpportunistic == subscriptionModel.isOpportunistic && this.isExclusivelyNonTerrestrial == subscriptionModel.isExclusivelyNonTerrestrial && Intrinsics.areEqual(this.groupUuid, subscriptionModel.groupUuid) && Intrinsics.areEqual(this.carrierName, subscriptionModel.carrierName) && this.profileClass == subscriptionModel.profileClass;
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.subscriptionId) * 31, 31, this.isOpportunistic), 31, this.isExclusivelyNonTerrestrial);
        ParcelUuid parcelUuid = this.groupUuid;
        return Integer.hashCode(this.profileClass) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (parcelUuid == null ? 0 : parcelUuid.hashCode())) * 31, this.carrierName, 31);
    }

    public final String toString() {
        ParcelUuid parcelUuid = this.groupUuid;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("SubscriptionModel(subscriptionId=", this.subscriptionId, ", isOpportunistic=", this.isOpportunistic, ", isExclusivelyNonTerrestrial=");
        sbM.append(this.isExclusivelyNonTerrestrial);
        sbM.append(", groupUuid=");
        sbM.append(parcelUuid);
        sbM.append(", carrierName=");
        sbM.append(this.carrierName);
        sbM.append(", profileClass=");
        sbM.append(this.profileClass);
        sbM.append(")");
        return sbM.toString();
    }

    public SubscriptionModel(int i, boolean z, boolean z2, ParcelUuid parcelUuid, String str, int i2) {
        this.subscriptionId = i;
        this.isOpportunistic = z;
        this.isExclusivelyNonTerrestrial = z2;
        this.groupUuid = parcelUuid;
        this.carrierName = str;
        this.profileClass = i2;
    }
}
