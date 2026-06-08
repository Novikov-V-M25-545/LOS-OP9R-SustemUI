package com.android.systemui.display.flags;

import android.window.DesktopExperienceFlags;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WmCallbackForSysDecorFlag {
    public static final DesktopExperienceFlags.DesktopExperienceFlag FLAG = new DesktopExperienceFlags.DesktopExperienceFlag(WmCallbackForSysDecorFlag$FLAG$1.INSTANCE, true, "com.android.window.flags.enable_sys_decors_callbacks_via_wm");

    public static final boolean isEnabled() {
        return FLAG.isTrue() && DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue();
    }
}
