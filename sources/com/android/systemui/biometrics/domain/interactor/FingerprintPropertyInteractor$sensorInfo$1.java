package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FingerprintPropertyInteractor$sensorInfo$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FingerprintPropertyInteractor$sensorInfo$1 fingerprintPropertyInteractor$sensorInfo$1 = new FingerprintPropertyInteractor$sensorInfo$1(3, (Continuation) obj3);
        fingerprintPropertyInteractor$sensorInfo$1.L$0 = (FingerprintSensorType) obj;
        fingerprintPropertyInteractor$sensorInfo$1.L$1 = (SensorStrength) obj2;
        return fingerprintPropertyInteractor$sensorInfo$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FingerprintSensorType fingerprintSensorType = (FingerprintSensorType) this.L$0;
        SensorStrength sensorStrength = (SensorStrength) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new FingerprintSensorInfo(fingerprintSensorType, sensorStrength);
    }
}
