package com.android.systemui.statusbar.notification.data.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifStats {
    public static final NotifStats empty = new NotifStats(false, false, false, false);
    public final boolean hasClearableAlertingNotifs;
    public final boolean hasClearableSilentNotifs;
    public final boolean hasNonClearableAlertingNotifs;
    public final boolean hasNonClearableSilentNotifs;

    public NotifStats(boolean z, boolean z2, boolean z3, boolean z4) {
        this.hasNonClearableAlertingNotifs = z;
        this.hasClearableAlertingNotifs = z2;
        this.hasNonClearableSilentNotifs = z3;
        this.hasClearableSilentNotifs = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotifStats)) {
            return false;
        }
        NotifStats notifStats = (NotifStats) obj;
        return this.hasNonClearableAlertingNotifs == notifStats.hasNonClearableAlertingNotifs && this.hasClearableAlertingNotifs == notifStats.hasClearableAlertingNotifs && this.hasNonClearableSilentNotifs == notifStats.hasNonClearableSilentNotifs && this.hasClearableSilentNotifs == notifStats.hasClearableSilentNotifs;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasClearableSilentNotifs) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.hasNonClearableAlertingNotifs) * 31, 31, this.hasClearableAlertingNotifs), 31, this.hasNonClearableSilentNotifs);
    }

    public final String toString() {
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", hasClearableSilentNotifs=", ")", BiometricUnlockLogger$$ExternalSyntheticOutline0.m("NotifStats(hasNonClearableAlertingNotifs=", ", hasClearableAlertingNotifs=", ", hasNonClearableSilentNotifs=", this.hasNonClearableAlertingNotifs, this.hasClearableAlertingNotifs), this.hasNonClearableSilentNotifs, this.hasClearableSilentNotifs);
    }
}
