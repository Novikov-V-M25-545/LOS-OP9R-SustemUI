package com.android.systemui.statusbar.notification.stack;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ NotificationStackSizeCalculator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2(NotificationStackSizeCalculator notificationStackSizeCalculator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationStackSizeCalculator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 = new NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2(this.this$0, continuation);
        notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2.Z$0 = ((Boolean) obj).booleanValue();
        return notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 = (NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2) create(bool, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NotificationStackSizeCalculator notificationStackSizeCalculator = this.this$0;
        if (z != notificationStackSizeCalculator.minimalismSettingEnabled) {
            notificationStackSizeCalculator.minimalismSettingEnabled = z;
        }
        Log.i("NotifStackSizeCalc", "minimalismSettingEnabled: " + notificationStackSizeCalculator.minimalismSettingEnabled);
        return Unit.INSTANCE;
    }
}
