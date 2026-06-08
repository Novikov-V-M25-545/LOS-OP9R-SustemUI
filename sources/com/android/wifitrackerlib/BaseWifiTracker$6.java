package com.android.wifitrackerlib;

import android.net.wifi.WifiManager;
import android.os.Handler;
import android.util.Log;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseWifiTracker$6 implements WifiManager.WifiStateChangedListener {
    public /* synthetic */ WifiPickerTracker this$0;

    public final void onWifiStateChanged() {
        WifiPickerTracker wifiPickerTracker = this.this$0;
        wifiPickerTracker.mInjector.mCachedWifiState = wifiPickerTracker.mWifiManager.getWifiState();
        WifiPickerTracker wifiPickerTracker2 = this.this$0;
        BaseWifiTracker$Scanner baseWifiTracker$Scanner = wifiPickerTracker2.mScanner;
        boolean z = wifiPickerTracker2.mInjector.mCachedWifiState == 3;
        boolean z2 = baseWifiTracker$Scanner.mIsWifiEnabled;
        baseWifiTracker$Scanner.mIsWifiEnabled = z;
        if (baseWifiTracker$Scanner.mIsWifiEnabled != z2) {
            if (baseWifiTracker$Scanner.mIsWifiEnabled) {
                baseWifiTracker$Scanner.possiblyStartScanning();
            } else {
                Log.i(baseWifiTracker$Scanner.this$0.mTag, "Scanning stopped");
                baseWifiTracker$Scanner.removeCallbacksAndMessages(null);
            }
        }
        WifiPickerTracker wifiPickerTracker3 = this.this$0;
        WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = wifiPickerTracker3.mListener$1;
        if (wifiPickerTrackerCallback != null) {
            Handler handler = wifiPickerTracker3.mMainHandler;
            BaseWifiTracker$$ExternalSyntheticLambda4 baseWifiTracker$$ExternalSyntheticLambda4 = new BaseWifiTracker$$ExternalSyntheticLambda4(0);
            baseWifiTracker$$ExternalSyntheticLambda4.f$0 = wifiPickerTrackerCallback;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$$ExternalSyntheticLambda4);
        }
        this.this$0.handleWifiStateChangedAction();
    }
}
