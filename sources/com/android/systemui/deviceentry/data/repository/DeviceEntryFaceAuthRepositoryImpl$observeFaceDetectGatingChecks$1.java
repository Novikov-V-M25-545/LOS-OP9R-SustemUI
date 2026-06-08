package com.android.systemui.deviceentry.data.repository;

import android.os.CancellationSignal;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryFaceAuthRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1 deviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1 = new DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1(this.this$0, continuation);
        deviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1.Z$0 = ((Boolean) obj).booleanValue();
        return deviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1 deviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1 = (DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        deviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1.invokeSuspend(unit);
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
        if (!z) {
            DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = this.this$0;
            StateFlowImpl stateFlowImpl = deviceEntryFaceAuthRepositoryImpl._isDetectRunning;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            CancellationSignal cancellationSignal = deviceEntryFaceAuthRepositoryImpl.detectCancellationSignal;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
            deviceEntryFaceAuthRepositoryImpl.detectCancellationSignal = null;
        }
        return Unit.INSTANCE;
    }
}
