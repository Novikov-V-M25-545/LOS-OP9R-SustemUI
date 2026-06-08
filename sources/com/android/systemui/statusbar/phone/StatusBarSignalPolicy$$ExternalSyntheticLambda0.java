package com.android.systemui.statusbar.phone;

import com.android.internal.net.VpnConfig;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarSignalPolicy$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarSignalPolicy f$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean vpnValidationStatus;
        StatusBarSignalPolicy statusBarSignalPolicy = this.f$0;
        String str = statusBarSignalPolicy.mSlotVpn;
        StatusBarIconController statusBarIconController = statusBarSignalPolicy.mIconController;
        SecurityControllerImpl securityControllerImpl = (SecurityControllerImpl) statusBarSignalPolicy.mSecurityController;
        boolean zIsVpnEnabled = securityControllerImpl.isVpnEnabled();
        boolean zIsVpnBranded = securityControllerImpl.isVpnBranded();
        VpnConfig vpnConfig = (VpnConfig) securityControllerImpl.mCurrentVpns.get(securityControllerImpl.mVpnUserId);
        if (vpnConfig == null) {
            int[] enabledProfileIds = securityControllerImpl.mUserManager.getEnabledProfileIds(securityControllerImpl.mVpnUserId);
            int length = enabledProfileIds.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    vpnValidationStatus = true;
                    break;
                }
                VpnConfig vpnConfig2 = (VpnConfig) securityControllerImpl.mCurrentVpns.get(enabledProfileIds[i]);
                if (vpnConfig2 != null && !securityControllerImpl.getVpnValidationStatus(vpnConfig2)) {
                    vpnValidationStatus = false;
                    break;
                }
                i++;
            }
        } else {
            vpnValidationStatus = securityControllerImpl.getVpnValidationStatus(vpnConfig);
        }
        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
        statusBarIconControllerImpl.setIcon(statusBarSignalPolicy.mContext.getResources().getString(R.string.accessibility_vpn_on), str, zIsVpnBranded ? vpnValidationStatus ? R.drawable.stat_sys_branded_vpn : R.drawable.stat_sys_no_internet_branded_vpn : vpnValidationStatus ? R.drawable.stat_sys_vpn_ic : R.drawable.stat_sys_no_internet_vpn_ic);
        statusBarIconControllerImpl.setIconVisibility(str, zIsVpnEnabled);
    }
}
