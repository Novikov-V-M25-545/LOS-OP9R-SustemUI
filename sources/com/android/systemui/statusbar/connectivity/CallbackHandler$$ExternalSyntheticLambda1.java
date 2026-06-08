package com.android.systemui.statusbar.connectivity;

import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallbackHandler$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CallbackHandler f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        CallbackHandler callbackHandler = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        ArrayList arrayList = callbackHandler.mSignalCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((SignalCallback) obj).setConnectivityStatus(z, z2, z3);
        }
    }
}
