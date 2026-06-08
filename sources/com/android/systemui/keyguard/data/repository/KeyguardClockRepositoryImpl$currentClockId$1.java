package com.android.systemui.keyguard.data.repository;

import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;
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
final class KeyguardClockRepositoryImpl$currentClockId$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardClockRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardClockRepositoryImpl$currentClockId$1(KeyguardClockRepositoryImpl keyguardClockRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardClockRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardClockRepositoryImpl$currentClockId$1 keyguardClockRepositoryImpl$currentClockId$1 = new KeyguardClockRepositoryImpl$currentClockId$1(this.this$0, continuation);
        keyguardClockRepositoryImpl$currentClockId$1.L$0 = obj;
        return keyguardClockRepositoryImpl$currentClockId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardClockRepositoryImpl$currentClockId$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardClockRepositoryImpl keyguardClockRepositoryImpl = this.this$0;
            KeyguardClockRepositoryImpl$currentClockId$1$listener$1 keyguardClockRepositoryImpl$currentClockId$1$listener$1 = new KeyguardClockRepositoryImpl$currentClockId$1$listener$1();
            keyguardClockRepositoryImpl$currentClockId$1$listener$1.$$this$callbackFlow = producerScope;
            keyguardClockRepositoryImpl$currentClockId$1$listener$1.this$0 = keyguardClockRepositoryImpl;
            VarHandle.storeStoreFence();
            ClockRegistry clockRegistry = keyguardClockRepositoryImpl.clockRegistry;
            ThreadAssert threadAssert = clockRegistry.f57assert;
            Assert.isMainThread();
            clockRegistry.clockChangeListeners.add(keyguardClockRepositoryImpl$currentClockId$1$listener$1);
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(this.this$0.clockRegistry.getCurrentClockId());
            KeyguardClockRepositoryImpl keyguardClockRepositoryImpl2 = this.this$0;
            KeyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0 keyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0 = new KeyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0();
            keyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0.f$0 = keyguardClockRepositoryImpl2;
            keyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0.f$1 = keyguardClockRepositoryImpl$currentClockId$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, keyguardClockRepositoryImpl$currentClockId$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
