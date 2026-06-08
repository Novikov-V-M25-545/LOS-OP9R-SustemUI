package com.android.systemui.deviceentry.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        DeviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1 deviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1 = new DeviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1(4, (Continuation) obj4);
        deviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1.Z$0 = zBooleanValue;
        deviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1.Z$1 = zBooleanValue2;
        deviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1.Z$2 = zBooleanValue3;
        return deviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z4 = true;
        if (!z ? !(!z2 && z3) : !z3) {
            z4 = false;
        }
        return Boolean.valueOf(z4);
    }
}
