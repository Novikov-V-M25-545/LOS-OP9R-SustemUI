package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ StateFlow $alphaForTransitionsAndShade$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SharedNotificationContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1(Continuation continuation, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, StateFlow stateFlow) {
        super(3, continuation);
        this.this$0 = sharedNotificationContainerViewModel;
        this.$alphaForTransitionsAndShade$inlined = stateFlow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1 sharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1 = new SharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$alphaForTransitionsAndShade$inlined);
        sharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1.L$1 = obj2;
        return sharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = ((Boolean) obj2).booleanValue() ? this.this$0.alphaForShadeAndQsExpansion : this.$alphaForTransitionsAndShade$inlined;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, this) == coroutineSingletons) {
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
