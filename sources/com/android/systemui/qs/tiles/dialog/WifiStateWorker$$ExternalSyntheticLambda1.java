package com.android.systemui.qs.tiles.dialog;

import android.net.wifi.WifiManager;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiStateWorker$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ WifiStateWorker f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiStateWorker wifiStateWorker = this.f$0;
        boolean z = this.f$1;
        WifiManager wifiManager = wifiStateWorker.mWifiManager;
        if (wifiManager == null) {
            return;
        }
        wifiStateWorker.mWifiState = z ? 2 : 0;
        if (wifiManager.setWifiEnabled(z)) {
            return;
        }
        Log.e("WifiStateWorker", "Failed to WifiManager.setWifiEnabled(" + z + ");");
    }
}
