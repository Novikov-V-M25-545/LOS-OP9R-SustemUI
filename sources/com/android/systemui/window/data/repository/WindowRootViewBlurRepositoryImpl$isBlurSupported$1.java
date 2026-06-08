package com.android.systemui.window.data.repository;

import android.view.CrossWindowBlurListeners;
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
final class WindowRootViewBlurRepositoryImpl$isBlurSupported$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CrossWindowBlurListeners $crossWindowBlurListeners;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WindowRootViewBlurRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRootViewBlurRepositoryImpl$isBlurSupported$1(CrossWindowBlurListeners crossWindowBlurListeners, WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$crossWindowBlurListeners = crossWindowBlurListeners;
        this.this$0 = windowRootViewBlurRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowRootViewBlurRepositoryImpl$isBlurSupported$1 windowRootViewBlurRepositoryImpl$isBlurSupported$1 = new WindowRootViewBlurRepositoryImpl$isBlurSupported$1(this.$crossWindowBlurListeners, this.this$0, continuation);
        windowRootViewBlurRepositoryImpl$isBlurSupported$1.L$0 = obj;
        return windowRootViewBlurRepositoryImpl$isBlurSupported$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRootViewBlurRepositoryImpl$isBlurSupported$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl = this.this$0;
            WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0 windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0 = new WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0();
            windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0.f$1 = windowRootViewBlurRepositoryImpl;
            VarHandle.storeStoreFence();
            this.$crossWindowBlurListeners.addListener(windowRootViewBlurRepositoryImpl.executor, new WindowRootViewBlurRepositoryKt$sam$java_util_function_Consumer$0(windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0));
            windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(this.$crossWindowBlurListeners.isCrossWindowBlurEnabled()));
            CrossWindowBlurListeners crossWindowBlurListeners = this.$crossWindowBlurListeners;
            WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1 windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1 = new WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1();
            windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1.f$0 = crossWindowBlurListeners;
            windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1.f$1 = windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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
