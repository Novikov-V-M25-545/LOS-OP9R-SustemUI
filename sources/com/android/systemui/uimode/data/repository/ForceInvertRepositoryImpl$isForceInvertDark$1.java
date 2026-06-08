package com.android.systemui.uimode.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ForceInvertRepositoryImpl$isForceInvertDark$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ForceInvertRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForceInvertRepositoryImpl$isForceInvertDark$1(ForceInvertRepositoryImpl forceInvertRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = forceInvertRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ForceInvertRepositoryImpl$isForceInvertDark$1 forceInvertRepositoryImpl$isForceInvertDark$1 = new ForceInvertRepositoryImpl$isForceInvertDark$1(this.this$0, continuation);
        forceInvertRepositoryImpl$isForceInvertDark$1.L$0 = obj;
        return forceInvertRepositoryImpl$isForceInvertDark$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForceInvertRepositoryImpl$isForceInvertDark$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ForceInvertRepositoryImpl$isForceInvertDark$1$listener$1 forceInvertRepositoryImpl$isForceInvertDark$1$listener$1 = new ForceInvertRepositoryImpl$isForceInvertDark$1$listener$1();
            forceInvertRepositoryImpl$isForceInvertDark$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ForceInvertRepositoryImpl forceInvertRepositoryImpl = this.this$0;
            forceInvertRepositoryImpl.uiModeManager.addForceInvertStateChangeListener(ExecutorsKt.asExecutor(forceInvertRepositoryImpl.bgDispatcher), forceInvertRepositoryImpl$isForceInvertDark$1$listener$1);
            ForceInvertRepositoryImpl forceInvertRepositoryImpl2 = this.this$0;
            ForceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0 forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0 = new ForceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0();
            forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0.f$0 = forceInvertRepositoryImpl2;
            forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0.f$1 = forceInvertRepositoryImpl$isForceInvertDark$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
