package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.util.Log;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.jvm.functions.Function4;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5 implements Function4 {
    public /* synthetic */ CarrierMergedConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        CarrierMergedConnectionRepositoryKairos carrierMergedConnectionRepositoryKairos = this.f$0;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj4;
        if (!zBooleanValue || !zBooleanValue2 || !(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged)) {
            return null;
        }
        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) wifiNetworkModel;
        int i = carrierMerged.subscriptionId;
        int i2 = carrierMergedConnectionRepositoryKairos.subId;
        if (i == i2) {
            return carrierMerged;
        }
        Log.w("CarrierMergedConnectionRepository", StringsKt__IndentKt.trimMargin$default("Connection repo subId=" + i2 + " does not equal wifi repo\n                            | subId=" + i + "; not showing carrier merged"));
        return null;
    }
}
