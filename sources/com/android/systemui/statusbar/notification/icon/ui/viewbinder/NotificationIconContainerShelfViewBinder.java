package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerShelfViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerShelfViewBinder {
    public ConfigurationState configuration;
    public StatusBarIconViewBindingFailureTracker failureTracker;
    public SystemBarUtilsState systemBarUtilsState;
    public NotificationIconContainerShelfViewModel viewModel;
    public ShelfNotificationIconViewStore viewStore;

    public final Object bind(NotificationIconContainer notificationIconContainer, Continuation continuation) {
        Flow flow = this.viewModel.icons;
        ConfigurationState configurationState = this.configuration;
        SystemBarUtilsState systemBarUtilsState = this.systemBarUtilsState;
        NotificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0 notificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0 = new NotificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0();
        notificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new NotificationIconContainerViewBinder$bindIcons$3(configurationState, systemBarUtilsState, flow, "shelf", notificationIconContainer, notificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0, this.viewStore, new NotificationIconContainerViewBinder$bindIcons$2(3, null), null));
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objCoroutineScope != coroutineSingletons) {
            objCoroutineScope = unit;
        }
        return objCoroutineScope == coroutineSingletons ? objCoroutineScope : unit;
    }
}
