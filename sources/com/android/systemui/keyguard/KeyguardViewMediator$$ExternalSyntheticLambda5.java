package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        keyguardViewMediator.getClass();
        try {
            keyguardViewMediator.mStatusBarService.disableForUser(i, keyguardViewMediator.mStatusBarDisableToken, keyguardViewMediator.mContext.getPackageName(), keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
        } catch (RemoteException e) {
            Log.d("KeyguardViewMediator", str + " " + i, e);
        }
    }
}
