package com.android.systemui.statusbar.disableflags.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisableFlagsModel {
    public final boolean animate;
    public final boolean areNotificationIconsEnabled;
    public final int disable1;
    public final int disable2;
    public final boolean isClockEnabled;
    public final boolean isSystemInfoEnabled;

    public DisableFlagsModel(int i, int i2, boolean z) {
        this.disable1 = i;
        this.disable2 = i2;
        this.animate = z;
        boolean z2 = false;
        this.isClockEnabled = (8388608 & i) == 0;
        this.areNotificationIconsEnabled = (131072 & i) == 0;
        if ((i & 1048576) == 0 && (i2 & 2) == 0) {
            z2 = true;
        }
        this.isSystemInfoEnabled = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisableFlagsModel)) {
            return false;
        }
        DisableFlagsModel disableFlagsModel = (DisableFlagsModel) obj;
        return this.disable1 == disableFlagsModel.disable1 && this.disable2 == disableFlagsModel.disable2 && this.animate == disableFlagsModel.animate;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.animate) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.disable2, Integer.hashCode(this.disable1) * 31, 31);
    }

    public final boolean isQuickSettingsEnabled() {
        return (this.disable2 & 1) == 0;
    }

    public final String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.disable1, this.disable2, "DisableFlagsModel(disable1=", ", disable2=", ", animate="), this.animate, ")");
    }
}
