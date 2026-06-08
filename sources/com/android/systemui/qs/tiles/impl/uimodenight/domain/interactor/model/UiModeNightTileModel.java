package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UiModeNightTileModel {
    public LocalTime customNightModeEnd;
    public LocalTime customNightModeStart;
    public boolean is24HourFormat;
    public boolean isLocationEnabled;
    public boolean isNightMode;
    public boolean isPowerSave;
    public int nightModeCustomType;
    public int uiMode;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiModeNightTileModel)) {
            return false;
        }
        UiModeNightTileModel uiModeNightTileModel = (UiModeNightTileModel) obj;
        return this.uiMode == uiModeNightTileModel.uiMode && this.isNightMode == uiModeNightTileModel.isNightMode && this.isPowerSave == uiModeNightTileModel.isPowerSave && this.isLocationEnabled == uiModeNightTileModel.isLocationEnabled && this.nightModeCustomType == uiModeNightTileModel.nightModeCustomType && this.is24HourFormat == uiModeNightTileModel.is24HourFormat && Intrinsics.areEqual(this.customNightModeEnd, uiModeNightTileModel.customNightModeEnd) && Intrinsics.areEqual(this.customNightModeStart, uiModeNightTileModel.customNightModeStart);
    }

    public final int hashCode() {
        return this.customNightModeStart.hashCode() + ((this.customNightModeEnd.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.nightModeCustomType, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.uiMode) * 31, 31, this.isNightMode), 31, this.isPowerSave), 31, this.isLocationEnabled), 31), 31, this.is24HourFormat)) * 31);
    }

    public final String toString() {
        int i = this.uiMode;
        boolean z = this.isNightMode;
        boolean z2 = this.isPowerSave;
        boolean z3 = this.isLocationEnabled;
        int i2 = this.nightModeCustomType;
        boolean z4 = this.is24HourFormat;
        LocalTime localTime = this.customNightModeEnd;
        LocalTime localTime2 = this.customNightModeStart;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("UiModeNightTileModel(uiMode=", i, ", isNightMode=", z, ", isPowerSave=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isLocationEnabled=", ", nightModeCustomType=", sbM, z2, z3);
        sbM.append(i2);
        sbM.append(", is24HourFormat=");
        sbM.append(z4);
        sbM.append(", customNightModeEnd=");
        sbM.append(localTime);
        sbM.append(", customNightModeStart=");
        sbM.append(localTime2);
        sbM.append(")");
        return sbM.toString();
    }
}
