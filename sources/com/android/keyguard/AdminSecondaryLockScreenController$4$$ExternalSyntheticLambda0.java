package com.android.keyguard;

import android.util.Log;
import com.android.keyguard.AdminSecondaryLockScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AdminSecondaryLockScreenController$4$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AdminSecondaryLockScreenController.AnonymousClass4 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AdminSecondaryLockScreenController.AnonymousClass4 anonymousClass4 = this.f$0;
        anonymousClass4.this$0.dismiss(this.f$1);
        Log.w("AdminSecondaryLockScreenController", "Timed out waiting for secondary lockscreen content.");
    }
}
