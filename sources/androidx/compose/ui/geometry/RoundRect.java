package androidx.compose.ui.geometry;

import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoundRect {
    public final float bottom;
    public final long bottomLeftCornerRadius;
    public final long bottomRightCornerRadius;
    public final float left;
    public final float right;
    public final float top;
    public final long topLeftCornerRadius;
    public final long topRightCornerRadius;

    static {
        RoundRectKt.m396RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.topLeftCornerRadius = j;
        this.topRightCornerRadius = j2;
        this.bottomRightCornerRadius = j3;
        this.bottomLeftCornerRadius = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) obj;
        return Float.compare(this.left, roundRect.left) == 0 && Float.compare(this.top, roundRect.top) == 0 && Float.compare(this.right, roundRect.right) == 0 && Float.compare(this.bottom, roundRect.bottom) == 0 && CornerRadius.m377equalsimpl0(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && CornerRadius.m377equalsimpl0(this.topRightCornerRadius, roundRect.topRightCornerRadius) && CornerRadius.m377equalsimpl0(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && CornerRadius.m377equalsimpl0(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    public final float getHeight() {
        return this.bottom - this.top;
    }

    public final float getWidth() {
        return this.right - this.left;
    }

    public final int hashCode() {
        return Long.hashCode(this.bottomLeftCornerRadius) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.left) * 31, this.top, 31), this.right, 31), this.bottom, 31), 31, this.topLeftCornerRadius), 31, this.topRightCornerRadius), 31, this.bottomRightCornerRadius);
    }

    public final String toString() {
        String str = GeometryUtilsKt.toStringAsFixed(this.left) + ", " + GeometryUtilsKt.toStringAsFixed(this.top) + ", " + GeometryUtilsKt.toStringAsFixed(this.right) + ", " + GeometryUtilsKt.toStringAsFixed(this.bottom);
        long j = this.topLeftCornerRadius;
        long j2 = this.topRightCornerRadius;
        boolean zM377equalsimpl0 = CornerRadius.m377equalsimpl0(j, j2);
        long j3 = this.bottomRightCornerRadius;
        long j4 = this.bottomLeftCornerRadius;
        if (!zM377equalsimpl0 || !CornerRadius.m377equalsimpl0(j2, j3) || !CornerRadius.m377equalsimpl0(j3, j4)) {
            StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("RoundRect(rect=", str, ", topLeft=");
            sbM.append((Object) CornerRadius.m378toStringimpl(j));
            sbM.append(", topRight=");
            sbM.append((Object) CornerRadius.m378toStringimpl(j2));
            sbM.append(", bottomRight=");
            sbM.append((Object) CornerRadius.m378toStringimpl(j3));
            sbM.append(", bottomLeft=");
            sbM.append((Object) CornerRadius.m378toStringimpl(j4));
            sbM.append(')');
            return sbM.toString();
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            StringBuilder sbM2 = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("RoundRect(rect=", str, ", radius=");
            sbM2.append(GeometryUtilsKt.toStringAsFixed(Float.intBitsToFloat(i)));
            sbM2.append(')');
            return sbM2.toString();
        }
        StringBuilder sbM3 = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("RoundRect(rect=", str, ", x=");
        sbM3.append(GeometryUtilsKt.toStringAsFixed(Float.intBitsToFloat(i)));
        sbM3.append(", y=");
        sbM3.append(GeometryUtilsKt.toStringAsFixed(Float.intBitsToFloat(i2)));
        sbM3.append(')');
        return sbM3.toString();
    }
}
