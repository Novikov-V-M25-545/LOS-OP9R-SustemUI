package com.android.systemui.biometrics.data.repository;

import android.util.Log;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptRepositoryImpl$isShowing$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PromptRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptRepositoryImpl$isShowing$1(PromptRepositoryImpl promptRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = promptRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PromptRepositoryImpl$isShowing$1 promptRepositoryImpl$isShowing$1 = new PromptRepositoryImpl$isShowing$1(this.this$0, continuation);
        promptRepositoryImpl$isShowing$1.L$0 = obj;
        return promptRepositoryImpl$isShowing$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PromptRepositoryImpl$isShowing$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PromptRepositoryImpl$isShowing$1$callback$1 promptRepositoryImpl$isShowing$1$callback$1 = new PromptRepositoryImpl$isShowing$1$callback$1();
            promptRepositoryImpl$isShowing$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.authController.addCallback(promptRepositoryImpl$isShowing$1$callback$1);
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.authController.isShowing()));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("PromptRepositoryImpl", "Failed to send update isShowing - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            PromptRepositoryImpl promptRepositoryImpl = this.this$0;
            PromptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0 promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0 = new PromptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0();
            promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0.f$0 = promptRepositoryImpl;
            promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0.f$1 = promptRepositoryImpl$isShowing$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, promptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
