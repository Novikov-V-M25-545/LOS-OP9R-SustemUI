package com.android.wm.shell.dagger;

import android.R;
import android.content.Context;
import android.os.SystemProperties;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideDesktopConfigFactory implements Provider {
    public static DesktopConfigImpl provideDesktopConfig(Context context, DesktopState desktopState) {
        int i;
        DesktopConfigImpl desktopConfigImpl = new DesktopConfigImpl();
        desktopConfigImpl.context = context;
        desktopConfigImpl.desktopState = desktopState;
        desktopConfigImpl.useDesktopOverrideDensity = DesktopConfigImpl.DESKTOP_DENSITY_OVERRIDE_ENABLED && (i = DesktopConfigImpl.DESKTOP_DENSITY_OVERRIDE) >= 100 && i <= 1000;
        desktopConfigImpl.windowDecorPreWarmSize = SystemProperties.getInt("persist.wm.debug.desktop_window_decor_pre_warm_size", 2);
        desktopConfigImpl.isVeiledResizeEnabled = SystemProperties.getBoolean("persist.wm.debug.desktop_veiled_resizing", true);
        desktopConfigImpl.useAppToWebBuildTimeGenericLinks = SystemProperties.getBoolean("persist.wm.debug.use_app_to_web_build_time_generic_links", true);
        desktopConfigImpl.useRoundedCorners = SystemProperties.getBoolean("persist.wm.debug.desktop_use_rounded_corners", true);
        desktopConfigImpl.maxTaskLimit = SystemProperties.getInt("persist.wm.debug.desktop_max_task_limit", context.getResources().getInteger(R.integer.config_mobile_mtu));
        desktopConfigImpl.maxDeskLimit = SystemProperties.getInt("persist.wm.debug.desktop_max_desk_limit", context.getResources().getInteger(R.integer.config_motionPredictionOffsetNanos));
        desktopConfigImpl.desktopDensityOverride = SystemProperties.getInt("persist.wm.debug.desktop_mode_density", 284);
        VarHandle.storeStoreFence();
        return desktopConfigImpl;
    }
}
