package com.android.wm.shell.shared.desktopmode;

import android.os.SystemProperties;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DesktopModeStatus {
    public static final boolean ENFORCE_DEVICE_RESTRICTIONS;

    static {
        SystemProperties.getBoolean("persist.wm.debug.desktop_use_rounded_corners", true);
        ENFORCE_DEVICE_RESTRICTIONS = SystemProperties.getBoolean("persist.wm.debug.desktop_mode_enforce_device_restrictions", true);
    }

    public static boolean enforceDeviceRestrictions() {
        return ENFORCE_DEVICE_RESTRICTIONS;
    }
}
