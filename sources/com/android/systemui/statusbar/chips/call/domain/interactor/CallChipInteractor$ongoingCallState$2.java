package com.android.systemui.statusbar.chips.call.domain.interactor;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class CallChipInteractor$ongoingCallState$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CallChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallChipInteractor$ongoingCallState$2(CallChipInteractor callChipInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = callChipInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CallChipInteractor$ongoingCallState$2 callChipInteractor$ongoingCallState$2 = new CallChipInteractor$ongoingCallState$2(this.this$0, continuation);
        callChipInteractor$ongoingCallState$2.L$0 = obj;
        return callChipInteractor$ongoingCallState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CallChipInteractor$ongoingCallState$2 callChipInteractor$ongoingCallState$2 = (CallChipInteractor$ongoingCallState$2) create((OngoingCallModel) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        callChipInteractor$ongoingCallState$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingCallModel ongoingCallModel = (OngoingCallModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Logger logger = this.this$0.logger;
        CallChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0 callChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0 = new CallChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0();
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, callChipInteractor$ongoingCallState$2$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(ongoingCallModel.logString());
        logger.getBuffer().commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
