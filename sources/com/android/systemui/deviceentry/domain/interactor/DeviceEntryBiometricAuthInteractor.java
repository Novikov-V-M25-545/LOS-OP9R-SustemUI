package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryBiometricAuthInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 biometricMode;
    public final DeviceEntryBiometricAuthInteractor$special$$inlined$map$1 faceOnly;
    public final ChannelFlowTransformLatest faceOnlyFaceFailure;

    public DeviceEntryBiometricAuthInteractor(BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(biometricSettingsRepositoryImpl.isFingerprintEnrolledAndEnabled, biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, new DeviceEntryBiometricAuthInteractor$biometricMode$1(3, null));
        this.biometricMode = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        DeviceEntryBiometricAuthInteractor$special$$inlined$map$1 deviceEntryBiometricAuthInteractor$special$$inlined$map$1 = new DeviceEntryBiometricAuthInteractor$special$$inlined$map$1(0);
        deviceEntryBiometricAuthInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.faceOnly = deviceEntryBiometricAuthInteractor$special$$inlined$map$1;
        this.faceOnlyFaceFailure = FlowKt.transformLatest(deviceEntryBiometricAuthInteractor$special$$inlined$map$1, new DeviceEntryBiometricAuthInteractor$special$$inlined$flatMapLatest$1(null, deviceEntryFaceAuthInteractor));
    }
}
