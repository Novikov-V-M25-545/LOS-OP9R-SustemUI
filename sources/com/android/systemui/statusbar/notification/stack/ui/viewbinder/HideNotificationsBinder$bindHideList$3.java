package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker;
import com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker$trackNotificationHideTime$2;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HideNotificationsBinder$bindHideList$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ SharedFlow $hideListFlow;
    final /* synthetic */ DisplaySwitchNotificationsHiderTracker $hiderTracker;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HideNotificationsBinder$bindHideList$3(DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker, SharedFlow sharedFlow, Continuation continuation) {
        super(2, continuation);
        this.$hiderTracker = displaySwitchNotificationsHiderTracker;
        this.$hideListFlow = sharedFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HideNotificationsBinder$bindHideList$3(this.$hiderTracker, this.$hideListFlow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HideNotificationsBinder$bindHideList$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker = this.$hiderTracker;
            SharedFlow sharedFlow = this.$hideListFlow;
            this.label = 1;
            displaySwitchNotificationsHiderTracker.getClass();
            DisplaySwitchNotificationsHiderTracker$trackNotificationHideTime$2 displaySwitchNotificationsHiderTracker$trackNotificationHideTime$2 = new DisplaySwitchNotificationsHiderTracker$trackNotificationHideTime$2(0);
            displaySwitchNotificationsHiderTracker$trackNotificationHideTime$2.this$0 = displaySwitchNotificationsHiderTracker;
            VarHandle.storeStoreFence();
            Object objCollect = sharedFlow.collect(displaySwitchNotificationsHiderTracker$trackNotificationHideTime$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
