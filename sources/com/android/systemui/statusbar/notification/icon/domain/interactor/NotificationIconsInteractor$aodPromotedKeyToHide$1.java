package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationIconsInteractor$aodPromotedKeyToHide$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        NotificationIconsInteractor$aodPromotedKeyToHide$1 notificationIconsInteractor$aodPromotedKeyToHide$1 = new NotificationIconsInteractor$aodPromotedKeyToHide$1(3, (Continuation) obj3);
        notificationIconsInteractor$aodPromotedKeyToHide$1.L$0 = (PromotedNotificationContentModel) obj;
        notificationIconsInteractor$aodPromotedKeyToHide$1.Z$0 = zBooleanValue;
        return notificationIconsInteractor$aodPromotedKeyToHide$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromotedNotificationContentModel promotedNotificationContentModel = (PromotedNotificationContentModel) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (z && promotedNotificationContentModel != null) {
            return promotedNotificationContentModel.identity.key;
        }
        return null;
    }
}
