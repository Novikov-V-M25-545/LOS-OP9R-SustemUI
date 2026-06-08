package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ String f$3;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        String str = this.f$3;
        keyguardViewMediator.getClass();
        Log.d("KeyguardViewMediator", "updateActivityLockScreenState(" + z + ", " + z2 + ", " + str + ")");
        if (z) {
            keyguardViewMediator.notifyLockNowCallback();
        }
        try {
            keyguardViewMediator.mActivityTaskManagerService.setLockScreenShown(z, z2);
        } catch (RemoteException unused) {
        }
    }
}
