package com.android.systemui.shade.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1 shadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1 = new ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1(2, continuation);
        shadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1.I$0 = ((Number) obj).intValue();
        return shadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeDisplaysWaitInteractor$waitForNotificationsRebinding$2$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(i == 0);
    }
}
