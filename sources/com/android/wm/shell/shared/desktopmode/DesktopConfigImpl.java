package com.android.wm.shell.shared.desktopmode;

import android.app.TaskInfo;
import android.content.Context;
import android.os.SystemProperties;
import android.window.DesktopModeFlags;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopConfigImpl implements DesktopConfig {
    public Context context;
    public int desktopDensityOverride;
    public DesktopState desktopState;
    public boolean isVeiledResizeEnabled;
    public int maxDeskLimit;
    public int maxTaskLimit;
    public boolean useAppToWebBuildTimeGenericLinks;
    public boolean useDesktopOverrideDensity;
    public boolean useRoundedCorners;
    public int windowDecorPreWarmSize;
    public static final boolean USE_WINDOW_SHADOWS = SystemProperties.getBoolean("persist.wm.debug.desktop_use_window_shadows", true);
    public static final boolean USE_WINDOW_SHADOWS_FOCUSED_WINDOW = SystemProperties.getBoolean("persist.wm.debug.desktop_use_window_shadows_focused_window", false);
    public static final boolean DESKTOP_DENSITY_OVERRIDE_ENABLED = SystemProperties.getBoolean("persist.wm.debug.desktop_mode_density_enabled", false);
    public static final int DESKTOP_DENSITY_OVERRIDE = SystemProperties.getInt("persist.wm.debug.desktop_mode_density", 284);

    public final boolean shouldSetBackground(TaskInfo taskInfo) {
        if (taskInfo.isFreeform()) {
            return !this.isVeiledResizeEnabled || DesktopModeFlags.ENABLE_OPAQUE_BACKGROUND_FOR_TRANSPARENT_WINDOWS.isTrue();
        }
        return false;
    }

    public final boolean useWindowShadow(boolean z) {
        if (USE_WINDOW_SHADOWS) {
            return true;
        }
        return z && USE_WINDOW_SHADOWS_FOCUSED_WINDOW;
    }
}
