package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder;
import com.android.systemui.statusbar.phone.ongoingcall.OngoingCallController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarRootFactory {
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass13 clockViewModelFactory;
    public DarkIconDispatcher darkIconDispatcher;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass12 darkIconManagerFactory;
    public SystemStatusEventAnimationInteractor eventAnimationInteractor;
    public HomeStatusBarViewBinder homeStatusBarViewBinder;
    public HomeStatusBarViewModel.HomeStatusBarViewModelFactory homeStatusBarViewModelFactory;
    public StatusBarIconController iconController;
    public ConnectedDisplaysStatusBarNotificationIconViewStore.Factory iconViewStoreFactory;
    public MediaHierarchyManager mediaHierarchyManager;
    public MediaHost mediaHost;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 mediaViewModelFactory;
    public NotificationIconContainerStatusBarViewBinder notificationIconsBinder;
    public OngoingCallController ongoingCallController;
    public StatusBarRegionSamplingViewModel.Factory statusBarRegionSamplingViewModelFactory;
    public TintedIconManager.Factory tintedIconManagerFactory;
}
