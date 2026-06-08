package com.android.keyguard;

import android.telecom.TelecomManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EmergencyButtonController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EmergencyButtonController f$0;

    public /* synthetic */ EmergencyButtonController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        boolean z = false;
        EmergencyButtonController emergencyButtonController = this.f$0;
        switch (i) {
            case 0:
                emergencyButtonController.updateEmergencyCallButton();
                break;
            case 1:
                TelecomManager telecomManager = emergencyButtonController.mTelecomManager;
                if (telecomManager != null && telecomManager.isInCall()) {
                    z = true;
                }
                boolean zIsSecure = emergencyButtonController.mLockPatternUtils.isSecure(emergencyButtonController.mSelectedUserInteractor.getSelectedUserId());
                Executor executor = emergencyButtonController.mMainExecutor;
                EmergencyButtonController$$ExternalSyntheticLambda3 emergencyButtonController$$ExternalSyntheticLambda3 = new EmergencyButtonController$$ExternalSyntheticLambda3();
                emergencyButtonController$$ExternalSyntheticLambda3.f$0 = emergencyButtonController;
                emergencyButtonController$$ExternalSyntheticLambda3.f$1 = z;
                emergencyButtonController$$ExternalSyntheticLambda3.f$2 = zIsSecure;
                VarHandle.storeStoreFence();
                executor.execute(emergencyButtonController$$ExternalSyntheticLambda3);
                break;
            default:
                TelecomManager telecomManager2 = emergencyButtonController.mTelecomManager;
                if (telecomManager2 != null && telecomManager2.isInCall()) {
                    z = true;
                }
                Executor executor2 = emergencyButtonController.mMainExecutor;
                EmergencyButtonController$$ExternalSyntheticLambda5 emergencyButtonController$$ExternalSyntheticLambda5 = new EmergencyButtonController$$ExternalSyntheticLambda5();
                emergencyButtonController$$ExternalSyntheticLambda5.f$0 = emergencyButtonController;
                emergencyButtonController$$ExternalSyntheticLambda5.f$1 = z;
                VarHandle.storeStoreFence();
                executor2.execute(emergencyButtonController$$ExternalSyntheticLambda5);
                break;
        }
    }
}
