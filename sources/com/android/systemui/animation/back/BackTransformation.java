package com.android.systemui.animation.back;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BackTransformation {
    public float scale;
    public ScalePivotPosition scalePivotPosition;
    public float translateX;
    public float translateY;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackTransformation)) {
            return false;
        }
        BackTransformation backTransformation = (BackTransformation) obj;
        return Float.compare(this.translateX, backTransformation.translateX) == 0 && Float.compare(this.translateY, backTransformation.translateY) == 0 && Float.compare(this.scale, backTransformation.scale) == 0 && this.scalePivotPosition == backTransformation.scalePivotPosition;
    }

    public final int hashCode() {
        int iM = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.translateX) * 31, this.translateY, 31), this.scale, 31);
        ScalePivotPosition scalePivotPosition = this.scalePivotPosition;
        return iM + (scalePivotPosition == null ? 0 : scalePivotPosition.hashCode());
    }

    public final String toString() {
        float f = this.translateX;
        float f2 = this.translateY;
        float f3 = this.scale;
        ScalePivotPosition scalePivotPosition = this.scalePivotPosition;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("BackTransformation(translateX=", f, ", translateY=", f2, ", scale=");
        sbM.append(f3);
        sbM.append(", scalePivotPosition=");
        sbM.append(scalePivotPosition);
        sbM.append(")");
        return sbM.toString();
    }
}
