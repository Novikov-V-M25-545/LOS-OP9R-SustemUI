package com.android.systemui.qs.tiles.dialog;

import android.util.Log;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.wifitrackerlib.WifiEntry;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InternetDetailsContentManager$internetDetailsCallback$1 implements InternetDetailsContentController.InternetDialogCallback {
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void dismissDialog() {
        if (InternetDetailsContentManager.DEBUG) {
            Log.d("InternetDetailsContent", "dismissDialog");
        }
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onAccessPointsChanged(List list, WifiEntry wifiEntry, boolean z) {
        throw null;
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCapabilitiesChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onCarrierNetworkChange() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDataConnectionStateChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onDisplayInfoChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onLost() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onRefreshCarrierInfo() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSatelliteModemStateChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onServiceStateChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSignalStrengthsChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSimStateChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onSubscriptionsChanged(int i) {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onUserMobileDataStateChanged() {
        this.this$0.updateContent$frameworks__base__packages__SystemUI__android_common__SystemUI_core(true);
    }

    @Override // com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.InternetDialogCallback
    public final void onWifiScan(boolean z) {
        this.this$0.setProgressBarVisible(z);
    }
}
