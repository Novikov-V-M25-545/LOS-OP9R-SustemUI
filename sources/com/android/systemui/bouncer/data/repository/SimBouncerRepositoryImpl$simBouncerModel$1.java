package com.android.systemui.bouncer.data.repository;

import com.android.keyguard.KeyguardUpdateMonitor;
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
/* JADX INFO: loaded from: classes.dex */
final class SimBouncerRepositoryImpl$simBouncerModel$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimBouncerRepositoryImpl$simBouncerModel$1(KeyguardUpdateMonitor keyguardUpdateMonitor, Continuation continuation) {
        super(2, continuation);
        this.$keyguardUpdateMonitor = keyguardUpdateMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SimBouncerRepositoryImpl$simBouncerModel$1 simBouncerRepositoryImpl$simBouncerModel$1 = new SimBouncerRepositoryImpl$simBouncerModel$1(this.$keyguardUpdateMonitor, continuation);
        simBouncerRepositoryImpl$simBouncerModel$1.L$0 = obj;
        return simBouncerRepositoryImpl$simBouncerModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SimBouncerRepositoryImpl$simBouncerModel$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SimBouncerRepositoryImpl$simBouncerModel$1$callback$1 simBouncerRepositoryImpl$simBouncerModel$1$callback$1 = new SimBouncerRepositoryImpl$simBouncerModel$1$callback$1();
            simBouncerRepositoryImpl$simBouncerModel$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$keyguardUpdateMonitor.registerCallback(simBouncerRepositoryImpl$simBouncerModel$1$callback$1);
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.$keyguardUpdateMonitor;
            SimBouncerRepositoryImpl$simBouncerModel$1$$ExternalSyntheticLambda0 simBouncerRepositoryImpl$simBouncerModel$1$$ExternalSyntheticLambda0 = new SimBouncerRepositoryImpl$simBouncerModel$1$$ExternalSyntheticLambda0();
            simBouncerRepositoryImpl$simBouncerModel$1$$ExternalSyntheticLambda0.f$0 = keyguardUpdateMonitor;
            simBouncerRepositoryImpl$simBouncerModel$1$$ExternalSyntheticLambda0.f$1 = simBouncerRepositoryImpl$simBouncerModel$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, simBouncerRepositoryImpl$simBouncerModel$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
