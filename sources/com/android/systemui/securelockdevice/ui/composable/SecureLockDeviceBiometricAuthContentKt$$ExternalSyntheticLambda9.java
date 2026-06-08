package com.android.systemui.securelockdevice.ui.composable;

import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.f$0;
        switch (i) {
            case 0:
                secureLockDeviceBiometricAuthContentViewModel.onConfirmButtonClicked();
                break;
            default:
                Runnable runnable = secureLockDeviceBiometricAuthContentViewModel.secureLockDeviceInteractor.disappearAnimationFinishedRunnable;
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
