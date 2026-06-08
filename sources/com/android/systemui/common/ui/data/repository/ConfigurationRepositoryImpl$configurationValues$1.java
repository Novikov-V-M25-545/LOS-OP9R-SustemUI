package com.android.systemui.common.ui.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ConfigurationRepositoryImpl$configurationValues$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ConfigurationRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationRepositoryImpl$configurationValues$1(ConfigurationRepositoryImpl configurationRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = configurationRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ConfigurationRepositoryImpl$configurationValues$1 configurationRepositoryImpl$configurationValues$1 = new ConfigurationRepositoryImpl$configurationValues$1(this.this$0, continuation);
        configurationRepositoryImpl$configurationValues$1.L$0 = obj;
        return configurationRepositoryImpl$configurationValues$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConfigurationRepositoryImpl$configurationValues$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConfigurationRepositoryImpl$configurationValues$1$callback$1 configurationRepositoryImpl$configurationValues$1$callback$1 = new ConfigurationRepositoryImpl$configurationValues$1$callback$1();
            configurationRepositoryImpl$configurationValues$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(this.this$0.context.getResources().getConfiguration());
            this.this$0.configurationController.addCallback(configurationRepositoryImpl$configurationValues$1$callback$1);
            ConfigurationRepositoryImpl configurationRepositoryImpl = this.this$0;
            ConfigurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0 configurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0 = new ConfigurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0(i2);
            configurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0.f$0 = configurationRepositoryImpl;
            configurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0.f$1 = configurationRepositoryImpl$configurationValues$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, configurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
