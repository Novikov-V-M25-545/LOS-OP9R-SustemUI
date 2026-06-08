package com.android.systemui.screenrecord.data.repository;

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
final class ScreenRecordRepositoryImpl$screenRecordState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ScreenRecordRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordRepositoryImpl$screenRecordState$1(ScreenRecordRepositoryImpl screenRecordRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenRecordRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenRecordRepositoryImpl$screenRecordState$1 screenRecordRepositoryImpl$screenRecordState$1 = new ScreenRecordRepositoryImpl$screenRecordState$1(this.this$0, continuation);
        screenRecordRepositoryImpl$screenRecordState$1.L$0 = obj;
        return screenRecordRepositoryImpl$screenRecordState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordRepositoryImpl$screenRecordState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenRecordRepositoryImpl screenRecordRepositoryImpl = this.this$0;
            ScreenRecordRepositoryImpl$screenRecordState$1$callback$1 screenRecordRepositoryImpl$screenRecordState$1$callback$1 = new ScreenRecordRepositoryImpl$screenRecordState$1$callback$1();
            screenRecordRepositoryImpl$screenRecordState$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            screenRecordRepositoryImpl$screenRecordState$1$callback$1.this$0 = screenRecordRepositoryImpl;
            VarHandle.storeStoreFence();
            screenRecordRepositoryImpl.screenRecordUxController.addCallback(screenRecordRepositoryImpl$screenRecordState$1$callback$1);
            ScreenRecordRepositoryImpl screenRecordRepositoryImpl2 = this.this$0;
            ScreenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0 screenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0 = new ScreenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0();
            screenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0.f$0 = screenRecordRepositoryImpl2;
            screenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0.f$1 = screenRecordRepositoryImpl$screenRecordState$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, screenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
