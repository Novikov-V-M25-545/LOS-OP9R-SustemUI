package com.android.systemui.statusbar.policy.vpn.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VpnState {
    public final boolean isBranded;
    public final boolean isEnabled;
    public final boolean isValidated;

    public VpnState(boolean z, boolean z2, boolean z3) {
        this.isEnabled = z;
        this.isBranded = z2;
        this.isValidated = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VpnState)) {
            return false;
        }
        VpnState vpnState = (VpnState) obj;
        return this.isEnabled == vpnState.isEnabled && this.isBranded == vpnState.isBranded && this.isValidated == vpnState.isValidated;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isValidated) + TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isEnabled) * 31, 31, this.isBranded);
    }

    public final String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("VpnState(isEnabled=", ", isBranded=", ", isValidated=", this.isEnabled, this.isBranded), this.isValidated, ")");
    }
}
