package com.android.wifitrackerlib;

import android.net.wifi.sharedconnectivity.app.HotspotNetworkConnectionStatus;
import android.net.wifi.sharedconnectivity.app.KnownNetworkConnectionStatus;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityClientCallback;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityManager;
import android.net.wifi.sharedconnectivity.app.SharedConnectivitySettingsState;
import com.android.wifitrackerlib.StandardWifiEntry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseWifiTracker$5 implements SharedConnectivityClientCallback {
    public /* synthetic */ WifiPickerTracker this$0;

    public final void onHotspotNetworkConnectionStatusChanged(HotspotNetworkConnectionStatus hotspotNetworkConnectionStatus) {
        this.this$0.handleHotspotNetworkConnectionStatusChanged(hotspotNetworkConnectionStatus);
    }

    public final void onHotspotNetworksUpdated(List list) {
        WifiPickerTracker wifiPickerTracker = this.this$0;
        wifiPickerTracker.mHotspotNetworkDataCache.clear();
        wifiPickerTracker.mHotspotNetworkDataCache.addAll(list);
        wifiPickerTracker.updateHotspotNetworkEntries();
        wifiPickerTracker.updateWifiEntries(0);
    }

    public final void onKnownNetworkConnectionStatusChanged(KnownNetworkConnectionStatus knownNetworkConnectionStatus) {
        WifiPickerTracker wifiPickerTracker = this.this$0;
        wifiPickerTracker.getClass();
        StandardWifiEntry.ScanResultKey scanResultKey = new StandardWifiEntry.ScanResultKey(knownNetworkConnectionStatus.getKnownNetwork().getSsid(), new ArrayList(knownNetworkConnectionStatus.getKnownNetwork().getSecurityTypes()));
        Stream stream = wifiPickerTracker.mKnownNetworkEntryCache.stream();
        WifiPickerTracker$$ExternalSyntheticLambda15 wifiPickerTracker$$ExternalSyntheticLambda15 = new WifiPickerTracker$$ExternalSyntheticLambda15(0);
        wifiPickerTracker$$ExternalSyntheticLambda15.f$0 = scanResultKey;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(wifiPickerTracker$$ExternalSyntheticLambda15);
        WifiPickerTracker$$ExternalSyntheticLambda16 wifiPickerTracker$$ExternalSyntheticLambda16 = new WifiPickerTracker$$ExternalSyntheticLambda16(0);
        wifiPickerTracker$$ExternalSyntheticLambda16.f$0 = knownNetworkConnectionStatus;
        VarHandle.storeStoreFence();
        streamFilter.forEach(wifiPickerTracker$$ExternalSyntheticLambda16);
    }

    public final void onKnownNetworksUpdated(List list) {
        WifiPickerTracker wifiPickerTracker = this.this$0;
        wifiPickerTracker.mKnownNetworkDataCache.clear();
        wifiPickerTracker.mKnownNetworkDataCache.addAll(list);
        wifiPickerTracker.updateKnownNetworkEntryScans(wifiPickerTracker.mScanResultUpdater.getScanResults());
        wifiPickerTracker.updateWifiEntries(0);
    }

    public final void onRegisterCallbackFailed(Exception exc) {
        this.this$0.getClass();
    }

    public final void onServiceConnected() {
        HotspotNetworkConnectionStatus hotspotNetworkConnectionStatus;
        List hotspotNetworks;
        List knownNetworks;
        WifiPickerTracker wifiPickerTracker = this.this$0;
        wifiPickerTracker.mKnownNetworkDataCache.clear();
        SharedConnectivityManager sharedConnectivityManager = wifiPickerTracker.mSharedConnectivityManager;
        if (sharedConnectivityManager != null && (knownNetworks = sharedConnectivityManager.getKnownNetworks()) != null) {
            wifiPickerTracker.mKnownNetworkDataCache.addAll(knownNetworks);
        }
        wifiPickerTracker.mHotspotNetworkDataCache.clear();
        SharedConnectivityManager sharedConnectivityManager2 = wifiPickerTracker.mSharedConnectivityManager;
        if (sharedConnectivityManager2 != null && (hotspotNetworks = sharedConnectivityManager2.getHotspotNetworks()) != null) {
            wifiPickerTracker.mHotspotNetworkDataCache.addAll(hotspotNetworks);
        }
        wifiPickerTracker.updateKnownNetworkEntryScans(wifiPickerTracker.mScanResultUpdater.getScanResults());
        wifiPickerTracker.updateHotspotNetworkEntries();
        SharedConnectivityManager sharedConnectivityManager3 = wifiPickerTracker.mSharedConnectivityManager;
        if (sharedConnectivityManager3 != null && (hotspotNetworkConnectionStatus = sharedConnectivityManager3.getHotspotNetworkConnectionStatus()) != null) {
            wifiPickerTracker.handleHotspotNetworkConnectionStatusChanged(hotspotNetworkConnectionStatus);
        }
        wifiPickerTracker.updateWifiEntries(0);
    }

    public final void onServiceDisconnected() {
        WifiPickerTracker wifiPickerTracker = this.this$0;
        wifiPickerTracker.mKnownNetworkDataCache.clear();
        wifiPickerTracker.mHotspotNetworkDataCache.clear();
        wifiPickerTracker.mKnownNetworkEntryCache.clear();
        wifiPickerTracker.mHotspotNetworkEntryCache.clear();
        wifiPickerTracker.updateWifiEntries(0);
    }

    public final void onSharedConnectivitySettingsChanged(SharedConnectivitySettingsState sharedConnectivitySettingsState) {
        this.this$0.getClass();
    }
}
