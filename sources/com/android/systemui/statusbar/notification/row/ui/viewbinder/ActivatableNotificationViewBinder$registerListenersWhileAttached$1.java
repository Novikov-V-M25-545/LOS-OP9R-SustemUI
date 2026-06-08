package com.android.systemui.statusbar.notification.row.ui.viewbinder;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ActivatableNotificationViewBinder$registerListenersWhileAttached$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActivatableNotificationViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivatableNotificationViewBinder$registerListenersWhileAttached$1(ActivatableNotificationViewBinder activatableNotificationViewBinder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = activatableNotificationViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        ActivatableNotificationViewBinder.access$registerListenersWhileAttached(this.this$0, null, null, this);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
