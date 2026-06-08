package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.core.StatusBarInitializerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerStatusBarViewBinder;
import com.android.systemui.statusbar.phone.ongoingcall.OngoingCallController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRootKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ HomeStatusBarViewModel.HomeStatusBarViewModelFactory f$1;
    public /* synthetic */ DarkIconDispatcher f$10;
    public /* synthetic */ SystemStatusEventAnimationInteractor f$11;
    public /* synthetic */ MediaHierarchyManager f$12;
    public /* synthetic */ MediaHost f$13;
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 f$14;
    public /* synthetic */ StatusBarRegionSamplingViewModel.Factory f$15;
    public /* synthetic */ StatusBarInitializerImpl$$ExternalSyntheticLambda0 f$16;
    public /* synthetic */ Modifier f$17;
    public /* synthetic */ HomeStatusBarViewBinder f$2;
    public /* synthetic */ NotificationIconContainerStatusBarViewBinder f$3;
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore.Factory f$4;
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass13 f$5;
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass12 f$6;
    public /* synthetic */ TintedIconManager.Factory f$7;
    public /* synthetic */ StatusBarIconController f$8;
    public /* synthetic */ OngoingCallController f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        StatusBarRootKt.StatusBarRoot(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, this.f$14, this.f$15, this.f$16, this.f$17, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
