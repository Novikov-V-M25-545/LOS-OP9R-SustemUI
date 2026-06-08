package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconInteractorKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subscriptionId;
        String str;
        String str2;
        int i = this.$r8$classId;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$0;
        switch (i) {
            case 0:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").activity";
                break;
            case 1:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isDataConnected";
                break;
            case 2:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isInService";
                break;
            case 3:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isEmergencyOnly";
                break;
            case 4:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isDataEnabled";
                break;
            case 5:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").alwaysShowDataRatIcon";
                break;
            case 6:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").signalLevelIcon";
                break;
            case 7:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").networkTypeIconGroup";
                break;
            case 8:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").showSliceAttribution";
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isNonTerrestrial";
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").networkName";
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").carrierName";
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isSingleCarrier";
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isRoaming";
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isForceHidden";
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").isAllowedDuringAirplaneMode";
                break;
            case 16:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").carrierNetworkChangeActive";
                break;
            default:
                subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                str = "MobileIconInteractorKairosAdapter(subId=";
                str2 = ").mobileIsDefault";
                break;
        }
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(subscriptionId, str, str2);
    }
}
