package com.android.keyguard;

import android.R;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmergencyButtonController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ EmergencyButtonController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        EmergencyButtonController emergencyButtonController = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        View view = emergencyButtonController.mView;
        EmergencyButton emergencyButton = (EmergencyButton) view;
        boolean zHasSystemFeature = view.getContext().getPackageManager().hasSystemFeature("android.hardware.telephony.calling");
        boolean zIsSimPinSecure = emergencyButtonController.mKeyguardUpdateMonitor.isSimPinSecure();
        emergencyButton.getClass();
        if (!zHasSystemFeature) {
            z2 = false;
        } else if (z) {
            z2 = true;
        } else if (zIsSimPinSecure) {
            z2 = emergencyButton.mEnableEmergencyCallWhileSimLocked;
        }
        if (!z2) {
            emergencyButton.setVisibility(8);
        } else {
            emergencyButton.setVisibility(0);
            emergencyButton.setText(z ? R.string.lockscreen_too_many_failed_password_attempts_dialog_message : R.string.lockscreen_glogin_submit_button);
        }
    }
}
