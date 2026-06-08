package com.android.wifitrackerlib;

import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.os.Handler;
import android.telephony.SubscriptionManager;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BaseWifiTracker$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BaseWifiTracker$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((WifiPickerTracker.WifiPickerTrackerCallback) obj).onWifiStateChanged();
                break;
            case 1:
                ((WifiPickerTracker.WifiPickerTrackerCallback) obj).onScanRequested();
                break;
            default:
                WifiPickerTracker wifiPickerTracker = (WifiPickerTracker) obj;
                wifiPickerTracker.updateWifiConfigurationsInternal();
                wifiPickerTracker.updatePasspointConfigurations(wifiPickerTracker.mWifiManager.getPasspointConfigurations());
                Iterator it = wifiPickerTracker.getAllWifiEntries().iterator();
                while (it.hasNext()) {
                    ((WifiEntry) it.next()).clearConnectionInfo(false);
                }
                wifiPickerTracker.handleDefaultSubscriptionChanged(SubscriptionManager.getDefaultDataSubscriptionId());
                Network currentNetwork = wifiPickerTracker.mWifiManager.getCurrentNetwork();
                WifiInfo connectionInfo = wifiPickerTracker.mWifiManager.getConnectionInfo();
                if (currentNetwork != null && connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
                    NetworkCapabilities networkCapabilities = wifiPickerTracker.mConnectivityManager.getNetworkCapabilities(currentNetwork);
                    if (networkCapabilities != null) {
                        wifiPickerTracker.handleNetworkCapabilitiesChanged(currentNetwork, new NetworkCapabilities.Builder(networkCapabilities).setTransportInfo(connectionInfo).build());
                    }
                    LinkProperties linkProperties = wifiPickerTracker.mConnectivityManager.getLinkProperties(currentNetwork);
                    if (linkProperties != null) {
                        Iterator it2 = wifiPickerTracker.getAllWifiEntries().iterator();
                        while (it2.hasNext()) {
                            ((WifiEntry) it2.next()).updateLinkProperties(currentNetwork, linkProperties);
                        }
                    }
                }
                wifiPickerTracker.conditionallyUpdateScanResults(true, true);
                WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = wifiPickerTracker.mListener;
                if (wifiPickerTrackerCallback != null) {
                    Handler handler = wifiPickerTracker.mMainHandler;
                    WifiPickerTracker$$ExternalSyntheticLambda36 wifiPickerTracker$$ExternalSyntheticLambda36 = new WifiPickerTracker$$ExternalSyntheticLambda36();
                    wifiPickerTracker$$ExternalSyntheticLambda36.f$0 = wifiPickerTrackerCallback;
                    VarHandle.storeStoreFence();
                    handler.post(wifiPickerTracker$$ExternalSyntheticLambda36);
                }
                WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback2 = wifiPickerTracker.mListener;
                if (wifiPickerTrackerCallback2 != null) {
                    Handler handler2 = wifiPickerTracker.mMainHandler;
                    WifiPickerTracker$$ExternalSyntheticLambda36 wifiPickerTracker$$ExternalSyntheticLambda362 = new WifiPickerTracker$$ExternalSyntheticLambda36();
                    wifiPickerTracker$$ExternalSyntheticLambda362.f$0 = wifiPickerTrackerCallback2;
                    VarHandle.storeStoreFence();
                    handler2.post(wifiPickerTracker$$ExternalSyntheticLambda362);
                }
                wifiPickerTracker.updateWifiEntries(0);
                wifiPickerTracker.mIsInitialized = true;
                break;
        }
    }
}
