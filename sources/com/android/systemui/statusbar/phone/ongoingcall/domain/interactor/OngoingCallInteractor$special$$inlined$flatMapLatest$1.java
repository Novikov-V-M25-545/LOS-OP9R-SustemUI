package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingCallInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OngoingCallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingCallInteractor$special$$inlined$flatMapLatest$1(OngoingCallInteractor ongoingCallInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = ongoingCallInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OngoingCallInteractor$special$$inlined$flatMapLatest$1 ongoingCallInteractor$special$$inlined$flatMapLatest$1 = new OngoingCallInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        ongoingCallInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        ongoingCallInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return ongoingCallInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowCombine;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) obj2;
            OngoingCallInteractor ongoingCallInteractor = this.this$0;
            Logger logger = ongoingCallInteractor.logger;
            if (activeNotificationModel == null) {
                Logger.d$default(logger, "No active call notification - hiding chip", null, 2, null);
                flowFlowCombine = FlowKt.flowOf(OngoingCallModel.NoCall.INSTANCE);
            } else {
                flowFlowCombine = FlowKt.flowCombine(FlowKt.flowOf(activeNotificationModel), ongoingCallInteractor.activityManagerRepository.createIsAppVisibleFlow(activeNotificationModel.uid, logger, "OngoingCall"), new OngoingCallInteractor$createOngoingCallStateFlow$1(ongoingCallInteractor, null));
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowCombine, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
