package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.util.ui.AnimatedValueKt;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterViewModel {
    public final FooterButtonViewModel clearAllButton;
    public final FooterViewModel$special$$inlined$map$1 historyButtonVisible;
    public final StateFlow isBlurSupported;
    public final FooterButtonViewModel manageOrHistoryButton;
    public final Lazy manageOrHistoryButtonClick$delegate;
    public final FooterViewModel$special$$inlined$map$3 manageOrHistoryButtonText;
    public final FooterMessageViewModel message;
    public final FooterViewModel$special$$inlined$map$1 settingsButtonVisible;

    public FooterViewModel(ActiveNotificationsInteractor activeNotificationsInteractor, NotificationSettingsInteractor notificationSettingsInteractor, SeenNotificationsInteractor seenNotificationsInteractor, ShadeInteractor shadeInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        StateFlowImpl stateFlowImpl = seenNotificationsInteractor.hasFilteredOutSeenNotifications;
        this.message = new FooterMessageViewModel(stateFlowImpl);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(activeNotificationsInteractor.hasClearableNotifications, stateFlowImpl, new FooterViewModel$clearAllButtonVisible$1(3, null)));
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        this.clearAllButton = new FooterButtonViewModel(FlowKt.flowOf(Integer.valueOf(R.string.clear_all_notifications_text)), FlowKt.flowOf(Integer.valueOf(R.string.accessibility_clear_all)), AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(flowDistinctUntilChanged, FlowKt.onStart(FlowKt.flowCombine(shadeInteractorImpl.isShadeFullyExpanded, shadeInteractorImpl.isShadeTouchable, FooterViewModel$clearAllButton$3.INSTANCE), new FooterViewModel$clearAllButton$4(2, null)), new FooterViewModel$clearAllButton$5(3, null))));
        int i = 0;
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$1 = new FooterViewModel$special$$inlined$map$1(i);
        footerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.settingsButtonVisible = footerViewModel$special$$inlined$map$1;
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$12 = new FooterViewModel$special$$inlined$map$1(1);
        footerViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.historyButtonVisible = footerViewModel$special$$inlined$map$12;
        FooterViewModel$$ExternalSyntheticLambda0 footerViewModel$$ExternalSyntheticLambda0 = new FooterViewModel$$ExternalSyntheticLambda0();
        footerViewModel$$ExternalSyntheticLambda0.f$0 = notificationSettingsInteractor;
        VarHandle.storeStoreFence();
        this.manageOrHistoryButtonClick$delegate = LazyKt__LazyJVMKt.lazy(footerViewModel$$ExternalSyntheticLambda0);
        this.isBlurSupported = windowRootViewBlurInteractor.isBlurCurrentlySupported;
        Flow flow = notificationSettingsInteractor.isNotificationHistoryEnabled;
        FooterViewModel$special$$inlined$map$3 footerViewModel$special$$inlined$map$3 = new FooterViewModel$special$$inlined$map$3(i);
        footerViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.manageOrHistoryButtonText = footerViewModel$special$$inlined$map$3;
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$13 = new FooterViewModel$special$$inlined$map$1(2);
        footerViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.manageOrHistoryButton = new FooterButtonViewModel(footerViewModel$special$$inlined$map$3, footerViewModel$special$$inlined$map$3, footerViewModel$special$$inlined$map$13);
    }
}
