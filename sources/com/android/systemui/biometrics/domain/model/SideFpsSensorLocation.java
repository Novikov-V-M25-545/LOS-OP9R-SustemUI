package com.android.systemui.biometrics.domain.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsSensorLocation {
    public boolean isSensorVerticalInDefaultOrientation;
    public int left;
    public int length;
    public int top;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SideFpsSensorLocation)) {
            return false;
        }
        SideFpsSensorLocation sideFpsSensorLocation = (SideFpsSensorLocation) obj;
        return this.left == sideFpsSensorLocation.left && this.top == sideFpsSensorLocation.top && this.length == sideFpsSensorLocation.length && this.isSensorVerticalInDefaultOrientation == sideFpsSensorLocation.isSensorVerticalInDefaultOrientation;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSensorVerticalInDefaultOrientation) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.length, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.left;
        int i2 = this.top;
        int i3 = this.length;
        boolean z = this.isSensorVerticalInDefaultOrientation;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "SideFpsSensorLocation(left=", ", top=", ", length=");
        sbM.append(i3);
        sbM.append(", isSensorVerticalInDefaultOrientation=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
