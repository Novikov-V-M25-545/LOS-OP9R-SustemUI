package com.android.systemui.power;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryStateSnapshot {
    public int batteryLevel;
    public int batteryStatus;
    public int bucket;
    public boolean isPowerSaver;
    public int lowLevelThreshold;
    public boolean plugged;
    public int severeLevelThreshold;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryStateSnapshot)) {
            return false;
        }
        BatteryStateSnapshot batteryStateSnapshot = (BatteryStateSnapshot) obj;
        return this.batteryLevel == batteryStateSnapshot.batteryLevel && this.isPowerSaver == batteryStateSnapshot.isPowerSaver && this.plugged == batteryStateSnapshot.plugged && this.bucket == batteryStateSnapshot.bucket && this.batteryStatus == batteryStateSnapshot.batteryStatus && this.severeLevelThreshold == batteryStateSnapshot.severeLevelThreshold && this.lowLevelThreshold == batteryStateSnapshot.lowLevelThreshold;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + TransitionData$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.lowLevelThreshold, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.severeLevelThreshold, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.batteryStatus, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bucket, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.batteryLevel) * 31, 31, this.isPowerSaver), 31, this.plugged), 31), 31), 31), 31), 31, -1L), 31, -1L), 31, -1L), 31, -1L), 31, false);
    }

    public final String toString() {
        int i = this.batteryLevel;
        boolean z = this.isPowerSaver;
        boolean z2 = this.plugged;
        int i2 = this.bucket;
        int i3 = this.batteryStatus;
        int i4 = this.severeLevelThreshold;
        int i5 = this.lowLevelThreshold;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("BatteryStateSnapshot(batteryLevel=", i, ", isPowerSaver=", z, ", plugged=");
        sbM.append(z2);
        sbM.append(", bucket=");
        sbM.append(i2);
        sbM.append(", batteryStatus=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", severeLevelThreshold=", i4, ", lowLevelThreshold=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, i5, ", timeRemainingMillis=-1, averageTimeToDischargeMillis=-1, severeThresholdMillis=-1, lowThresholdMillis=-1, isBasedOnUsage=false, isLowWarningEnabled=true)");
    }
}
