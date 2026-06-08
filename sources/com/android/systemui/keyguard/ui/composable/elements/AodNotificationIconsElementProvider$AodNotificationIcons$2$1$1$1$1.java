package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.AlwaysOnDisplayNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationIconContainer $nic;
    int label;
    final /* synthetic */ AodNotificationIconsElementProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1(NotificationIconContainer notificationIconContainer, AodNotificationIconsElementProvider aodNotificationIconsElementProvider, Continuation continuation) {
        super(2, continuation);
        this.$nic = notificationIconContainer;
        this.this$0 = aodNotificationIconsElementProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1(this.$nic, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationIconContainer notificationIconContainer = this.$nic;
            AodNotificationIconsElementProvider aodNotificationIconsElementProvider = this.this$0;
            NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = aodNotificationIconsElementProvider.nicAodViewModel;
            ConfigurationState configurationState = aodNotificationIconsElementProvider.configurationState;
            SystemBarUtilsState systemBarUtilsState = aodNotificationIconsElementProvider.systemBarUtilsState;
            StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = aodNotificationIconsElementProvider.iconBindingFailureTracker;
            AlwaysOnDisplayNotificationIconViewStore alwaysOnDisplayNotificationIconViewStore = aodNotificationIconsElementProvider.nicAodIconViewStore;
            this.label = 1;
            if (NotificationIconContainerViewBinder.bind(configurationState, alwaysOnDisplayNotificationIconViewStore, statusBarIconViewBindingFailureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
