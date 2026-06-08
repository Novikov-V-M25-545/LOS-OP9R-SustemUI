package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFingerprintAuthInteractor {
    public final Flow authenticationStatus;
    public final DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 fingerprintError;
    public final DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 fingerprintFailure;
    public final DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 fingerprintHelp;
    public final DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 fingerprintSuccess;
    public final ReadonlyStateFlow isEngaged;
    public final StateFlow isLockedOut;
    public final Flow isRunning;
    public final ReadonlyStateFlow isSensorUnderDisplay;

    public DeviceEntryFingerprintAuthInteractor(DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, CoroutineScope coroutineScope) {
        DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = (DeviceEntryFingerprintAuthRepositoryImpl) deviceEntryFingerprintAuthRepository;
        this.isRunning = deviceEntryFingerprintAuthRepositoryImpl.isRunning();
        this.isEngaged = deviceEntryFingerprintAuthRepositoryImpl.isEngaged;
        this.authenticationStatus = deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus();
        this.isLockedOut = (StateFlow) deviceEntryFingerprintAuthRepositoryImpl.isLockedOut$delegate.getValue();
        Flow authenticationStatus = deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$1 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(1);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationStatus;
        VarHandle.storeStoreFence();
        this.fingerprintFailure = deviceEntryFingerprintAuthInteractor$special$$inlined$map$1;
        Flow authenticationStatus2 = deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$12 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(2);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = authenticationStatus2;
        VarHandle.storeStoreFence();
        this.fingerprintError = deviceEntryFingerprintAuthInteractor$special$$inlined$map$12;
        Flow authenticationStatus3 = deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$13 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(3);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = authenticationStatus3;
        VarHandle.storeStoreFence();
        this.fingerprintHelp = deviceEntryFingerprintAuthInteractor$special$$inlined$map$13;
        Flow authenticationStatus4 = deviceEntryFingerprintAuthRepositoryImpl.getAuthenticationStatus();
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$14 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(4);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = authenticationStatus4;
        VarHandle.storeStoreFence();
        this.fingerprintSuccess = deviceEntryFingerprintAuthInteractor$special$$inlined$map$14;
        ReadonlyStateFlow readonlyStateFlow = fingerprintPropertyRepositoryImpl.sensorType;
        DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$15 = new DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1(0);
        deviceEntryFingerprintAuthInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isSensorUnderDisplay = FlowKt.stateIn(deviceEntryFingerprintAuthInteractor$special$$inlined$map$15, coroutineScope, SharingStarted.Companion.Eagerly, Boolean.valueOf(((FingerprintSensorType) readonlyStateFlow.$$delegate_0.getValue()).isUdfps()));
    }
}
