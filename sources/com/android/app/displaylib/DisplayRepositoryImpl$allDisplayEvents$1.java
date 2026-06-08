package com.android.app.displaylib;

import android.os.Handler;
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
final class DisplayRepositoryImpl$allDisplayEvents$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Handler $backgroundHandler;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DisplayRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRepositoryImpl$allDisplayEvents$1(DisplayRepositoryImpl displayRepositoryImpl, Handler handler, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displayRepositoryImpl;
        this.$backgroundHandler = handler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplayRepositoryImpl$allDisplayEvents$1 displayRepositoryImpl$allDisplayEvents$1 = new DisplayRepositoryImpl$allDisplayEvents$1(this.this$0, this.$backgroundHandler, continuation);
        displayRepositoryImpl$allDisplayEvents$1.L$0 = obj;
        return displayRepositoryImpl$allDisplayEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplayRepositoryImpl$allDisplayEvents$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisplayRepositoryImpl$allDisplayEvents$1$callback$1 displayRepositoryImpl$allDisplayEvents$1$callback$1 = new DisplayRepositoryImpl$allDisplayEvents$1$callback$1();
            displayRepositoryImpl$allDisplayEvents$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.displayManager.registerDisplayListener(displayRepositoryImpl$allDisplayEvents$1$callback$1, this.$backgroundHandler, 7L);
            DisplayRepositoryImpl displayRepositoryImpl = this.this$0;
            DisplayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0 displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0 = new DisplayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0(0);
            displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0.f$0 = displayRepositoryImpl;
            displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0.f$1 = displayRepositoryImpl$allDisplayEvents$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, displayRepositoryImpl$allDisplayEvents$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
