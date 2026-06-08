package com.android.systemui.statusbar.ui.viewmodel;

import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.domain.interactor.KeyguardStatusBarInteractor;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardStatusBarViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Flow isBatteryCharging;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isKeyguardUserSwitcherEnabled;
    public final Hydrator$StateDelegateProvider$provideDelegate$1 isSignOutButtonVisible$delegate;
    public final ReadonlyStateFlow isVisible;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 showingHeadsUpStatusBar;
    public final UserLogoutInteractor userLogoutInteractor;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(KeyguardStatusBarViewModel.class, "isSignOutButtonVisible", "isSignOutButtonVisible()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public KeyguardStatusBarViewModel(CoroutineScope coroutineScope, DesktopInteractor desktopInteractor, SceneInteractor sceneInteractor, KeyguardInteractor keyguardInteractor, KeyguardStatusBarInteractor keyguardStatusBarInteractor, UserLogoutInteractor userLogoutInteractor, BatteryController batteryController) {
        super(true);
        this.userLogoutInteractor = userLogoutInteractor;
        Boolean bool = Boolean.FALSE;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(bool);
        this.showingHeadsUpStatusBar = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        this.isVisible = FlowKt.stateIn(FlowKt.combine(desktopInteractor.useDesktopStatusBar, sceneInteractor.currentScene, sceneInteractor.currentOverlays, keyguardInteractor.isDozing, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, new KeyguardStatusBarViewModel$isVisible$1(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isBatteryCharging = FlowConflatedKt.conflatedCallbackFlow(new KeyguardStatusBarViewModel$isBatteryCharging$1(batteryController, null));
        this.isKeyguardUserSwitcherEnabled = keyguardStatusBarInteractor.isKeyguardUserSwitcherEnabled;
        this.isSignOutButtonVisible$delegate = hydratedStateOf(userLogoutInteractor.isLogoutToSystemUserEnabled).provideDelegate($$delegatedProperties[0]);
    }
}
