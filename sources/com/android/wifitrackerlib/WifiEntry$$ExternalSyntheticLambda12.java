package com.android.wifitrackerlib;

import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wifitrackerlib.WifiEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiEntry$$ExternalSyntheticLambda12 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ WifiEntry$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                WifiEntry.WifiEntryCallback wifiEntryCallback = ((WifiEntry) obj).mListener;
                if (wifiEntryCallback != null) {
                    wifiEntryCallback.onUpdated();
                }
                break;
            case 1:
                InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback = ((WifiEntry) obj).mConnectCallback;
                if (wifiEntryConnectCallback != null) {
                    wifiEntryConnectCallback.onConnectResult(0);
                }
                break;
            default:
                InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback2 = WifiEntry.this.mConnectCallback;
                if (wifiEntryConnectCallback2 != null) {
                    wifiEntryConnectCallback2.onConnectResult(2);
                }
                break;
        }
    }
}
