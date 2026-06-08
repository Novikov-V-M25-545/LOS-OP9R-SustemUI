package com.android.systemui.user.data.repository;

import com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel;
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
public final class UserSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UserSwitcherRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1(UserSwitcherRepositoryImpl userSwitcherRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = userSwitcherRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        UserSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1 userSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1 = new UserSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        userSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        userSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return userSwitcherRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                UserSwitcherRepositoryImpl userSwitcherRepositoryImpl = this.this$0;
                flowFlowOf = FlowKt.flowCombine(userSwitcherRepositoryImpl.currentUserName, userSwitcherRepositoryImpl.currentUserInfo, new UserSwitcherRepositoryImpl$userSwitcherStatus$1$1(3, null));
            } else {
                flowFlowOf = FlowKt.flowOf(UserSwitcherStatusModel.Disabled.INSTANCE);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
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
