package com.android.systemui.scene.data.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DualShadeEducationImpressionModel {
    public final boolean everShownNotificationsShade;
    public final boolean everShownNotificationsTooltip;
    public final boolean everShownQuickSettingsShade;
    public final boolean everShownQuickSettingsTooltip;

    public DualShadeEducationImpressionModel(boolean z, boolean z2, boolean z3, boolean z4) {
        this.everShownNotificationsShade = z;
        this.everShownQuickSettingsShade = z2;
        this.everShownNotificationsTooltip = z3;
        this.everShownQuickSettingsTooltip = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualShadeEducationImpressionModel)) {
            return false;
        }
        DualShadeEducationImpressionModel dualShadeEducationImpressionModel = (DualShadeEducationImpressionModel) obj;
        return this.everShownNotificationsShade == dualShadeEducationImpressionModel.everShownNotificationsShade && this.everShownQuickSettingsShade == dualShadeEducationImpressionModel.everShownQuickSettingsShade && this.everShownNotificationsTooltip == dualShadeEducationImpressionModel.everShownNotificationsTooltip && this.everShownQuickSettingsTooltip == dualShadeEducationImpressionModel.everShownQuickSettingsTooltip;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.everShownQuickSettingsTooltip) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.everShownNotificationsShade) * 31, 31, this.everShownQuickSettingsShade), 31, this.everShownNotificationsTooltip);
    }

    public final String toString() {
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", everShownQuickSettingsTooltip=", ")", BiometricUnlockLogger$$ExternalSyntheticOutline0.m("DualShadeEducationImpressionModel(everShownNotificationsShade=", ", everShownQuickSettingsShade=", ", everShownNotificationsTooltip=", this.everShownNotificationsShade, this.everShownQuickSettingsShade), this.everShownNotificationsTooltip, this.everShownQuickSettingsTooltip);
    }
}
