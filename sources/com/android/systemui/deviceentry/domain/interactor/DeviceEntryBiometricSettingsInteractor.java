package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryBiometricSettingsInteractor {
    public final ChannelFlowTransformLatest authenticationFlags;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 faceAuthCurrentlyAllowed;
    public final ReadonlyStateFlow fingerprintAuthCurrentlyAllowed;
    public final ReadonlyStateFlow isFaceAuthEnrolledAndEnabled;
    public final ReadonlyStateFlow isFingerprintAuthEnrolledAndEnabled;

    public DeviceEntryBiometricSettingsInteractor(BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl) {
        this.authenticationFlags = biometricSettingsRepositoryImpl.authenticationFlags;
        ReadonlyStateFlow readonlyStateFlow = biometricSettingsRepositoryImpl.isFingerprintEnrolledAndEnabled;
        this.isFingerprintAuthEnrolledAndEnabled = readonlyStateFlow;
        this.fingerprintAuthCurrentlyAllowed = biometricSettingsRepositoryImpl.isFingerprintAuthCurrentlyAllowed;
        ReadonlyStateFlow readonlyStateFlow2 = biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled;
        this.isFaceAuthEnrolledAndEnabled = readonlyStateFlow2;
        this.faceAuthCurrentlyAllowed = biometricSettingsRepositoryImpl.isFaceAuthCurrentlyAllowed;
        FlowKt.flowCombine(readonlyStateFlow, readonlyStateFlow2, new DeviceEntryBiometricSettingsInteractor$fingerprintAndFaceEnrolledAndEnabled$1(3, null));
    }
}
