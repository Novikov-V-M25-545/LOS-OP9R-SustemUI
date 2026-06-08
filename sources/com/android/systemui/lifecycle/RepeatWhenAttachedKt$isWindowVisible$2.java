package com.android.systemui.lifecycle;

import android.view.ViewTreeObserver;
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
final class RepeatWhenAttachedKt$isWindowVisible$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ViewTreeObserver $this_isWindowVisible;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatWhenAttachedKt$isWindowVisible$2(ViewTreeObserver viewTreeObserver, Continuation continuation) {
        super(2, continuation);
        this.$this_isWindowVisible = viewTreeObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RepeatWhenAttachedKt$isWindowVisible$2 repeatWhenAttachedKt$isWindowVisible$2 = new RepeatWhenAttachedKt$isWindowVisible$2(this.$this_isWindowVisible, continuation);
        repeatWhenAttachedKt$isWindowVisible$2.L$0 = obj;
        return repeatWhenAttachedKt$isWindowVisible$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RepeatWhenAttachedKt$isWindowVisible$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RepeatWhenAttachedKt$isWindowVisible$2$listener$1 repeatWhenAttachedKt$isWindowVisible$2$listener$1 = new RepeatWhenAttachedKt$isWindowVisible$2$listener$1();
            repeatWhenAttachedKt$isWindowVisible$2$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_isWindowVisible.addOnWindowVisibilityChangeListener(repeatWhenAttachedKt$isWindowVisible$2$listener$1);
            ViewTreeObserver viewTreeObserver = this.$this_isWindowVisible;
            RepeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0 repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0 = new RepeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0(2);
            repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0.f$0 = viewTreeObserver;
            repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0.f$1 = repeatWhenAttachedKt$isWindowVisible$2$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, repeatWhenAttachedKt$isAttached$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
