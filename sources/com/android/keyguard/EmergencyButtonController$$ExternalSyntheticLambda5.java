package com.android.keyguard;

import android.app.ActivityOptions;
import android.os.UserHandle;
import android.telecom.TelecomManager;
import android.util.Log;
import com.android.keyguard.EmergencyButtonController;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmergencyButtonController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ EmergencyButtonController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        EmergencyButtonController emergencyButtonController = this.f$0;
        if (this.f$1) {
            emergencyButtonController.mTelecomManager.showInCallScreen(false);
            EmergencyButtonController.EmergencyButtonCallback emergencyButtonCallback = emergencyButtonController.mEmergencyButtonCallback;
            if (emergencyButtonCallback != null) {
                emergencyButtonCallback.onEmergencyButtonClickedWhenInCall();
                return;
            }
            return;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = emergencyButtonController.mKeyguardUpdateMonitor;
        keyguardUpdateMonitor.getClass();
        Assert.isMainThread();
        keyguardUpdateMonitor.handleReportEmergencyCallAction();
        TelecomManager telecomManager = emergencyButtonController.mTelecomManager;
        if (telecomManager == null) {
            Log.wtf("EmergencyButton", "TelecomManager was null, cannot launch emergency dialer");
        } else {
            emergencyButtonController.mView.getContext().startActivityAsUser(telecomManager.createLaunchEmergencyDialerIntent(null).setFlags(343932928).putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", 1), ActivityOptions.makeCustomAnimation(emergencyButtonController.mView.getContext(), 0, 0).toBundle(), new UserHandle(emergencyButtonController.mSelectedUserInteractor.getSelectedUserId()));
        }
    }
}
