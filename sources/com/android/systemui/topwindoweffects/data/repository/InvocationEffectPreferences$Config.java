package com.android.systemui.topwindoweffects.data.repository;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InvocationEffectPreferences$Config {
    public long inwardsEffectDurationPadding;
    public boolean isEnabled;
    public long outwardsEffectDuration;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InvocationEffectPreferences$Config)) {
            return false;
        }
        InvocationEffectPreferences$Config invocationEffectPreferences$Config = (InvocationEffectPreferences$Config) obj;
        return this.isEnabled == invocationEffectPreferences$Config.isEnabled && this.inwardsEffectDurationPadding == invocationEffectPreferences$Config.inwardsEffectDurationPadding && this.outwardsEffectDuration == invocationEffectPreferences$Config.outwardsEffectDuration;
    }

    public final int hashCode() {
        return Long.hashCode(this.outwardsEffectDuration) + Scale$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isEnabled) * 31, 31, this.inwardsEffectDurationPadding);
    }

    public final String toString() {
        return "Config(isEnabled=" + this.isEnabled + ", inwardsEffectDurationPadding=" + this.inwardsEffectDurationPadding + ", outwardsEffectDuration=" + this.outwardsEffectDuration + ")";
    }
}
