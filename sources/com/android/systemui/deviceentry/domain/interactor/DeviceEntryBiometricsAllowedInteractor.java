package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryBiometricsAllowedInteractor {
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isFaceCurrentlyAllowedOnBouncer;
    public final StateFlow isFaceLockedOut;
    public final ReadonlyStateFlow isFingerprintAuthCurrentlyAllowed;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isFingerprintCurrentlyAllowedOnBouncer;
    public final StateFlow isFingerprintLockedOut;
    public final ReadonlyStateFlow isStrongFaceAuth;
    public final ReadonlyStateFlow isStrongFaceAuthLockedOut;

    public DeviceEntryBiometricsAllowedInteractor(CoroutineScope coroutineScope, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, FacePropertyRepositoryImpl facePropertyRepositoryImpl, Lazy lazy) {
        StateFlow stateFlowIsLockedOut = deviceEntryFaceAuthInteractor.isLockedOut();
        this.isFaceLockedOut = stateFlowIsLockedOut;
        ReadonlyStateFlow readonlyStateFlow = facePropertyRepositoryImpl.sensorInfo;
        DeviceEntryBiometricsAllowedInteractor$special$$inlined$map$1 deviceEntryBiometricsAllowedInteractor$special$$inlined$map$1 = new DeviceEntryBiometricsAllowedInteractor$special$$inlined$map$1();
        deviceEntryBiometricsAllowedInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) facePropertyRepositoryImpl.sensorInfo.$$delegate_0.getValue();
        boolean z = false;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(deviceEntryBiometricsAllowedInteractor$special$$inlined$map$1, coroutineScope, startedWhileSubscribedWhileSubscribed, Boolean.valueOf((faceSensorInfo != null ? faceSensorInfo.strength : null) == SensorStrength.STRONG));
        this.isStrongFaceAuth = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlowStateIn, stateFlowIsLockedOut, new DeviceEntryBiometricsAllowedInteractor$isStrongFaceAuthLockedOut$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((Boolean) readonlyStateFlowStateIn.$$delegate_0.getValue()).booleanValue() && ((Boolean) stateFlowIsLockedOut.getValue()).booleanValue()));
        this.isStrongFaceAuthLockedOut = readonlyStateFlowStateIn2;
        StateFlow stateFlow = deviceEntryFingerprintAuthInteractor.isLockedOut;
        this.isFingerprintLockedOut = stateFlow;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(stateFlow, deviceEntryBiometricSettingsInteractor.fingerprintAuthCurrentlyAllowed, readonlyStateFlowStateIn2, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled, ((SecureLockDeviceInteractor) lazy.get()).shouldListenForBiometricAuth, new DeviceEntryBiometricsAllowedInteractor$isFingerprintAuthCurrentlyAllowed$1(null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed2 = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        if (!((Boolean) stateFlow.getValue()).booleanValue() && !((Boolean) readonlyStateFlowStateIn2.$$delegate_0.getValue()).booleanValue() && ((Boolean) deviceEntryBiometricSettingsInteractor.fingerprintAuthCurrentlyAllowed.$$delegate_0.getValue()).booleanValue()) {
            z = true;
        }
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, coroutineScope, startedWhileSubscribedWhileSubscribed2, Boolean.valueOf(z));
        this.isFingerprintAuthCurrentlyAllowed = readonlyStateFlowStateIn3;
        this.isFingerprintCurrentlyAllowedOnBouncer = FlowKt.combine(((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled, deviceEntryFingerprintAuthInteractor.isSensorUnderDisplay, readonlyStateFlowStateIn3, new DeviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1(4, null));
        this.isFaceCurrentlyAllowedOnBouncer = FlowKt.combine(stateFlowIsLockedOut, deviceEntryBiometricSettingsInteractor.faceAuthCurrentlyAllowed, readonlyStateFlowStateIn2, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled, ((SecureLockDeviceInteractor) lazy.get()).shouldListenForBiometricAuth, new DeviceEntryBiometricsAllowedInteractor$isFaceCurrentlyAllowedOnBouncer$1(null));
    }
}
