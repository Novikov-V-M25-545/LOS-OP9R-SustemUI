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
final class DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2 deviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2 = new DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2(2, continuation);
        deviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2.Z$0 = ((Boolean) obj).booleanValue();
        return deviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2 deviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2 = (DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        deviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2.invokeSuspend(unit);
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
        Log.d("DeviceEntrySideFpsOverlayInteractor", "showIndicatorForDeviceEntry updated: " + z);
        return Unit.INSTANCE;
    }
}
