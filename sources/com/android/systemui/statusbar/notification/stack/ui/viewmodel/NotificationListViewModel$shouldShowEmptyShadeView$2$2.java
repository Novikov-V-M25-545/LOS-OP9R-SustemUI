package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationListViewModel$shouldShowEmptyShadeView$2$2 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;

    public NotificationListViewModel$shouldShowEmptyShadeView$2$2(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        NotificationListViewModel$shouldShowEmptyShadeView$2$2 notificationListViewModel$shouldShowEmptyShadeView$2$2 = new NotificationListViewModel$shouldShowEmptyShadeView$2$2((Continuation) obj6);
        notificationListViewModel$shouldShowEmptyShadeView$2$2.Z$0 = zBooleanValue;
        notificationListViewModel$shouldShowEmptyShadeView$2$2.Z$1 = zBooleanValue2;
        notificationListViewModel$shouldShowEmptyShadeView$2$2.Z$2 = zBooleanValue3;
        notificationListViewModel$shouldShowEmptyShadeView$2$2.L$0 = (ShadeMode) obj4;
        notificationListViewModel$shouldShowEmptyShadeView$2$2.Z$3 = zBooleanValue4;
        return notificationListViewModel$shouldShowEmptyShadeView$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        boolean z4 = this.Z$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return z ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITH_ANIMATION : (z2 && (shadeMode instanceof ShadeMode.Dual)) ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITH_ANIMATION : (z3 && (shadeMode instanceof ShadeMode.Single)) ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITHOUT_ANIMATION : z4 ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITHOUT_ANIMATION : NotificationListViewModel.VisibilityChange.APPEAR_WITH_ANIMATION;
    }
}
