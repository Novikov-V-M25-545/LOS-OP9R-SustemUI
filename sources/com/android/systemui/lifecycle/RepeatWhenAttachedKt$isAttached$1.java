package com.android.systemui.lifecycle;

import android.view.View;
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
final class RepeatWhenAttachedKt$isAttached$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ View $this_isAttached;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatWhenAttachedKt$isAttached$1(View view, Continuation continuation) {
        super(2, continuation);
        this.$this_isAttached = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RepeatWhenAttachedKt$isAttached$1 repeatWhenAttachedKt$isAttached$1 = new RepeatWhenAttachedKt$isAttached$1(this.$this_isAttached, continuation);
        repeatWhenAttachedKt$isAttached$1.L$0 = obj;
        return repeatWhenAttachedKt$isAttached$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RepeatWhenAttachedKt$isAttached$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RepeatWhenAttachedKt$isAttached$1$onAttachListener$1 repeatWhenAttachedKt$isAttached$1$onAttachListener$1 = new RepeatWhenAttachedKt$isAttached$1$onAttachListener$1();
            repeatWhenAttachedKt$isAttached$1$onAttachListener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_isAttached.addOnAttachStateChangeListener(repeatWhenAttachedKt$isAttached$1$onAttachListener$1);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(this.$this_isAttached.isAttachedToWindow()));
            View view = this.$this_isAttached;
            RepeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0 repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0 = new RepeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0(0);
            repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0.f$0 = view;
            repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0.f$1 = repeatWhenAttachedKt$isAttached$1$onAttachListener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
