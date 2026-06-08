package com.android.systemui.screenrecord.service;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenRecordingService$launchCallbackAction$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $action;
    final /* synthetic */ IScreenRecordingServiceCallback $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingService$launchCallbackAction$1$1(Function1 function1, IScreenRecordingServiceCallback iScreenRecordingServiceCallback, Continuation continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$it = iScreenRecordingServiceCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenRecordingService$launchCallbackAction$1$1(this.$action, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenRecordingService$launchCallbackAction$1$1 screenRecordingService$launchCallbackAction$1$1 = (ScreenRecordingService$launchCallbackAction$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        screenRecordingService$launchCallbackAction$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$action.invoke(this.$it);
        return Unit.INSTANCE;
    }
}
