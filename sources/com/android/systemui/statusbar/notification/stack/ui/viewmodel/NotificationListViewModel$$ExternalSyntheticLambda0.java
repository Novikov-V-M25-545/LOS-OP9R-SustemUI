package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackInteractor;
import com.android.systemui.util.ui.AnimatedValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationListViewModel f$0;
    public /* synthetic */ ActiveNotificationsInteractor f$1;
    public /* synthetic */ ShadeInteractor f$2;
    public /* synthetic */ ShadeModeInteractorImpl f$3;
    public /* synthetic */ NotificationStackInteractor f$4;
    public /* synthetic */ CoroutineDispatcher f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationListViewModel notificationListViewModel = this.f$0;
        ActiveNotificationsInteractor activeNotificationsInteractor = this.f$1;
        ShadeInteractor shadeInteractor = this.f$2;
        ShadeModeInteractorImpl shadeModeInteractorImpl = this.f$3;
        NotificationStackInteractor notificationStackInteractor = this.f$4;
        CoroutineDispatcher coroutineDispatcher = this.f$5;
        Flow flow = activeNotificationsInteractor.areAnyNotificationsPresent;
        ReadonlyStateFlow readonlyStateFlow = notificationListViewModel.mediaCarouselInteractor.hasActiveMedia;
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        StateFlow qsExpansion = shadeInteractorImpl.baseShadeInteractor.getQsExpansion();
        NotificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1 notificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1 = new NotificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1(1);
        notificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1.$this_unsafeTransform$inlined = qsExpansion;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(notificationListViewModel.dumpWhileCollecting(AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(FlowKt.distinctUntilChanged(FlowKt.combine(flow, readonlyStateFlow, FlowKt.distinctUntilChanged(notificationListViewModel$shouldHideFooterView_delegate$lambda$6$$inlined$map$1), shadeModeInteractorImpl.shadeMode, notificationStackInteractor.isShowingOnLockscreen, new NotificationListViewModel$shouldShowEmptyShadeView$2$2(null)), new NotificationListViewModel$$ExternalSyntheticLambda9(0)), FlowKt.onStart(FlowKt.flowCombine(shadeInteractorImpl.isShadeFullyExpanded, shadeInteractorImpl.isShadeTouchable, NotificationListViewModel$shouldShowEmptyShadeView$2$6.INSTANCE), new NotificationListViewModel$shouldShowEmptyShadeView$2$7(2, null)), new NotificationListViewModel$shouldShowEmptyShadeView$2$8(3, null))), "shouldShowEmptyShadeViewAnimated"), coroutineDispatcher);
    }
}
