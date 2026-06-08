package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActiveUnlockInteractor$activeUnlockAllowed$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        ActiveUnlockInteractor$activeUnlockAllowed$1 activeUnlockInteractor$activeUnlockAllowed$1 = new ActiveUnlockInteractor$activeUnlockAllowed$1(4, (Continuation) obj4);
        activeUnlockInteractor$activeUnlockAllowed$1.Z$0 = zBooleanValue;
        activeUnlockInteractor$activeUnlockAllowed$1.L$0 = (DeviceUnlockStatus) obj2;
        activeUnlockInteractor$activeUnlockAllowed$1.Z$1 = zBooleanValue2;
        return activeUnlockInteractor$activeUnlockAllowed$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) this.L$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf((z || deviceUnlockStatus.isUnlocked || !z2) ? false : true);
    }
}
