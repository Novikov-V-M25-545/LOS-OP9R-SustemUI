package com.android.systemui.keyguard.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import android.os.SystemClock;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.ErrorFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.FailFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.HelpFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.SuccessFingerprintAuthenticationStatus;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$authenticationStatus$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        sendUpdateIfFingerprint(biometricSourceType, new AcquiredFingerprintAuthenticationStatus(AuthenticationReason.DeviceEntryAuthentication.INSTANCE, i));
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        sendUpdateIfFingerprint(biometricSourceType, FailFingerprintAuthenticationStatus.INSTANCE);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        SuccessFingerprintAuthenticationStatus successFingerprintAuthenticationStatus = new SuccessFingerprintAuthenticationStatus(Boolean.FALSE);
        successFingerprintAuthenticationStatus.userId = i;
        successFingerprintAuthenticationStatus.isStrongBiometric = z;
        VarHandle.storeStoreFence();
        sendUpdateIfFingerprint(biometricSourceType, successFingerprintAuthenticationStatus);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ErrorFingerprintAuthenticationStatus errorFingerprintAuthenticationStatus = new ErrorFingerprintAuthenticationStatus(Boolean.FALSE);
        errorFingerprintAuthenticationStatus.msgId = i;
        errorFingerprintAuthenticationStatus.msg = str;
        errorFingerprintAuthenticationStatus.createdAt = jElapsedRealtime;
        VarHandle.storeStoreFence();
        sendUpdateIfFingerprint(biometricSourceType, errorFingerprintAuthenticationStatus);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
        HelpFingerprintAuthenticationStatus helpFingerprintAuthenticationStatus = new HelpFingerprintAuthenticationStatus(null);
        helpFingerprintAuthenticationStatus.msgId = i;
        helpFingerprintAuthenticationStatus.msg = str;
        VarHandle.storeStoreFence();
        sendUpdateIfFingerprint(biometricSourceType, helpFingerprintAuthenticationStatus);
    }

    public final void sendUpdateIfFingerprint(BiometricSourceType biometricSourceType, FingerprintAuthenticationStatus fingerprintAuthenticationStatus) {
        if (biometricSourceType != BiometricSourceType.FINGERPRINT) {
            return;
        }
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) this.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(fingerprintAuthenticationStatus);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("DeviceEntryFingerprintAuthRepositoryImpl", "Failed to send new fingerprint authentication status - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }
}
