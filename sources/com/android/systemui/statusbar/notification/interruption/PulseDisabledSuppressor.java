package com.android.systemui.statusbar.notification.interruption;

import android.hardware.display.AmbientDisplayConfiguration;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PulseDisabledSuppressor extends VisualInterruptionCondition {
    public AmbientDisplayConfiguration ambientDisplayConfiguration;
    public UserTracker userTracker;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return !this.ambientDisplayConfiguration.pulseOnNotificationEnabled(((UserTrackerImpl) this.userTracker).getUserId());
    }
}
