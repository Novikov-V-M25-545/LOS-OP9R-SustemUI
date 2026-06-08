package com.android.wm.shell.windowdecor;

import android.window.WindowContainerTransaction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WindowDecoration2$releaseCaptionController$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ WindowContainerTransaction $wct;
    int label;
    final /* synthetic */ WindowDecoration2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowDecoration2$releaseCaptionController$1(WindowDecoration2 windowDecoration2, WindowContainerTransaction windowContainerTransaction, Continuation continuation) {
        super(2, continuation);
        this.this$0 = windowDecoration2;
        this.$wct = windowContainerTransaction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WindowDecoration2$releaseCaptionController$1(this.this$0, this.$wct, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WindowDecoration2$releaseCaptionController$1 windowDecoration2$releaseCaptionController$1 = (WindowDecoration2$releaseCaptionController$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        windowDecoration2$releaseCaptionController$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.transitions.startTransition(6, this.$wct, null);
        return Unit.INSTANCE;
    }
}
