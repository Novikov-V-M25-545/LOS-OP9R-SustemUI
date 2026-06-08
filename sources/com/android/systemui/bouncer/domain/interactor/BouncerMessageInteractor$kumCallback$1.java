package com.android.systemui.bouncer.domain.interactor;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.data.repository.BouncerMessageRepositoryImpl;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.wm.shell.R;
import dagger.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerMessageInteractor$kumCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DeviceEntryBiometricsAllowedInteractor $deviceEntryBiometricsAllowedInteractor;
    public /* synthetic */ BouncerMessageInteractor this$0;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
        if (bouncerMessageInteractor.repository.messageSource == BiometricSourceType.FACE && i == 20) {
            bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), null);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        BouncerMessageModel message;
        DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor = this.$deviceEntryBiometricsAllowedInteractor;
        BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
        ReadonlyStateFlow readonlyStateFlow = bouncerMessageInteractor.isFingerprintAuthCurrentlyAllowedOnBouncer;
        if (biometricSourceType == BiometricSourceType.FACE && ((Boolean) deviceEntryBiometricsAllowedInteractor.isFaceLockedOut.getValue()).booleanValue()) {
            return;
        }
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && ((Boolean) deviceEntryBiometricsAllowedInteractor.isFingerprintLockedOut.getValue()).booleanValue()) {
            return;
        }
        int i = biometricSourceType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[biometricSourceType.ordinal()];
        if (i == 1) {
            BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
            AuthenticationMethodModel authModel = BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode());
            Integer numValueOf = Integer.valueOf(R.string.kg_fp_not_recognized);
            message = BouncerMessageInteractorKt.toMessage(Intrinsics.areEqual(authModel, AuthenticationMethodModel.Biometric.INSTANCE) ? new Pair(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf) : Intrinsics.areEqual(authModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_bio_try_again_or_pattern)) : Intrinsics.areEqual(authModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_bio_try_again_or_password)) : Intrinsics.areEqual(authModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_bio_try_again_or_pin)) : BouncerMessageStrings.EmptyMessage);
        } else if (i != 2) {
            BouncerMessageStrings bouncerMessageStrings2 = BouncerMessageStrings.INSTANCE;
            message = BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.defaultMessage(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode()), ((Boolean) readonlyStateFlow.$$delegate_0.getValue()).booleanValue(), ((Boolean) bouncerMessageInteractor.isFaceAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), false));
        } else {
            BouncerMessageStrings bouncerMessageStrings3 = BouncerMessageStrings.INSTANCE;
            message = BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.incorrectFaceInput(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode()), ((Boolean) readonlyStateFlow.$$delegate_0.getValue()).booleanValue()));
        }
        bouncerMessageInteractor.setMessage(message, biometricSourceType);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
        Lazy lazy = bouncerMessageInteractor.secureLockDeviceInteractor;
        if (!((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled.$$delegate_0.getValue()).booleanValue()) {
            bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), biometricSourceType);
            return;
        }
        BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
        BouncerMessageModel message = BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.authRequiredForSecureLockDeviceStrongBiometricAuth(((Boolean) ((StateFlow) ((SecureLockDeviceInteractor) lazy.get()).hasFingerprint$delegate.getValue()).getValue()).booleanValue(), ((Boolean) ((StateFlow) ((SecureLockDeviceInteractor) lazy.get()).hasFace$delegate.getValue()).getValue()).booleanValue()));
        BouncerMessageRepositoryImpl bouncerMessageRepositoryImpl = bouncerMessageInteractor.repository;
        bouncerMessageRepositoryImpl._bouncerMessage.setValue(message);
        bouncerMessageRepositoryImpl.messageSource = biometricSourceType;
    }
}
