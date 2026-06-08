package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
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
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRootFactory$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ StatusBarRootFactory f$1;
    public /* synthetic */ StatusBarInitializerImpl$$ExternalSyntheticLambda0 f$2;

    public /* synthetic */ StatusBarRootFactory$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        switch (i) {
            case 0:
                ViewGroup viewGroup = this.f$0;
                StatusBarRootFactory statusBarRootFactory = this.f$1;
                StatusBarInitializerImpl$$ExternalSyntheticLambda0 statusBarInitializerImpl$$ExternalSyntheticLambda0 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory.create.<anonymous>.<anonymous> (StatusBarRoot.kt:147)");
                    }
                    StatusBarRootFactory$$ExternalSyntheticLambda0 statusBarRootFactory$$ExternalSyntheticLambda0 = new StatusBarRootFactory$$ExternalSyntheticLambda0(i2);
                    statusBarRootFactory$$ExternalSyntheticLambda0.f$0 = viewGroup;
                    statusBarRootFactory$$ExternalSyntheticLambda0.f$1 = statusBarRootFactory;
                    statusBarRootFactory$$ExternalSyntheticLambda0.f$2 = statusBarInitializerImpl$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(674910212, true, statusBarRootFactory$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                ViewGroup viewGroup2 = this.f$0;
                StatusBarRootFactory statusBarRootFactory2 = this.f$1;
                StatusBarInitializerImpl$$ExternalSyntheticLambda0 statusBarInitializerImpl$$ExternalSyntheticLambda02 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory.create.<anonymous>.<anonymous>.<anonymous> (StatusBarRoot.kt:148)");
                    }
                    HomeStatusBarViewModel.HomeStatusBarViewModelFactory homeStatusBarViewModelFactory = statusBarRootFactory2.homeStatusBarViewModelFactory;
                    HomeStatusBarViewBinder homeStatusBarViewBinder = statusBarRootFactory2.homeStatusBarViewBinder;
                    NotificationIconContainerStatusBarViewBinder notificationIconContainerStatusBarViewBinder = statusBarRootFactory2.notificationIconsBinder;
                    ConnectedDisplaysStatusBarNotificationIconViewStore.Factory factory = statusBarRootFactory2.iconViewStoreFactory;
                    DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass13 anonymousClass13 = statusBarRootFactory2.clockViewModelFactory;
                    DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass12 anonymousClass12 = statusBarRootFactory2.darkIconManagerFactory;
                    TintedIconManager.Factory factory2 = statusBarRootFactory2.tintedIconManagerFactory;
                    StatusBarIconController statusBarIconController = statusBarRootFactory2.iconController;
                    OngoingCallController ongoingCallController = statusBarRootFactory2.ongoingCallController;
                    DarkIconDispatcher darkIconDispatcher = statusBarRootFactory2.darkIconDispatcher;
                    SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor = statusBarRootFactory2.eventAnimationInteractor;
                    MediaHierarchyManager mediaHierarchyManager = statusBarRootFactory2.mediaHierarchyManager;
                    MediaHost mediaHost = statusBarRootFactory2.mediaHost;
                    DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14 = statusBarRootFactory2.mediaViewModelFactory;
                    StatusBarRegionSamplingViewModel.Factory factory3 = statusBarRootFactory2.statusBarRegionSamplingViewModelFactory;
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifier = SysuiTestTagKt.TestTagAsResourceIdModifier;
                    companion.getClass();
                    StatusBarRootKt.StatusBarRoot(viewGroup2, homeStatusBarViewModelFactory, homeStatusBarViewBinder, notificationIconContainerStatusBarViewBinder, factory, anonymousClass13, anonymousClass12, factory2, statusBarIconController, ongoingCallController, darkIconDispatcher, systemStatusEventAnimationInteractor, mediaHierarchyManager, mediaHost, anonymousClass14, factory3, statusBarInitializerImpl$$ExternalSyntheticLambda02, modifier, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
