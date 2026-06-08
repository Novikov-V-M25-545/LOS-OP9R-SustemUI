package com.android.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.Favorites;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.controls.ui.ControlsUiController;
import com.android.systemui.controls.ui.ControlsUiControllerImpl;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsKeyguardQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public final Context appContext;
    public final ControlsComponent component;
    public final Context context;
    public final String key = BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN;
    public final ChannelFlowTransformLatest lockScreenState;
    public final Lazy pickerIconResourceId$delegate;

    public HomeControlsKeyguardQuickAffordanceConfig(Context context, ControlsComponent controlsComponent) {
        this.context = context;
        this.component = controlsComponent;
        this.appContext = context.getApplicationContext();
        HomeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0 homeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0 = new HomeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0();
        homeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.pickerIconResourceId$delegate = LazyKt__LazyJVMKt.lazy(homeControlsKeyguardQuickAffordanceConfig$$ExternalSyntheticLambda0);
        this.lockScreenState = FlowKt.transformLatest(controlsComponent.canShowWhileLockedSetting, new HomeControlsKeyguardQuickAffordanceConfig$special$$inlined$flatMapLatest$1(null, this));
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final String getKey() {
        return this.key;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final int getPickerIconResourceId() {
        return ((Number) this.pickerIconResourceId$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final Object getPickerScreenState(Continuation continuation) {
        ControlsComponent controlsComponent = this.component;
        if (!controlsComponent.featureEnabled) {
            return KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
        }
        ControlsListingController controlsListingController = (ControlsListingController) controlsComponent.controlsListingController.orElse(null);
        List currentServices = controlsListingController != null ? ((ControlsListingControllerImpl) controlsListingController).getCurrentServices() : null;
        boolean z = false;
        boolean z2 = ((ControlsController) controlsComponent.controlsController.orElse(null)) != null && (Favorites.getAllStructures().isEmpty() ^ true);
        if (currentServices != null && !currentServices.isEmpty()) {
            Iterator it = currentServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ControlsServiceInfo) it.next()).panelActivity != null) {
                    z = true;
                    break;
                }
            }
        }
        controlsComponent.controlsTileResourceConfiguration.getClass();
        if (currentServices != null) {
            currentServices.isEmpty();
        }
        if (currentServices == null || currentServices.isEmpty()) {
            return new KeyguardQuickAffordanceConfig.PickerScreenState.Disabled(this.context.getString(R.string.home_quick_affordance_unavailable_install_the_app), null, null);
        }
        if (z2 || z) {
            return new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
        }
        Class clsResolveActivity = ((ControlsUiControllerImpl) ((ControlsUiController) controlsComponent.controlsUiController.get())).resolveActivity();
        String string = this.context.getString(R.string.home_quick_affordance_unavailable_configure_the_app);
        String string2 = this.context.getString(R.string.controls_open_app);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.context, (Class<?>) clsResolveActivity));
        intent.putExtra("extra_animate", true);
        if (string2 != null) {
            return new KeyguardQuickAffordanceConfig.PickerScreenState.Disabled(string, string2, intent);
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable$Companion$fromView$1 expandable$Companion$fromView$1) {
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity(new Intent(this.appContext, (Class<?>) ControlsActivity.class).addFlags(335544320).putExtra("extra_animate", true), ((Boolean) this.component.canShowWhileLockedSetting.getValue()).booleanValue());
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final String pickerName() {
        Context context = this.context;
        this.component.controlsTileResourceConfiguration.getClass();
        return context.getString(R.string.quick_controls_title);
    }
}
