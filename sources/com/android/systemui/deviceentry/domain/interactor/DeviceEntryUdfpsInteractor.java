package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryUdfpsInteractor {
    public final ChannelFlowTransformLatest isListeningForUdfps;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isUdfpsEnrolledAndEnabled;
    public final ReadonlyStateFlow isUdfpsSupported;
    public final ChannelFlowTransformLatest udfpsLocation;

    public DeviceEntryUdfpsInteractor(FingerprintPropertyInteractor fingerprintPropertyInteractor, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl) {
        ReadonlyStateFlow readonlyStateFlow = fingerprintPropertyInteractor.isUdfps;
        this.isUdfpsSupported = readonlyStateFlow;
        this.isUdfpsEnrolledAndEnabled = FlowKt.flowCombine(readonlyStateFlow, biometricSettingsRepositoryImpl.isFingerprintEnrolledAndEnabled, new DeviceEntryUdfpsInteractor$isUdfpsEnrolledAndEnabled$1(3, null));
        this.isListeningForUdfps = FlowKt.transformLatest(readonlyStateFlow, new DeviceEntryUdfpsInteractor$special$$inlined$flatMapLatest$1(null, deviceEntryFingerprintAuthRepository));
        this.udfpsLocation = FlowKt.transformLatest(readonlyStateFlow, new DeviceEntryUdfpsInteractor$special$$inlined$flatMapLatest$2(null, fingerprintPropertyInteractor));
    }
}
