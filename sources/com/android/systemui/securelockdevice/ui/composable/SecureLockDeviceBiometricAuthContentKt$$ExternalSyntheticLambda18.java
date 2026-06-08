package com.android.systemui.securelockdevice.ui.composable;

import com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda18 implements Function0 {
    public /* synthetic */ SecureLockDeviceBouncerActionButtonModel f$0;
    public /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SecureLockDeviceBouncerActionButtonModel secureLockDeviceBouncerActionButtonModel = this.f$0;
        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.f$1;
        if (secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.ConfirmStrongBiometricAuthButtonModel) {
            secureLockDeviceBiometricAuthContentViewModel.onConfirmButtonClicked();
        } else {
            if (!(secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.TryAgainButtonModel)) {
                throw new NoWhenBranchMatchedException();
            }
            secureLockDeviceBiometricAuthContentViewModel.showAuthenticating(true);
            SecureLockDeviceInteractor secureLockDeviceInteractor = secureLockDeviceBiometricAuthContentViewModel.secureLockDeviceInteractor;
            secureLockDeviceInteractor.logBuffer.log("SecureLockDeviceInteractor", LogLevel.DEBUG, "onRetryBiometricAuth", null);
            StateFlowImpl stateFlowImpl = secureLockDeviceInteractor.secureLockDeviceRepository.suppressBouncerMessageUpdates;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            StateFlowImpl stateFlowImpl2 = secureLockDeviceInteractor._showTryAgainButton;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool);
            StateFlowImpl stateFlowImpl3 = secureLockDeviceInteractor._showingError;
            stateFlowImpl3.getClass();
            stateFlowImpl3.updateState(null, bool);
            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = secureLockDeviceInteractor.deviceEntryFaceAuthInteractor;
            systemUIDeviceEntryFaceAuthInteractor.getClass();
            systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD, false);
        }
        return Unit.INSTANCE;
    }
}
