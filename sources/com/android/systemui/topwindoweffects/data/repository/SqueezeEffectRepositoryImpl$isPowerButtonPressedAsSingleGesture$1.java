package com.android.systemui.topwindoweffects.data.repository;

import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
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
/* JADX INFO: loaded from: classes2.dex */
final class SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $executor;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SqueezeEffectRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1(SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = squeezeEffectRepositoryImpl;
        this.$executor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1 squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1 = new SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1(this.this$0, this.$executor, continuation);
        squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1.L$0 = obj;
        return squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl = this.this$0;
            SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1 squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1 = new SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1();
            squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1.this$0 = squeezeEffectRepositoryImpl;
            squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.FALSE);
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("SqueezeEffectRepository", "Failed to send init showInvocationEffect - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            this.this$0.inputManager.registerKeyGestureEventListener(this.$executor, squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1);
            SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl2 = this.this$0;
            SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$$ExternalSyntheticLambda0 squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$$ExternalSyntheticLambda0 = new SqueezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$$ExternalSyntheticLambda0();
            squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$$ExternalSyntheticLambda0.f$0 = squeezeEffectRepositoryImpl2;
            squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$$ExternalSyntheticLambda0.f$1 = squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, squeezeEffectRepositoryImpl$isPowerButtonPressedAsSingleGesture$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
