package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.widget.FrameLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    /* synthetic */ int I$2;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1 notificationIconContainerViewBinder$bindIcons$3$layoutParams$1 = new NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1(4, (Continuation) obj4);
        notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.I$0 = iIntValue;
        notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.I$1 = iIntValue2;
        notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.I$2 = iIntValue3;
        return notificationIconContainerViewBinder$bindIcons$3$layoutParams$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        int i2 = this.I$1;
        int i3 = this.I$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new FrameLayout.LayoutParams((i2 * 2) + i, i3);
    }
}
