package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1 sharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1 = new SharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1(3, (Continuation) obj3);
        sharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1.F$0 = fFloatValue;
        sharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1.Z$0 = zBooleanValue;
        return sharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            f = 0.0f;
        }
        return new Float(f);
    }
}
