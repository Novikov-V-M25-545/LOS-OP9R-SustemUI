package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1 deviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1 = new DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1(2, continuation);
        deviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1.Z$0 = ((Boolean) obj).booleanValue();
        return deviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1 deviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1 = (DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        deviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("DeviceEntrySideFpsOverlayInteractor", "showIndicatorForAlternateBouncer updated: " + z);
        return Unit.INSTANCE;
    }
}
