package com.android.systemui.securelockdevice.domain.interactor;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        SecureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1 secureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1 = new SecureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1(5, (Continuation) obj5);
        secureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1.Z$0 = zBooleanValue;
        secureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1.Z$1 = zBooleanValue2;
        secureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1.L$0 = (FingerprintSensorInfo) obj3;
        secureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1.L$1 = (FaceSensorInfo) obj4;
        return secureLockDeviceInteractor$enrolledStrongBiometricModalities$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        FingerprintSensorInfo fingerprintSensorInfo = (FingerprintSensorInfo) this.L$0;
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z3 = false;
        boolean z4 = z && fingerprintSensorInfo.strength == SensorStrength.STRONG;
        if (z2) {
            if ((faceSensorInfo != null ? faceSensorInfo.strength : null) == SensorStrength.STRONG) {
                z3 = true;
            }
        }
        return (z4 && z3) ? new BiometricModalities(fingerprintSensorInfo, faceSensorInfo) : z4 ? new BiometricModalities(fingerprintSensorInfo, null) : z3 ? new BiometricModalities(null, faceSensorInfo) : new BiometricModalities(null, null);
    }
}
