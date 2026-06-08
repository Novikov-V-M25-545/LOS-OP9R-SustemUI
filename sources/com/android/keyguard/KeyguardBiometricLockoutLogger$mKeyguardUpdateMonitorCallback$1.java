package com.android.keyguard;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardBiometricLockoutLogger;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBiometricLockoutLogger$mKeyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardBiometricLockoutLogger this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
        KeyguardBiometricLockoutLogger keyguardBiometricLockoutLogger = this.this$0;
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardBiometricLockoutLogger.keyguardUpdateMonitor;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            boolean zIsFingerprintLockedOut = keyguardUpdateMonitor.isFingerprintLockedOut();
            if (zIsFingerprintLockedOut && !keyguardBiometricLockoutLogger.fingerprintLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            } else if (!zIsFingerprintLockedOut && keyguardBiometricLockoutLogger.fingerprintLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FINGERPRINT_LOCKED_OUT_RESET, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            }
            keyguardBiometricLockoutLogger.fingerprintLockedOut = zIsFingerprintLockedOut;
            return;
        }
        if (biometricSourceType == BiometricSourceType.FACE) {
            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = keyguardUpdateMonitor.mFaceAuthInteractor;
            boolean z = systemUIDeviceEntryFaceAuthInteractor != null && ((Boolean) systemUIDeviceEntryFaceAuthInteractor.isLockedOut.getValue()).booleanValue();
            if (z && !keyguardBiometricLockoutLogger.faceLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            } else if (!z && keyguardBiometricLockoutLogger.faceLockedOut) {
                keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_FACE_LOCKED_OUT_RESET, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
            }
            keyguardBiometricLockoutLogger.faceLockedOut = z;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        KeyguardBiometricLockoutLogger keyguardBiometricLockoutLogger = this.this$0;
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardBiometricLockoutLogger.keyguardUpdateMonitor;
        if (i != keyguardBiometricLockoutLogger.selectedUserInteractor.getSelectedUserId()) {
            return;
        }
        int strongAuthForUser = keyguardUpdateMonitor.mStrongAuthTracker.getStrongAuthForUser(i);
        boolean zIsEncryptedOrLockdown = keyguardUpdateMonitor.isEncryptedOrLockdown(i);
        boolean z = (strongAuthForUser & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0;
        if ((zIsEncryptedOrLockdown || z) && !keyguardBiometricLockoutLogger.encryptedOrLockdown) {
            keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_ENCRYPTED_OR_LOCKDOWN, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
        }
        keyguardBiometricLockoutLogger.encryptedOrLockdown = zIsEncryptedOrLockdown;
        boolean z2 = (strongAuthForUser & 64) != 0;
        if (z2 && !keyguardBiometricLockoutLogger.unattendedUpdate) {
            keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_UNATTENDED_UPDATE, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
        }
        keyguardBiometricLockoutLogger.unattendedUpdate = z2;
        boolean z3 = ((strongAuthForUser & 16) == 0 && (strongAuthForUser & 128) == 0) ? false : true;
        if (z3 && !keyguardBiometricLockoutLogger.timeout) {
            keyguardBiometricLockoutLogger.uiEventLogger.log(KeyguardBiometricLockoutLogger.PrimaryAuthRequiredEvent.PRIMARY_AUTH_REQUIRED_TIMEOUT, keyguardBiometricLockoutLogger.sessionTracker.getSessionId(1));
        }
        keyguardBiometricLockoutLogger.timeout = z3;
    }
}
