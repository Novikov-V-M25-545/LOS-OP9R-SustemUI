package com.android.settingslib.wifi;

import com.android.settingslib.wifi.WifiTracker;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiTracker.WifiListener f$0;

    public /* synthetic */ WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WifiTracker.WifiListenerExecutor wifiListenerExecutor = (WifiTracker.WifiListenerExecutor) this.f$0;
        switch (i) {
            case 0:
                WifiTracker.WifiListener wifiListener = wifiListenerExecutor.mDelegatee;
                Objects.requireNonNull(wifiListener);
                WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0(0);
                wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0.f$0 = wifiListener;
                VarHandle.storeStoreFence();
                wifiListenerExecutor.runAndLog(wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0, "Invoking onAccessPointsChanged callback");
                break;
            default:
                WifiTracker.WifiListener wifiListener2 = wifiListenerExecutor.mDelegatee;
                Objects.requireNonNull(wifiListener2);
                WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda02 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0(1);
                wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda02.f$0 = wifiListener2;
                VarHandle.storeStoreFence();
                wifiListenerExecutor.runAndLog(wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda02, "Invoking onConnectedChanged callback");
                break;
        }
    }
}
