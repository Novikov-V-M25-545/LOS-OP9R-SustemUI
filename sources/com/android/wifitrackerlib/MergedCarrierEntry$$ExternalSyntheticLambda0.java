package com.android.wifitrackerlib;

import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MergedCarrierEntry$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MergedCarrierEntry f$0;

    @Override // java.lang.Runnable
    public final void run() {
        InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback = this.f$0.mConnectCallback;
        if (wifiEntryConnectCallback != null) {
            wifiEntryConnectCallback.onConnectResult(0);
        }
    }
}
