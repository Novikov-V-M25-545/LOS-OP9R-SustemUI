package com.android.systemui.qs.tiles.dialog;

import android.net.wifi.WifiManager;
import androidx.lifecycle.MutableLiveData;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager;
import com.android.systemui.statusbar.policy.LocationControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDetailsContentManager$updateContent$1 implements Runnable {
    public /* synthetic */ boolean $shouldUpdateMobileNetwork;
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        WifiManager wifiManager;
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        MutableLiveData mutableLiveData = internetDetailsContentManager.internetContentData;
        boolean z = this.$shouldUpdateMobileNetwork;
        InternetDetailsContentController internetDetailsContentController = internetDetailsContentManager.internetDetailsContentController;
        boolean z2 = false;
        boolean zActiveNetworkIsCellular = z ? internetDetailsContentController.activeNetworkIsCellular() : false;
        boolean zIsCarrierNetworkActive = z ? internetDetailsContentController.isCarrierNetworkActive() : false;
        boolean zIsAirplaneModeEnabled = internetDetailsContentController.isAirplaneModeEnabled();
        boolean z3 = internetDetailsContentController.mHasEthernet;
        boolean zIsWifiEnabled = internetDetailsContentController.isWifiEnabled();
        boolean z4 = (internetDetailsContentController.isAirplaneModeEnabled() || internetDetailsContentController.mTelephonyManager == null) ? false : internetDetailsContentController.mHasActiveSubIdOnDds;
        boolean zIsDeviceLocked = internetDetailsContentController.isDeviceLocked();
        if (((LocationControllerImpl) internetDetailsContentController.mLocationController).isLocationEnabled() && (wifiManager = internetDetailsContentController.mWifiManager) != null && wifiManager.isScanAlwaysAvailable()) {
            z2 = true;
        }
        mutableLiveData.postValue(new InternetDetailsContentManager.InternetContent(zIsAirplaneModeEnabled, z3, z, zActiveNetworkIsCellular, zIsCarrierNetworkActive, zIsWifiEnabled, z4, zIsDeviceLocked, z2, internetDetailsContentController.getActiveAutoSwitchNonDdsSubId()));
    }
}
