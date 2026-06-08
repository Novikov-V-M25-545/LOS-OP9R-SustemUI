package com.android.systemui.screenrecord.domain.interactor;

import com.android.systemui.screenrecord.service.IScreenRecordingService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenRecordingServiceInteractor$service$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ScreenRecordingServiceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingServiceInteractor$service$2(ScreenRecordingServiceInteractor screenRecordingServiceInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = screenRecordingServiceInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordingServiceInteractor$service$2 screenRecordingServiceInteractor$service$2 = new ScreenRecordingServiceInteractor$service$2(this.this$0, (Continuation) obj3);
        screenRecordingServiceInteractor$service$2.L$0 = (IScreenRecordingService) obj;
        screenRecordingServiceInteractor$service$2.L$1 = (IScreenRecordingService) obj2;
        return screenRecordingServiceInteractor$service$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IScreenRecordingService iScreenRecordingService = (IScreenRecordingService) this.L$0;
        IScreenRecordingService iScreenRecordingService2 = (IScreenRecordingService) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (iScreenRecordingService != null) {
            iScreenRecordingService.setCallback(null);
        }
        if (iScreenRecordingService2 != null) {
            iScreenRecordingService2.setCallback(this.this$0.serviceCallback);
            return iScreenRecordingService2;
        }
        StateFlowImpl stateFlowImpl = this.this$0.isServiceBound;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        return iScreenRecordingService2;
    }
}
