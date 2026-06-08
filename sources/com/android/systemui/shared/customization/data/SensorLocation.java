package com.android.systemui.shared.customization.data;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorLocation {
    public int naturalCenterX;
    public int naturalCenterY;
    public int naturalRadius;
    public float scale;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SensorLocation)) {
            return false;
        }
        SensorLocation sensorLocation = (SensorLocation) obj;
        return this.naturalCenterX == sensorLocation.naturalCenterX && this.naturalCenterY == sensorLocation.naturalCenterY && this.naturalRadius == sensorLocation.naturalRadius && Float.compare(this.scale, sensorLocation.scale) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.scale) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.naturalRadius, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.naturalCenterY, Integer.hashCode(this.naturalCenterX) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.naturalCenterX;
        int i2 = this.naturalCenterY;
        int i3 = this.naturalRadius;
        float f = this.scale;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "SensorLocation(naturalCenterX=", ", naturalCenterY=", ", naturalRadius=");
        sbM.append(i3);
        sbM.append(", scale=");
        sbM.append(f);
        sbM.append(")");
        return sbM.toString();
    }
}
