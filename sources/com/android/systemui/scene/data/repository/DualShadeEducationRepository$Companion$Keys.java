package com.android.systemui.scene.data.repository;

import androidx.datastore.preferences.core.Preferences$Key;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DualShadeEducationRepository$Companion$Keys {
    public static final Preferences$Key EverShownNotificationsTooltip = null;
    public static final Preferences$Key EverShownQuickSettingsTooltip = null;
    public static final Preferences$Key EverShownNotificationsShade = new Preferences$Key("ever_shown_notifications_shade");
    public static final Preferences$Key EverShownQuickSettingsShade = new Preferences$Key("ever_shown_quick_settings_shade");

    static {
        new Preferences$Key("ever_shown_notifications_tooltip");
        new Preferences$Key("ever_shown_quick_settings_tooltip");
    }
}
