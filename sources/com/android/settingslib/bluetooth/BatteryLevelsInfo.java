package com.android.settingslib.bluetooth;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BatteryLevelsInfo {
    public final int caseBatteryLevel;
    public final int leftBatteryLevel;
    public final int overallBatteryLevel;
    public final int rightBatteryLevel;

    public BatteryLevelsInfo(int i, int i2, int i3, int i4) {
        this.leftBatteryLevel = i;
        this.rightBatteryLevel = i2;
        this.caseBatteryLevel = i3;
        this.overallBatteryLevel = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryLevelsInfo)) {
            return false;
        }
        BatteryLevelsInfo batteryLevelsInfo = (BatteryLevelsInfo) obj;
        return this.leftBatteryLevel == batteryLevelsInfo.leftBatteryLevel && this.rightBatteryLevel == batteryLevelsInfo.rightBatteryLevel && this.caseBatteryLevel == batteryLevelsInfo.caseBatteryLevel && this.overallBatteryLevel == batteryLevelsInfo.overallBatteryLevel;
    }

    public final int hashCode() {
        return Integer.hashCode(this.overallBatteryLevel) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.caseBatteryLevel, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rightBatteryLevel, Integer.hashCode(this.leftBatteryLevel) * 31, 31), 31);
    }

    public final String toString() {
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.leftBatteryLevel, this.rightBatteryLevel, "BatteryLevelsInfo(leftBatteryLevel=", ", rightBatteryLevel=", ", caseBatteryLevel="), this.caseBatteryLevel, ", overallBatteryLevel=", this.overallBatteryLevel, ")");
    }
}
