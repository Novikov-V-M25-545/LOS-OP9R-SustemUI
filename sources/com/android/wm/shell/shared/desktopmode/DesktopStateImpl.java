package com.android.wm.shell.shared.desktopmode;

import android.R;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.SystemProperties;
import android.provider.Settings;
import android.view.Display;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopStateImpl implements DesktopState {
    public final boolean canEnterDesktopMode;
    public final boolean canInternalDisplayHostDesktops;
    public final DisplayManager displayManager;
    public final boolean enableMultipleDesktops;
    public final boolean enforceDeviceRestrictions;
    public final boolean enterDesktopByDefaultOnFreeformDisplay;
    public final boolean isFreeformEnabled;
    public final Lazy projectedModeState$delegate;
    public final WindowManager windowManager;

    public DesktopStateImpl(Context context) {
        Display[] displays;
        this.windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        this.displayManager = displayManager;
        DesktopStateImpl$$ExternalSyntheticLambda0 desktopStateImpl$$ExternalSyntheticLambda0 = new DesktopStateImpl$$ExternalSyntheticLambda0();
        desktopStateImpl$$ExternalSyntheticLambda0.f$0 = context;
        desktopStateImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.projectedModeState$delegate = LazyKt__LazyJVMKt.lazy(desktopStateImpl$$ExternalSyntheticLambda0);
        boolean z = true;
        boolean z2 = SystemProperties.getBoolean("persist.wm.debug.desktop_mode_enforce_device_restrictions", true);
        this.enforceDeviceRestrictions = z2;
        boolean z3 = context.getResources().getBoolean(R.bool.config_knownNetworksEnabledForService);
        boolean z4 = context.getResources().getBoolean(R.bool.config_launchCameraOnCameraLensCoverToggle);
        boolean z5 = context.getResources().getBoolean(R.bool.config_cameraDoubleTapPowerGestureEnabled);
        this.canInternalDisplayHostDesktops = z5;
        boolean z6 = ((!z2 || z4) && ((DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() || z5) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MODE.isTrue())) || (DesktopModeFlags.isDesktopModeForcedEnabled() && (!z2 || ((z4 && z5) || z3)));
        this.canEnterDesktopMode = z6;
        this.enterDesktopByDefaultOnFreeformDisplay = DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_BASED_DEFAULT_TO_DESKTOP_BUGFIX.isTrue() || (DesktopExperienceFlags.ENTER_DESKTOP_BY_DEFAULT_ON_FREEFORM_DISPLAYS.isTrue() && SystemProperties.getBoolean("persist.wm.debug.enter_desktop_by_default_on_freeform_display", context.getResources().getBoolean(R.bool.config_forceOrientationListenerEnabledWhileDreaming)));
        this.enableMultipleDesktops = DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_FRONTEND.isTrue() && z6;
        if (displayManager != null && (displays = displayManager.getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED")) != null) {
            ArrayList arrayList = new ArrayList();
            for (Display display : displays) {
                if (display.getType() == 1) {
                    arrayList.add(display);
                }
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((Display) obj).getMinSizeDimensionDp() >= 600.0f) {
                        break;
                    }
                }
            }
        }
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
        boolean z7 = Settings.Global.getInt(context.getContentResolver(), "enable_freeform_support", 0) != 0;
        if (!zHasSystemFeature && !z7) {
            z = false;
        }
        this.isFreeformEnabled = z;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean canEnterDesktopMode() {
        return this.canEnterDesktopMode;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean enableMultipleDesktops() {
        return this.enableMultipleDesktops;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean enterDesktopByDefaultOnFreeformDisplay() {
        return this.enterDesktopByDefaultOnFreeformDisplay;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean getShouldShowHomeBehindDesktop() {
        return false;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isDesktopModeSupportedOnDisplay(Display display) {
        WindowManager windowManager;
        if (!this.canEnterDesktopMode) {
            return false;
        }
        if (!this.enforceDeviceRestrictions) {
            return true;
        }
        if (display.getType() == 1) {
            return this.canInternalDisplayHostDesktops;
        }
        if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() && (windowManager = this.windowManager) != null) {
            return windowManager.isEligibleForDesktopMode(display.getDisplayId());
        }
        return false;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isFreeformEnabled() {
        return this.isFreeformEnabled;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isProjectedMode() {
        return ((ProjectedModeState) this.projectedModeState$delegate.getValue()).isProjectedMode;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final /* bridge */ /* synthetic */ boolean overridesShowAppHandle() {
        return false;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isDesktopModeSupportedOnDisplay(int i) {
        Display display;
        DisplayManager displayManager = this.displayManager;
        if (displayManager == null || (display = displayManager.getDisplay(i)) == null) {
            return false;
        }
        return isDesktopModeSupportedOnDisplay(display);
    }
}
