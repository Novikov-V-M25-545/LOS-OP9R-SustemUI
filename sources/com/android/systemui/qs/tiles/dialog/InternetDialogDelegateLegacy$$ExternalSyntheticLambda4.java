package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.settingslib.satellite.SatelliteDialogUtils;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternetDialogDelegateLegacy f$0;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        switch (i) {
            case 0:
                InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
                internetDetailsContentController.launchMobileNetworkSettings(view, internetDetailsContentController.getActiveAutoSwitchNonDdsSubId());
                break;
            case 1:
                WifiEntry wifiEntry = internetDialogDelegateLegacy.mConnectedWifiEntry;
                if (wifiEntry != null) {
                    internetDialogDelegateLegacy.mInternetDetailsContentController.launchWifiDetailsSetting(view, wifiEntry.getKey());
                    break;
                }
                break;
            case 2:
                InternetDetailsContentController internetDetailsContentController2 = internetDialogDelegateLegacy.mInternetDetailsContentController;
                Intent configuratorQrCodeGeneratorIntentOrNull = internetDetailsContentController2.getConfiguratorQrCodeGeneratorIntentOrNull(internetDialogDelegateLegacy.mConnectedWifiEntry);
                if (configuratorQrCodeGeneratorIntentOrNull != null) {
                    internetDetailsContentController2.startActivity(configuratorQrCodeGeneratorIntentOrNull, view);
                    internetDialogDelegateLegacy.mUiEventLogger.log(InternetDialogDelegateLegacy.InternetDialogEvent.SHARE_WIFI_QS_BUTTON_CLICKED);
                    break;
                }
                break;
            case 3:
                InternetDetailsContentController internetDetailsContentController3 = internetDialogDelegateLegacy.mInternetDetailsContentController;
                internetDetailsContentController3.startActivity(internetDetailsContentController3.getSettingsIntent(), view);
                break;
            case 4:
                boolean zIsChecked = internetDialogDelegateLegacy.mWiFiToggle.isChecked();
                StandaloneCoroutine standaloneCoroutine = internetDialogDelegateLegacy.mClickJob;
                if (standaloneCoroutine == null || standaloneCoroutine.isCompleted()) {
                    Context context = internetDialogDelegateLegacy.mDialog.getContext();
                    CoroutineScope coroutineScope = internetDialogDelegateLegacy.mCoroutineScope;
                    InternetDialogDelegateLegacy$$ExternalSyntheticLambda17 internetDialogDelegateLegacy$$ExternalSyntheticLambda17 = new InternetDialogDelegateLegacy$$ExternalSyntheticLambda17();
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda17.f$0 = internetDialogDelegateLegacy;
                    internetDialogDelegateLegacy$$ExternalSyntheticLambda17.f$1 = zIsChecked;
                    VarHandle.storeStoreFence();
                    internetDialogDelegateLegacy.mClickJob = SatelliteDialogUtils.mayStartSatelliteWarningDialog(context, coroutineScope, 0, internetDialogDelegateLegacy$$ExternalSyntheticLambda17);
                }
                break;
            default:
                internetDialogDelegateLegacy.mInternetDetailsContentController.mConnectivityManager.setAirplaneMode(false);
                break;
        }
    }
}
