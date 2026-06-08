package com.android.wifitrackerlib;

import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HotspotNetworkEntry$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HotspotNetworkEntry$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback = ((HotspotNetworkEntry) obj).mConnectCallback;
                if (wifiEntryConnectCallback != null) {
                    wifiEntryConnectCallback.onConnectResult(2);
                }
                break;
            case 1:
                InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback2 = ((HotspotNetworkEntry) obj).mConnectCallback;
                if (wifiEntryConnectCallback2 != null) {
                    wifiEntryConnectCallback2.onConnectResult(0);
                }
                break;
            default:
                ((InternetDetailsContentController.WifiEntryConnectCallback) obj).onConnectResult(2);
                break;
        }
    }
}
