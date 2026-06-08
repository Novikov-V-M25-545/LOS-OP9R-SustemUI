package com.android.systemui.keyguard.data.repository;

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
final class KeyguardRepositoryImpl$fingerprintSensorLocation$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRepositoryImpl$fingerprintSensorLocation$1(KeyguardRepositoryImpl keyguardRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardRepositoryImpl;
    }

    public static final void invokeSuspend$sendFpLocation(ProducerScope producerScope, KeyguardRepositoryImpl keyguardRepositoryImpl) {
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(keyguardRepositoryImpl.authController.mFingerprintSensorLocation);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("KeyguardRepositoryImpl", "Failed to send AuthController.Callback#onFingerprintLocationChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardRepositoryImpl$fingerprintSensorLocation$1 keyguardRepositoryImpl$fingerprintSensorLocation$1 = new KeyguardRepositoryImpl$fingerprintSensorLocation$1(this.this$0, continuation);
        keyguardRepositoryImpl$fingerprintSensorLocation$1.L$0 = obj;
        return keyguardRepositoryImpl$fingerprintSensorLocation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardRepositoryImpl$fingerprintSensorLocation$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardRepositoryImpl keyguardRepositoryImpl = this.this$0;
            KeyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1 keyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1 = new KeyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1();
            keyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            keyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1.this$0 = keyguardRepositoryImpl;
            VarHandle.storeStoreFence();
            keyguardRepositoryImpl.authController.addCallback(keyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1);
            invokeSuspend$sendFpLocation(producerScope, this.this$0);
            KeyguardRepositoryImpl keyguardRepositoryImpl2 = this.this$0;
            KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 = new KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0(2);
            keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$0 = keyguardRepositoryImpl2;
            keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$1 = keyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
