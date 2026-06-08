package com.android.app.displaylib;

import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $displayId;
    final /* synthetic */ DisplayDecorationListener $listener;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1(DisplayDecorationListener displayDecorationListener, int i, Continuation continuation) {
        super(2, continuation);
        this.$listener = displayDecorationListener;
        this.$displayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1(this.$listener, this.$displayId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1 displaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1 = (DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        displaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1$2$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((NavigationBarControllerImpl.AnonymousClass2) this.$listener).onDisplayAddSystemDecorations(this.$displayId);
        return Unit.INSTANCE;
    }
}
