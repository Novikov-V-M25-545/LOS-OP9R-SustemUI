package com.android.wifitrackerlib;

import android.util.Log;
import com.android.wifitrackerlib.BaseWifiTracker$Scanner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BaseWifiTracker$Scanner$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BaseWifiTracker$Scanner.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BaseWifiTracker$Scanner.AnonymousClass1 anonymousClass1 = this.f$0;
        int i = this.f$1;
        if (anonymousClass1.this$1.mIsWifiEnabled) {
            Log.e(anonymousClass1.this$1.this$0.mTag, "Failed to scan! Reason: " + i + ", ");
            anonymousClass1.this$1.scanLoop();
        }
    }
}
