package com.android.keyguard;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ KeyguardSecureLockDeviceBiometricAuthViewController f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KeyguardSecureLockDeviceBiometricAuthViewController keyguardSecureLockDeviceBiometricAuthViewController = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController.onInit.<anonymous>.<anonymous> (KeyguardSecureLockDeviceBiometricAuthViewController.kt:72)");
            }
            SecureLockDeviceBiometricAuthContentKt.SecureLockDeviceContent(keyguardSecureLockDeviceBiometricAuthViewController.secureLockDeviceViewModelFactory, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
