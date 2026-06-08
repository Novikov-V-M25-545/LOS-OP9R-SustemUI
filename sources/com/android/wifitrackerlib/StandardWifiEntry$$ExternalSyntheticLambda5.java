package com.android.wifitrackerlib;

import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StandardWifiEntry$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDetailsContentController.WifiEntryConnectCallback f$0;

    public /* synthetic */ StandardWifiEntry$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback = this.f$0;
        switch (i) {
            case 0:
                wifiEntryConnectCallback.onConnectResult(3);
                break;
            default:
                wifiEntryConnectCallback.onConnectResult(1);
                break;
        }
    }
}
