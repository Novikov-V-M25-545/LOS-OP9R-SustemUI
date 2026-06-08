package com.android.keyguard;

import com.android.keyguard.KeyguardUpdateMonitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardUpdateMonitor.AnonymousClass2 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardUpdateMonitor.AnonymousClass2 anonymousClass2 = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        boolean z = this.f$3;
        if (i != 2) {
            anonymousClass2.getClass();
        } else {
            KeyguardUpdateMonitor.this.mBiometricEnabledForUser.put(i2, z);
            KeyguardUpdateMonitor.this.updateFingerprintListeningState(2);
        }
    }
}
