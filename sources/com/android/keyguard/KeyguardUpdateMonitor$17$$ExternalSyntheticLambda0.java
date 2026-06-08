package com.android.keyguard;

import com.android.keyguard.KeyguardUpdateMonitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor.AnonymousClass17 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardUpdateMonitor.AnonymousClass17 anonymousClass17 = this.f$0;
        switch (i) {
            case 0:
                KeyguardUpdateMonitor keyguardUpdateMonitor = anonymousClass17.this$0;
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
            default:
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = anonymousClass17.this$0;
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor2.updateFingerprintListeningState(2);
                break;
        }
    }
}
