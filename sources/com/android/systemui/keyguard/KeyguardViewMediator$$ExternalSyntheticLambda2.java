package com.android.systemui.keyguard;

import android.os.UserHandle;
import android.os.UserManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ KeyguardViewMediator f$0;
    public /* synthetic */ UserManager f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        UserManager userManager = this.f$1;
        UserHandle userHandle = this.f$2;
        int i = this.f$3;
        keyguardViewMediator.getClass();
        for (int i2 : userManager.getProfileIdsWithDisabled(userHandle.getIdentifier())) {
            keyguardViewMediator.mContext.sendBroadcastAsUser(KeyguardViewMediator.USER_PRESENT_INTENT, UserHandle.of(i2), null, KeyguardViewMediator.USER_PRESENT_INTENT_OPTIONS);
        }
        keyguardViewMediator.mLockPatternUtils.userPresent(i);
    }
}
