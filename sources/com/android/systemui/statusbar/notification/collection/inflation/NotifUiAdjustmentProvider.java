package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.settings.SecureSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifUiAdjustmentProvider {
    public ListenerSet dirtyListeners;
    public boolean isSnoozeSettingsEnabled;
    public NotificationLockscreenUserManager lockscreenUserManager;
    public NotifUiAdjustmentProvider$notifStateChangedListener$1 notifStateChangedListener;
    public NotifUiAdjustmentProvider$onSensitiveStateChangedListener$1 onSensitiveStateChangedListener;
    public SectionStyleProvider sectionStyleProvider;
    public SecureSettings secureSettings;
    public SensitiveNotificationProtectionController sensitiveNotifProtectionController;
    public NotifUiAdjustmentProvider$settingsObserver$1 settingsObserver;
    public NotifUiAdjustmentProvider$userTrackerCallback$1 userTrackerCallback;

    public final void updateSnoozeEnabled() {
        this.isSnoozeSettingsEnabled = this.secureSettings.getIntForUser(0, "show_notification_snooze", -2) == 1;
    }
}
