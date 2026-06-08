package com.android.systemui.statusbar.pipeline.shared.domain.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarDisableFlagsVisibilityModel {
    public boolean animate;
    public boolean areNotificationIconsAllowed;
    public boolean isClockAllowed;
    public boolean isSystemInfoAllowed;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusBarDisableFlagsVisibilityModel)) {
            return false;
        }
        StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) obj;
        return this.isClockAllowed == statusBarDisableFlagsVisibilityModel.isClockAllowed && this.areNotificationIconsAllowed == statusBarDisableFlagsVisibilityModel.areNotificationIconsAllowed && this.isSystemInfoAllowed == statusBarDisableFlagsVisibilityModel.isSystemInfoAllowed && this.animate == statusBarDisableFlagsVisibilityModel.animate;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.animate) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isClockAllowed) * 31, 31, this.areNotificationIconsAllowed), 31, this.isSystemInfoAllowed);
    }

    public final String toString() {
        boolean z = this.isClockAllowed;
        boolean z2 = this.areNotificationIconsAllowed;
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", animate=", ")", BiometricUnlockLogger$$ExternalSyntheticOutline0.m("StatusBarDisableFlagsVisibilityModel(isClockAllowed=", ", areNotificationIconsAllowed=", ", isSystemInfoAllowed=", z, z2), this.isSystemInfoAllowed, this.animate);
    }
}
