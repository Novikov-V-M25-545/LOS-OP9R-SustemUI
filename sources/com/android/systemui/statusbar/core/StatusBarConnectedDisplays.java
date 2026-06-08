package com.android.systemui.statusbar.core;

import android.window.DesktopExperienceFlags;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarConnectedDisplays {
    public static final DesktopExperienceFlags.DesktopExperienceFlag FLAG = new DesktopExperienceFlags.DesktopExperienceFlag(StatusBarConnectedDisplays$FLAG$1.INSTANCE, true, "com.android.systemui.shared.status_bar_connected_displays");

    public static final void assertInLegacyMode() {
        if (FLAG.isTrue()) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shared.status_bar_connected_displays is enabled.".toString());
        }
    }
}
