package com.android.systemui.qs.tiles.dialog;

import android.telephony.CarrierConfigManager;
import android.util.Log;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.wifitrackerlib.MergedCarrierEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ InternetDetailsContentController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InternetDetailsContentController internetDetailsContentController = this.f$0;
        int i = this.f$1;
        boolean z2 = this.f$2;
        CarrierConfigTracker carrierConfigTracker = internetDetailsContentController.mCarrierConfigTracker;
        synchronized (carrierConfigTracker.mCarrierProvisionsWifiMergedNetworks) {
            try {
                if (carrierConfigTracker.mCarrierProvisionsWifiMergedNetworks.indexOfKey(i) >= 0) {
                    z = carrierConfigTracker.mCarrierProvisionsWifiMergedNetworks.get(i);
                } else {
                    if (!carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworksLoaded) {
                        carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworks = CarrierConfigManager.getDefaultConfig().getBoolean("carrier_provisions_wifi_merged_networks_bool");
                        carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworksLoaded = true;
                    }
                    z = carrierConfigTracker.mDefaultCarrierProvisionsWifiMergedNetworks;
                }
            } finally {
            }
        }
        if (z) {
            return;
        }
        MergedCarrierEntry mergedCarrierEntry = internetDetailsContentController.mAccessPointController.getMergedCarrierEntry();
        if (mergedCarrierEntry == null) {
            if (InternetDetailsContentController.DEBUG) {
                Log.d("InternetDetailsContentController", "MergedCarrierEntry is null, can not set the status.");
            }
        } else {
            mergedCarrierEntry.mWifiManager.setCarrierNetworkOffloadEnabled(mergedCarrierEntry.mSubscriptionId, true, z2);
            if (z2) {
                return;
            }
            mergedCarrierEntry.mWifiManager.stopRestrictingAutoJoinToSubscriptionId();
            mergedCarrierEntry.mWifiManager.startScan();
        }
    }
}
