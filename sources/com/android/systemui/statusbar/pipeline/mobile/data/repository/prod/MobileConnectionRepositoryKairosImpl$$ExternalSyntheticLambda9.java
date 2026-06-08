package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyDisplayInfo;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = (MobileConnectionRepositoryKairosImpl) obj3;
                TelephonyDisplayInfo telephonyDisplayInfo = (TelephonyDisplayInfo) obj2;
                if (telephonyDisplayInfo != null) {
                    int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                    Integer numValueOf = Integer.valueOf(overrideNetworkType);
                    if (overrideNetworkType == 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        mobileConnectionRepositoryKairosImpl.mobileMappingsProxy.getClass();
                        return new ResolvedNetworkType.OverrideNetworkType(MobileMappings.toDisplayIconKey(iIntValue));
                    }
                }
                if (telephonyDisplayInfo != null) {
                    int networkType = telephonyDisplayInfo.getNetworkType();
                    Integer numValueOf2 = networkType != 0 ? Integer.valueOf(networkType) : null;
                    if (numValueOf2 != null) {
                        int iIntValue2 = numValueOf2.intValue();
                        mobileConnectionRepositoryKairosImpl.mobileMappingsProxy.getClass();
                        return new ResolvedNetworkType.DefaultNetworkType(Integer.toString(iIntValue2));
                    }
                }
                return ResolvedNetworkType.UnknownNetworkType.INSTANCE;
            case 1:
                Integer num = (Integer) ((TransactionScope) obj).sample(((MobileConnectionRepositoryKairosImpl) obj3).cdmaEnhancedRoamingIndicatorDisplayNumber);
                return Boolean.valueOf((num != null && num.intValue() == 0) || (num != null && num.intValue() == 2));
            default:
                SubscriptionModel subscriptionModel = (SubscriptionModel) obj2;
                return subscriptionModel != null ? new NetworkNameModel.SubscriptionDerived(subscriptionModel.carrierName) : (NetworkNameModel) obj3;
        }
    }
}
