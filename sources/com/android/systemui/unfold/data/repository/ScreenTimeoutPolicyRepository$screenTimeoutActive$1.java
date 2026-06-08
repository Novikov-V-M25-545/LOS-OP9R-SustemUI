package com.android.systemui.unfold.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenTimeoutPolicyRepository$screenTimeoutActive$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ScreenTimeoutPolicyRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenTimeoutPolicyRepository$screenTimeoutActive$1(ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenTimeoutPolicyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenTimeoutPolicyRepository$screenTimeoutActive$1 screenTimeoutPolicyRepository$screenTimeoutActive$1 = new ScreenTimeoutPolicyRepository$screenTimeoutActive$1(this.this$0, continuation);
        screenTimeoutPolicyRepository$screenTimeoutActive$1.L$0 = obj;
        return screenTimeoutPolicyRepository$screenTimeoutActive$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenTimeoutPolicyRepository$screenTimeoutActive$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 = new ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1();
            screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository = this.this$0;
            screenTimeoutPolicyRepository.powerManager.addScreenTimeoutPolicyListener(0, screenTimeoutPolicyRepository.executor, screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1);
            ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository2 = this.this$0;
            ScreenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0 screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0 = new ScreenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0();
            screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0.f$0 = screenTimeoutPolicyRepository2;
            screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0.f$1 = screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
