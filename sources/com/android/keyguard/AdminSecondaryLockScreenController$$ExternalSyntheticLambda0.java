package com.android.keyguard;

import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AdminSecondaryLockScreenController$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    public /* synthetic */ AdminSecondaryLockScreenController f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f$0.hide();
        Log.d("AdminSecondaryLockScreenController", "KeyguardClient service died");
    }
}
