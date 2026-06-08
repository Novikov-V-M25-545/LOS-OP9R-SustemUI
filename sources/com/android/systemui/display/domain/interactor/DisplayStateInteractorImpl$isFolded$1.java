package com.android.systemui.display.domain.interactor;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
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
final class DisplayStateInteractorImpl$isFolded$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $mainExecutor;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DisplayStateInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayStateInteractorImpl$isFolded$1(DisplayStateInteractorImpl displayStateInteractorImpl, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displayStateInteractorImpl;
        this.$mainExecutor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplayStateInteractorImpl$isFolded$1 displayStateInteractorImpl$isFolded$1 = new DisplayStateInteractorImpl$isFolded$1(this.this$0, this.$mainExecutor, continuation);
        displayStateInteractorImpl$isFolded$1.L$0 = obj;
        return displayStateInteractorImpl$isFolded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplayStateInteractorImpl$isFolded$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 = new DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0();
            displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 = new DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0();
            displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0.function = displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0.invoke(Boolean.FALSE);
            this.this$0.screenSizeFoldProvider.registerCallback(displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0, this.$mainExecutor);
            DisplayStateInteractorImpl displayStateInteractorImpl = this.this$0;
            DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1 displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1 = new DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1();
            displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1.f$0 = displayStateInteractorImpl;
            displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1.f$1 = displayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, displayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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
