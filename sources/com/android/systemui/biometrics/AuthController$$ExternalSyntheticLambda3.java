package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthController;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AuthController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((AuthController) obj).updateUdfpsLocation();
                break;
            case 1:
                AuthController authController = (AuthController) obj;
                authController.mExecution.assertIsMainThread();
                authController.closeDialog(3, "owner not in foreground");
                break;
            default:
                AuthController authController2 = AuthController.this;
                authController2.mExecution.assertIsMainThread();
                authController2.mFaceManager.registerBiometricStateListener(new AuthController.AnonymousClass4(authController2, 1));
                Iterator it = ((HashSet) authController2.mCallbacks).iterator();
                while (it.hasNext()) {
                    ((AuthController.Callback) it.next()).onAllAuthenticatorsRegistered(8);
                }
                break;
        }
    }
}
