package com.android.systemui.biometrics.udfps;

import android.graphics.Rect;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NormalizedTouchData {
    public final long gestureStart;
    public final float major;
    public final float minor;
    public final float orientation;
    public final int pointerId;
    public final long time;
    public final float x;
    public final float y;

    public /* synthetic */ NormalizedTouchData() {
        this(-1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NormalizedTouchData)) {
            return false;
        }
        NormalizedTouchData normalizedTouchData = (NormalizedTouchData) obj;
        return this.pointerId == normalizedTouchData.pointerId && Float.compare(this.x, normalizedTouchData.x) == 0 && Float.compare(this.y, normalizedTouchData.y) == 0 && Float.compare(this.minor, normalizedTouchData.minor) == 0 && Float.compare(this.major, normalizedTouchData.major) == 0 && Float.compare(this.orientation, normalizedTouchData.orientation) == 0 && this.time == normalizedTouchData.time && this.gestureStart == normalizedTouchData.gestureStart;
    }

    public final int hashCode() {
        return Long.hashCode(this.gestureStart) + Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Integer.hashCode(this.pointerId) * 31, this.x, 31), this.y, 31), this.minor, 31), this.major, 31), this.orientation, 31), 31, this.time);
    }

    public final boolean isWithinBounds(Rect rect) {
        float f = rect.left;
        float f2 = this.x;
        if (f > f2 || rect.right < f2) {
            return false;
        }
        float f3 = rect.top;
        float f4 = this.y;
        return f3 <= f4 && ((float) rect.bottom) >= f4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NormalizedTouchData(pointerId=");
        sb.append(this.pointerId);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sb, this.y, ", minor=", this.minor, ", major=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sb, this.major, ", orientation=", this.orientation, ", time=");
        sb.append(this.time);
        sb.append(", gestureStart=");
        sb.append(this.gestureStart);
        sb.append(")");
        return sb.toString();
    }

    public NormalizedTouchData(int i, float f, float f2, float f3, float f4, float f5, long j, long j2) {
        this.pointerId = i;
        this.x = f;
        this.y = f2;
        this.minor = f3;
        this.major = f4;
        this.orientation = f5;
        this.time = j;
        this.gestureStart = j2;
    }
}
