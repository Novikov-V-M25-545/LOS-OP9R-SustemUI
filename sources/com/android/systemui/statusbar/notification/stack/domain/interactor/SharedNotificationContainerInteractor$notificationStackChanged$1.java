package com.android.systemui.statusbar.notification.stack.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerInteractor$notificationStackChanged$1 extends SuspendLambda implements Function3 {
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        SharedNotificationContainerInteractor$notificationStackChanged$1 sharedNotificationContainerInteractor$notificationStackChanged$1 = new SharedNotificationContainerInteractor$notificationStackChanged$1(3, (Continuation) obj3);
        sharedNotificationContainerInteractor$notificationStackChanged$1.J$0 = jLongValue;
        sharedNotificationContainerInteractor$notificationStackChanged$1.J$1 = jLongValue2;
        return sharedNotificationContainerInteractor$notificationStackChanged$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        long j2 = this.J$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new Long(j + j2);
    }
}
