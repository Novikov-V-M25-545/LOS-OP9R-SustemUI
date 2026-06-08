package com.android.wifitrackerlib;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BaseWifiTracker$Scanner$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseWifiTracker$Scanner f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BaseWifiTracker$Scanner baseWifiTracker$Scanner = this.f$0;
        switch (i) {
            case 0:
                Log.i(baseWifiTracker$Scanner.this$0.mTag, "Scanning stopped");
                baseWifiTracker$Scanner.removeCallbacksAndMessages(null);
                break;
            case 1:
                baseWifiTracker$Scanner.possiblyStartScanning();
                break;
            default:
                baseWifiTracker$Scanner.scanLoop();
                break;
        }
    }
}
