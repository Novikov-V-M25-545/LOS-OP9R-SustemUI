package com.android.systemui.qs.tiles.dialog;

import android.net.wifi.WifiManager;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiStateWorker$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WifiStateWorker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        WifiStateWorker wifiStateWorker = this.f$0;
        WifiManager wifiManager = wifiStateWorker.mWifiManager;
        if (wifiManager == null) {
            return;
        }
        wifiStateWorker.mWifiState = wifiManager.getWifiState();
        Log.i("WifiStateWorker", "WifiManager.getWifiState():" + wifiStateWorker.mWifiState);
    }
}
