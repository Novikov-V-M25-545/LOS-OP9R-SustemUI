package com.android.keyguard;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda12 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                keyguardUpdateMonitor.onBiometricAuthListeningStateForSecureLockDeviceUpdated(zBooleanValue);
                break;
            case 1:
                keyguardUpdateMonitor.onSecureLockDeviceEnabledUpdated(zBooleanValue);
                break;
            default:
                keyguardUpdateMonitor.onCommunalShowingChanged(zBooleanValue);
                break;
        }
    }
}
