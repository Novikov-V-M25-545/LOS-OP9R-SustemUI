package com.android.systemui.securelockdevice.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.FacePropertyInteractor;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import dagger.Lazy;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DeviceEntryBiometricSettingsInteractor f$0;
    public /* synthetic */ Lazy f$1;
    public /* synthetic */ FacePropertyInteractor f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor = this.f$0;
        return FlowKt.distinctUntilChanged(FlowKt.combine(deviceEntryBiometricSettingsInteractor.isFingerprintAuthEnrolledAndEnabled, deviceEntryBiometricSettingsInteractor.isFaceAuthEnrolledAndEnabled, ((FingerprintPropertyInteractor) this.f$1.get()).sensorInfo, this.f$2.sensorInfo, new SecureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1(5, null)));
    }
}
