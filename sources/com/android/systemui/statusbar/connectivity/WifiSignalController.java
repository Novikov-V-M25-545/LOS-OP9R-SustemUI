package com.android.systemui.statusbar.connectivity;

import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.Html;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.graph.SignalDrawable;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.BitSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiSignalController extends SignalController {
    public Handler mBgHandler;
    public SignalIcon$MobileIconGroup mCarrierMergedWifiIconGroup;
    public boolean mHasMobileDataFeature;
    public SignalIcon$IconGroup mUnmergedWifiIconGroup;
    public WifiManager mWifiManager;
    public WifiStatusTracker mWifiTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WifiTrafficStateCallback implements WifiManager.TrafficStateCallback {
        public /* synthetic */ WifiSignalController this$0;

        public final void onStateChanged(int i) {
            this.this$0.setActivity(i);
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final ConnectivityState cleanState() {
        WifiState wifiState = new WifiState();
        wifiState.ssid = null;
        wifiState.isDefault = false;
        wifiState.statusLabel = null;
        wifiState.isCarrierMerged = false;
        wifiState.isDefaultConnectionValidated = false;
        wifiState.subId = 0;
        return wifiState;
    }

    public final void copyWifiStates() {
        Preconditions.checkState(this.mBgHandler.getLooper().isCurrentThread());
        ConnectivityState connectivityState = this.mCurrentState;
        WifiStatusTracker wifiStatusTracker = this.mWifiTracker;
        ((WifiState) connectivityState).enabled = wifiStatusTracker.enabled;
        ((WifiState) connectivityState).isDefault = wifiStatusTracker.isDefaultNetwork;
        ((WifiState) connectivityState).connected = wifiStatusTracker.connected;
        ((WifiState) connectivityState).ssid = wifiStatusTracker.ssid;
        ((WifiState) connectivityState).rssi = wifiStatusTracker.rssi;
        ((WifiState) connectivityState).level = wifiStatusTracker.level;
        ((WifiState) connectivityState).statusLabel = wifiStatusTracker.statusLabel;
        ((WifiState) connectivityState).isCarrierMerged = wifiStatusTracker.isCarrierMerged;
        ((WifiState) connectivityState).subId = wifiStatusTracker.subId;
        ((WifiState) connectivityState).iconGroup = ((WifiState) connectivityState).isCarrierMerged ? this.mCarrierMergedWifiIconGroup : this.mUnmergedWifiIconGroup;
    }

    public final void doInBackground(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = this.mBgHandler;
        if (threadCurrentThread != handler.getLooper().getThread()) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final void dump(PrintWriter printWriter) {
        super.dump(printWriter);
        WifiStatusTracker wifiStatusTracker = this.mWifiTracker;
        String[] strArr = wifiStatusTracker.mHistory;
        printWriter.println("  - WiFi Network History ------");
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            if (strArr[i2] != null) {
                i++;
            }
        }
        for (int i3 = wifiStatusTracker.mHistoryIndex + 31; i3 >= (wifiStatusTracker.mHistoryIndex + 32) - i; i3 += -1) {
            printWriter.println("  Previous WiFiNetwork(" + ((wifiStatusTracker.mHistoryIndex + 32) - i3) + "): " + strArr[i3 & 31]);
        }
        dumpTableData(printWriter);
    }

    public final int getCurrentIconIdForCarrierWifi() {
        ConnectivityState connectivityState = this.mCurrentState;
        int i = ((WifiState) connectivityState).level;
        int maxSignalLevel = this.mWifiManager.getMaxSignalLevel() + 1;
        boolean z = !((WifiState) connectivityState).isDefaultConnectionValidated;
        if (((WifiState) connectivityState).connected) {
            return SignalDrawable.getState(i, maxSignalLevel, z);
        }
        if (((WifiState) connectivityState).enabled) {
            return SignalDrawable.getState(0, maxSignalLevel, true);
        }
        return 0;
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final void notifyListeners(SignalCallback signalCallback) {
        boolean z;
        int i;
        NetworkControllerImpl networkControllerImpl = this.mNetworkController;
        ConnectivityState connectivityState = this.mCurrentState;
        WifiState wifiState = (WifiState) connectivityState;
        IconState iconState = null;
        if (wifiState.isCarrierMerged) {
            if (wifiState.isDefault || networkControllerImpl.mAirplaneMode) {
                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = this.mCarrierMergedWifiIconGroup;
                String string = getTextIfExists(getContentDescription()).toString();
                int i2 = signalIcon$MobileIconGroup.dataContentDescription;
                int i3 = signalIcon$MobileIconGroup.dataType;
                CharSequence textIfExists = getTextIfExists(i2);
                String string2 = Html.fromHtml(textIfExists.toString(), 0).toString();
                if (wifiState.inetCondition == 0) {
                    string2 = this.mContext.getString(R.string.data_connection_no_internet);
                }
                String str = string2;
                z = wifiState.enabled && wifiState.connected && wifiState.isDefault;
                IconState iconState2 = new IconState(getCurrentIconIdForCarrierWifi(), string, z);
                int i4 = z ? i3 : 0;
                if (z) {
                    iconState = new IconState(getCurrentIconIdForCarrierWifi(), string, wifiState.connected);
                    i = i3;
                } else {
                    i = 0;
                }
                IconState iconState3 = iconState;
                MobileSignalController controllerWithSubId = networkControllerImpl.getControllerWithSubId(wifiState.subId);
                signalCallback.setMobileDataIndicators(new MobileDataIndicators(iconState2, iconState3, i4, i, wifiState.activityIn, wifiState.activityOut, str, textIfExists, controllerWithSubId != null ? controllerWithSubId.mPhone.getSimOperatorName() : "", wifiState.subId, false, true));
                return;
            }
            return;
        }
        boolean z2 = wifiState.enabled && ((wifiState.connected && wifiState.inetCondition == 1) || !this.mHasMobileDataFeature || wifiState.isDefault || this.mContext.getResources().getBoolean(R.bool.config_showWifiIndicatorWhenEnabled));
        String str2 = wifiState.connected ? wifiState.ssid : null;
        boolean z3 = z2 && wifiState.ssid != null;
        String string3 = getTextIfExists(getContentDescription()).toString();
        if (wifiState.inetCondition == 0) {
            StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(string3, ",");
            sbM.append(this.mContext.getString(R.string.data_connection_no_internet));
            string3 = sbM.toString();
        }
        IconState iconState4 = new IconState(getCurrentIconId(), string3, z2);
        if (wifiState.isDefault || (networkControllerImpl.mAirplaneMode && !networkControllerImpl.mConnectedTransports.get(3))) {
            iconState = new IconState(this.mWifiTracker.isCaptivePortal ? R.drawable.ic_qs_wifi_disconnected : connectivityState.connected ? connectivityState.iconGroup.qsIcons[connectivityState.inetCondition][connectivityState.level] : connectivityState.enabled ? connectivityState.iconGroup.qsDiscState : connectivityState.iconGroup.qsNullState, string3, wifiState.connected);
        }
        boolean z4 = wifiState.enabled;
        boolean z5 = z3 && wifiState.activityIn;
        z = z3 && wifiState.activityOut;
        String str3 = wifiState.statusLabel;
        WifiIndicators wifiIndicators = new WifiIndicators();
        wifiIndicators.enabled = z4;
        wifiIndicators.statusIcon = iconState4;
        wifiIndicators.qsIcon = iconState;
        wifiIndicators.activityIn = z5;
        wifiIndicators.activityOut = z;
        wifiIndicators.description = str2;
        wifiIndicators.statusLabel = str3;
        VarHandle.storeStoreFence();
        signalCallback.setWifiIndicators(wifiIndicators);
    }

    public void setActivity(int i) {
        ConnectivityState connectivityState = this.mCurrentState;
        ((WifiState) connectivityState).activityIn = i == 3 || i == 1;
        ((WifiState) connectivityState).activityOut = i == 3 || i == 2;
        notifyListenersIfNecessary();
    }

    public final void updateConnectivity(BitSet bitSet, BitSet bitSet2) {
        WifiState wifiState = (WifiState) this.mCurrentState;
        wifiState.inetCondition = bitSet2.get(this.mTransportType) ? 1 : 0;
        wifiState.isDefaultConnectionValidated = bitSet2.get(0) || bitSet2.get(1);
        notifyListenersIfNecessary();
    }
}
