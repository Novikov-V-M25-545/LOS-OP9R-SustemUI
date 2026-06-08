package com.android.keyguard;

import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda5 implements Predicate {
    public /* synthetic */ KeyguardUpdateMonitorCallback f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = this.f$0;
        int i = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
        return ((WeakReference) obj).get() == keyguardUpdateMonitorCallback;
    }
}
