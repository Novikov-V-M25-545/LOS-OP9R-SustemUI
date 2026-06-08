package com.android.settingslib.wifi;

import com.android.settingslib.wifi.WifiTracker;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ WifiTracker.WifiListenerExecutor f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiTracker.WifiListenerExecutor wifiListenerExecutor = this.f$0;
        int i = this.f$1;
        WifiTracker.WifiListenerExecutor wifiListenerExecutor2 = (WifiTracker.WifiListenerExecutor) wifiListenerExecutor.mDelegatee;
        wifiListenerExecutor2.getClass();
        WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1();
        wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1.f$0 = wifiListenerExecutor2;
        wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        wifiListenerExecutor2.runAndLog(wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1, String.format("Invoking onWifiStateChanged callback with state %d", Integer.valueOf(i)));
    }
}
