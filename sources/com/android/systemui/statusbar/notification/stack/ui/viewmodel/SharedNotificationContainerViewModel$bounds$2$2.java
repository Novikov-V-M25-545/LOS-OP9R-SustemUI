package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.common.shared.model.NotificationContainerBounds;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$bounds$2$2 extends SuspendLambda implements Function5 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        SharedNotificationContainerViewModel$bounds$2$2 sharedNotificationContainerViewModel$bounds$2$2 = new SharedNotificationContainerViewModel$bounds$2$2(5, (Continuation) obj5);
        sharedNotificationContainerViewModel$bounds$2$2.Z$0 = zBooleanValue;
        sharedNotificationContainerViewModel$bounds$2$2.L$0 = (NotificationContainerBounds) obj2;
        sharedNotificationContainerViewModel$bounds$2$2.I$0 = iIntValue;
        sharedNotificationContainerViewModel$bounds$2$2.L$1 = (Triple) obj4;
        return sharedNotificationContainerViewModel$bounds$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        NotificationContainerBounds notificationContainerBounds = (NotificationContainerBounds) this.L$0;
        int i = this.I$0;
        Triple triple = (Triple) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        float fFloatValue = ((Number) triple.component1()).floatValue();
        boolean zBooleanValue = ((Boolean) triple.component2()).booleanValue();
        float fFloatValue2 = ((Number) triple.component3()).floatValue();
        boolean z2 = false;
        if (z) {
            return NotificationContainerBounds.copy$default(notificationContainerBounds, notificationContainerBounds.top - i, 0.0f, false, 6);
        }
        if (fFloatValue2 == 0.0f && !zBooleanValue) {
            z2 = true;
        }
        return NotificationContainerBounds.copy$default(notificationContainerBounds, fFloatValue, 0.0f, z2, 2);
    }
}
