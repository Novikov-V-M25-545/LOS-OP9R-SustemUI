package com.android.systemui.biometrics;

import android.R;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ AuthController f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AuthController authController = this.f$0;
        int i = this.f$1;
        AuthContainerView authContainerView = authController.mCurrentDialog;
        String string = authController.mContext.getString(R.string.factorytest_reboot);
        if (authContainerView.mBiometricView == null) {
            Log.e("AuthContainerView", "onAuthenticationFailed(): mBiometricView is null");
        } else {
            authContainerView.mFailedModalities.add(Integer.valueOf(i));
            authContainerView.mBiometricView.onAuthenticationFailed(i, string);
        }
    }
}
