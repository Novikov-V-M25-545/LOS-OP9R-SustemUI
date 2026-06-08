package com.android.systemui.qs.tiles.dialog;

import android.net.wifi.WifiManager;
import androidx.lifecycle.MutableLiveData;
import com.android.systemui.qs.tiles.dialog.InternetDialogDelegateLegacy;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiManager wifiManager;
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        boolean z = this.f$1;
        MutableLiveData mutableLiveData = internetDialogDelegateLegacy.mDataInternetContent;
        InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
        InternetDialogDelegateLegacy.InternetContent internetContent = new InternetDialogDelegateLegacy.InternetContent();
        internetContent.mShouldUpdateMobileNetwork = z;
        internetContent.mInternetDialogTitleString = internetDetailsContentController.isAirplaneModeEnabled() ? internetDetailsContentController.mContext.getText(R.string.airplane_mode) : !internetDialogDelegateLegacy.mCanConfigMobileData ? internetDetailsContentController.mContext.getText(R.string.quick_settings_wifi_label) : internetDetailsContentController.mContext.getText(R.string.quick_settings_internet_label);
        internetContent.mInternetDialogSubTitle = internetDetailsContentController.getSubtitleText(internetDialogDelegateLegacy.mIsProgressBarVisible);
        if (z) {
            internetContent.mActiveNetworkIsCellular = internetDetailsContentController.activeNetworkIsCellular();
            internetContent.mIsCarrierNetworkActive = internetDetailsContentController.isCarrierNetworkActive();
        }
        internetContent.mIsAirplaneModeEnabled = internetDetailsContentController.isAirplaneModeEnabled();
        internetContent.mHasEthernet = internetDetailsContentController.mHasEthernet;
        internetContent.mIsWifiEnabled = internetDetailsContentController.isWifiEnabled();
        boolean z2 = false;
        internetContent.mHasActiveSubIdOnDds = (internetDetailsContentController.isAirplaneModeEnabled() || internetDetailsContentController.mTelephonyManager == null) ? false : internetDetailsContentController.mHasActiveSubIdOnDds;
        internetContent.mIsDeviceLocked = internetDetailsContentController.isDeviceLocked();
        if (((LocationControllerImpl) internetDetailsContentController.mLocationController).isLocationEnabled() && (wifiManager = internetDetailsContentController.mWifiManager) != null && wifiManager.isScanAlwaysAvailable()) {
            z2 = true;
        }
        internetContent.mIsWifiScanEnabled = z2;
        internetContent.mActiveAutoSwitchNonDdsSubId = internetDetailsContentController.getActiveAutoSwitchNonDdsSubId();
        internetContent.mActiveDataSubId = internetDetailsContentController.getActiveDataSubId();
        internetContent.mCurrentSatelliteState = internetDetailsContentController.mCurrentSatelliteState;
        internetContent.mDefaultSubSignalStrengthIcon = internetDetailsContentController.getSignalStrengthDrawable(internetDialogDelegateLegacy.mDefaultDataSubId);
        mutableLiveData.postValue(internetContent);
    }
}
