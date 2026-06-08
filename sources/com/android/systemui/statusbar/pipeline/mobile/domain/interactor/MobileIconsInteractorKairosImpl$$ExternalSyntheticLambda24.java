package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.os.ParcelUuid;
import android.telephony.CarrierConfigManager;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.util.CarrierConfigTracker;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda24 implements Function4 {
    public /* synthetic */ MobileIconsInteractorKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl = this.f$0;
        List list = (List) obj2;
        Integer num = (Integer) obj3;
        Integer num2 = (Integer) obj4;
        if (list.size() == 2) {
            SubscriptionModel subscriptionModel = (SubscriptionModel) list.get(0);
            SubscriptionModel subscriptionModel2 = (SubscriptionModel) list.get(1);
            ParcelUuid parcelUuid = subscriptionModel.groupUuid;
            boolean z = subscriptionModel.isOpportunistic;
            if (parcelUuid != null && parcelUuid.equals(subscriptionModel2.groupUuid) && (z || subscriptionModel2.isOpportunistic)) {
                CarrierConfigTracker carrierConfigTracker = mobileIconsInteractorKairosImpl.carrierConfigTracker;
                if (!carrierConfigTracker.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfigLoaded) {
                    carrierConfigTracker.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfig = CarrierConfigManager.getDefaultConfig().getBoolean("always_show_primary_signal_bar_in_opportunistic_network_boolean");
                    carrierConfigTracker.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfigLoaded = true;
                }
                if (carrierConfigTracker.mDefaultAlwaysShowPrimarySignalBarInOpportunisticNetworkConfig) {
                    return z ? Collections.singletonList(subscriptionModel2) : Collections.singletonList(subscriptionModel);
                }
                if (num2 != null) {
                    num = num2;
                }
                return (num != null && subscriptionModel.subscriptionId == num.intValue()) ? Collections.singletonList(subscriptionModel) : Collections.singletonList(subscriptionModel2);
            }
        }
        return list;
    }
}
