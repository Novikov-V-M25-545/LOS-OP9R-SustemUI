package com.android.systemui.doze;

import android.R;
import android.provider.Settings;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.biometrics.UdfpsController$$ExternalSyntheticLambda1;
import com.android.systemui.biometrics.UdfpsControllerOverlay;
import com.google.android.msdl.data.model.MSDLToken;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float[] f$3;

    @Override // java.lang.Runnable
    public final void run() {
        DozeTriggers dozeTriggers = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float[] fArr = this.f$3;
        AuthController authController = dozeTriggers.mAuthController;
        int i = (int) f;
        int i2 = (int) f2;
        float f3 = fArr[3];
        float f4 = fArr[4];
        UdfpsController udfpsController = authController.mUdfpsController;
        if (udfpsController == null || udfpsController.mIsAodInterruptActive) {
            return;
        }
        if (!udfpsController.mKeyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            if (udfpsController.mFalsingManager.isFalseLongTap(1)) {
                return;
            }
            udfpsController.mKeyguardViewManager.showPrimaryBouncer("UdfpsController#onAodInterrupt", true);
            udfpsController.mMsdlPlayer.playToken(MSDLToken.LONG_PRESS, null);
            return;
        }
        UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
        long j = udfpsControllerOverlay != null ? udfpsControllerOverlay.requestId : -1L;
        UdfpsController$$ExternalSyntheticLambda1 udfpsController$$ExternalSyntheticLambda1 = new UdfpsController$$ExternalSyntheticLambda1();
        udfpsController$$ExternalSyntheticLambda1.f$0 = udfpsController;
        udfpsController$$ExternalSyntheticLambda1.f$1 = j;
        udfpsController$$ExternalSyntheticLambda1.f$2 = i;
        udfpsController$$ExternalSyntheticLambda1.f$3 = i2;
        udfpsController$$ExternalSyntheticLambda1.f$4 = f4;
        udfpsController$$ExternalSyntheticLambda1.f$5 = f3;
        VarHandle.storeStoreFence();
        udfpsController.mAodInterruptRunnable = udfpsController$$ExternalSyntheticLambda1;
        if ((!udfpsController.mContext.getResources().getBoolean(R.bool.config_silenceRingerOnSleepKey) || Settings.Secure.getIntForUser(udfpsController.mContext.getContentResolver(), "screen_off_udfps_enabled", 0, udfpsController.mContext.getUserId()) == 0) && !udfpsController.mScreenOn) {
            return;
        }
        udfpsController.mAodInterruptRunnable.run();
        udfpsController.mAodInterruptRunnable = null;
    }
}
