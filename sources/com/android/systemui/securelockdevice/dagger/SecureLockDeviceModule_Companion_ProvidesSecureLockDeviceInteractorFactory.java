package com.android.systemui.securelockdevice.dagger;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.domain.interactor.FacePropertyInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepositoryImpl;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SecureLockDeviceModule_Companion_ProvidesSecureLockDeviceInteractorFactory implements Provider {
    public static SecureLockDeviceInteractor providesSecureLockDeviceInteractor(CoroutineScope coroutineScope, LogBuffer logBuffer, SecureLockDeviceRepositoryImpl secureLockDeviceRepositoryImpl, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, Lazy lazy, FacePropertyInteractor facePropertyInteractor, LockPatternUtils lockPatternUtils, AuthenticationPolicyManager authenticationPolicyManager, SelectedUserInteractor selectedUserInteractor, Lazy lazy2) {
        return new SecureLockDeviceInteractor(coroutineScope, logBuffer, secureLockDeviceRepositoryImpl, deviceEntryBiometricSettingsInteractor, systemUIDeviceEntryFaceAuthInteractor, lazy, facePropertyInteractor, lockPatternUtils, authenticationPolicyManager, selectedUserInteractor, lazy2);
    }
}
