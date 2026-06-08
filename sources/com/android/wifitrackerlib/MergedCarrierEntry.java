package com.android.wifitrackerlib;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.StringJoiner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MergedCarrierEntry extends WifiEntry {
    public final String mKey;
    public final int mSubscriptionId;

    public MergedCarrierEntry(WifiTrackerInjector wifiTrackerInjector, Handler handler, WifiManager wifiManager, int i) {
        super(wifiTrackerInjector, handler, wifiManager);
        this.mSubscriptionId = i;
        this.mKey = SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "MergedCarrierEntry:");
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized boolean canConnect() {
        return getConnectedState() == 0;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final boolean canDisconnect() {
        return getConnectedState() == 2;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized void connect(InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback) {
        connect(wifiEntryConnectCallback, true);
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final boolean connectionInfoMatches(WifiInfo wifiInfo) {
        return wifiInfo.isCarrierMerged() && this.mSubscriptionId == wifiInfo.getSubscriptionId();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getKey() {
        return this.mKey;
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final synchronized String getSsid() {
        WifiInfo wifiInfo = this.mWifiInfo;
        if (wifiInfo == null) {
            return null;
        }
        return WifiInfo.sanitizeSsid(wifiInfo.getSSID());
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String getSummary(boolean z) {
        StringJoiner stringJoiner = new StringJoiner(this.mContext.getString(R.string.wifitrackerlib_summary_separator));
        if (!z) {
            WifiTrackerInjector wifiTrackerInjector = this.mInjector;
            if (!wifiTrackerInjector.mIsVerboseLoggingDisabledByClient && wifiTrackerInjector.mCachedWifiManagerVerboseLoggingValue) {
                String verboseSummary = Utils.getVerboseSummary(this);
                if (!TextUtils.isEmpty(verboseSummary)) {
                    stringJoiner.add(verboseSummary);
                }
            }
        }
        return stringJoiner.toString();
    }

    @Override // com.android.wifitrackerlib.WifiEntry
    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner("][", "[", "]");
        stringJoiner.add("SubId:" + this.mSubscriptionId);
        return super.toString() + stringJoiner;
    }

    public final synchronized void connect(InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback, boolean z) {
        try {
            this.mConnectCallback = wifiEntryConnectCallback;
            if (this.mInjector.mCachedWifiState == 3) {
                this.mWifiManager.startRestrictingAutoJoinToSubscriptionId(this.mSubscriptionId);
                if (z) {
                    Toast.makeText(this.mContext, R.string.wifitrackerlib_wifi_wont_autoconnect_for_now, 0).show();
                }
            }
            if (this.mConnectCallback != null) {
                Handler handler = this.mCallbackHandler;
                MergedCarrierEntry$$ExternalSyntheticLambda0 mergedCarrierEntry$$ExternalSyntheticLambda0 = new MergedCarrierEntry$$ExternalSyntheticLambda0();
                mergedCarrierEntry$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(mergedCarrierEntry$$ExternalSyntheticLambda0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
