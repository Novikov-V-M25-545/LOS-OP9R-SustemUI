package com.android.systemui.statusbar.connectivity;

import android.content.Intent;
import com.android.settingslib.wifi.WifiStatusTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiSignalController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ WifiSignalController f$0;
    public /* synthetic */ Intent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiSignalController wifiSignalController = this.f$0;
        Intent intent = this.f$1;
        WifiStatusTracker wifiStatusTracker = wifiSignalController.mWifiTracker;
        if (wifiStatusTracker.mWifiManager != null && intent.getAction().equals("android.net.wifi.WIFI_STATE_CHANGED")) {
            wifiStatusTracker.updateWifiState();
        }
        wifiSignalController.copyWifiStates();
        wifiSignalController.notifyListenersIfNecessary();
    }
}
