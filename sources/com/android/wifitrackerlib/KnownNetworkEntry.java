package com.android.wifitrackerlib;

import android.app.ActivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.sharedconnectivity.app.KnownNetwork;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityManager;
import android.os.Handler;
import android.os.UserHandle;
import android.text.BidiFormatter;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wifitrackerlib.StandardWifiEntry;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KnownNetworkEntry extends StandardWifiEntry {
    public KnownNetwork mKnownNetworkData;
    public SharedConnectivityManager mSharedConnectivityManager;

    @Override // com.android.wifitrackerlib.StandardWifiEntry, com.android.wifitrackerlib.WifiEntry
    public final synchronized void connect(InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback) {
        this.mConnectCallback = wifiEntryConnectCallback;
        SharedConnectivityManager sharedConnectivityManager = this.mSharedConnectivityManager;
        if (sharedConnectivityManager != null) {
            sharedConnectivityManager.connectKnownNetwork(this.mKnownNetworkData);
            return;
        }
        Handler handler = this.mCallbackHandler;
        KnownNetworkEntry$$ExternalSyntheticLambda0 knownNetworkEntry$$ExternalSyntheticLambda0 = new KnownNetworkEntry$$ExternalSyntheticLambda0(1);
        knownNetworkEntry$$ExternalSyntheticLambda0.f$0 = wifiEntryConnectCallback;
        VarHandle.storeStoreFence();
        handler.post(knownNetworkEntry$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wifitrackerlib.StandardWifiEntry, com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean connectionInfoMatches(WifiInfo wifiInfo) {
        if (!wifiInfo.isPasspointAp() && !wifiInfo.isOsuAp()) {
            StandardWifiEntry.ScanResultKey scanResultKey = this.mKey.mScanResultKey;
            StandardWifiEntry.ScanResultKey scanResultKey2 = new StandardWifiEntry.ScanResultKey(WifiInfo.sanitizeSsid(wifiInfo.getSSID()), Collections.singletonList(Integer.valueOf(wifiInfo.getCurrentSecurityType())));
            UserHandle.of(ActivityManager.getCurrentUser());
            return Objects.equals(scanResultKey, scanResultKey2);
        }
        return false;
    }

    @Override // com.android.wifitrackerlib.StandardWifiEntry, com.android.wifitrackerlib.WifiEntry
    public final synchronized String getSummary(boolean z) {
        return this.mContext.getString(R.string.wifitrackerlib_known_network_summary, BidiFormatter.getInstance().unicodeWrap(this.mKnownNetworkData.getNetworkProviderInfo().getDeviceName()));
    }

    @Override // com.android.wifitrackerlib.StandardWifiEntry, com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean isSaved() {
        return false;
    }

    @Override // com.android.wifitrackerlib.StandardWifiEntry, com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean isSuggestion() {
        return false;
    }
}
