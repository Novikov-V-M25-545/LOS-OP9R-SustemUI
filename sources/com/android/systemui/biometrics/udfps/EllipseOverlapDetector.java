package com.android.systemui.biometrics.udfps;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.EllipseOverlapDetectorParams;
import kotlin.internal.ProgressionUtilKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EllipseOverlapDetector implements OverlapDetector {
    public EllipseOverlapDetectorParams params;

    @Override // com.android.systemui.biometrics.udfps.OverlapDetector
    public final boolean isGoodOverlap(NormalizedTouchData normalizedTouchData, Rect rect, Rect rect2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        float f;
        Rect rect3 = rect;
        EllipseOverlapDetectorParams ellipseOverlapDetectorParams = this.params;
        boolean zIsWithinBounds = normalizedTouchData.isWithinBounds(rect);
        float f2 = normalizedTouchData.orientation;
        boolean z4 = true;
        if (zIsWithinBounds) {
            return true;
        }
        boolean z5 = false;
        if (!normalizedTouchData.isWithinBounds(rect2)) {
            return false;
        }
        int i3 = rect3.top;
        int i4 = rect3.bottom;
        int i5 = ellipseOverlapDetectorParams.stepSize;
        if (i5 <= 0) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i5, "Step must be positive, was: ", "."));
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i3, i4, i5);
        if (i3 <= progressionLastElement) {
            z3 = false;
            i = 0;
            i2 = 0;
            while (true) {
                int i6 = rect3.left;
                int i7 = rect3.right;
                z = z4;
                int i8 = ellipseOverlapDetectorParams.stepSize;
                if (i8 <= 0) {
                    throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i8, "Step must be positive, was: ", "."));
                }
                int progressionLastElement2 = ProgressionUtilKt.getProgressionLastElement(i6, i7, i8);
                if (i6 <= progressionLastElement2) {
                    while (true) {
                        int iCenterX = rect3.centerX();
                        int iCenterY = rect3.centerY();
                        z2 = z5;
                        int iWidth = rect3.width() / 2;
                        int i9 = iCenterX - i6;
                        int i10 = iCenterY - i3;
                        int i11 = (i10 * i10) + (i9 * i9);
                        boolean z6 = z3;
                        float f3 = i11;
                        float f4 = iWidth * ellipseOverlapDetectorParams.targetSize;
                        SensorPixelPosition sensorPixelPosition = f3 <= f4 * f4 ? SensorPixelPosition.TARGET : i11 <= iWidth * iWidth ? SensorPixelPosition.SENSOR : SensorPixelPosition.OUTSIDE;
                        if (sensorPixelPosition != SensorPixelPosition.OUTSIDE) {
                            int i12 = i + 1;
                            Point point = new Point(i6, i3);
                            float fCos = (float) Math.cos(f2);
                            float f5 = point.x;
                            float f6 = normalizedTouchData.x;
                            float f7 = (f5 - f6) * fCos;
                            double d = f2;
                            float fSin = (float) Math.sin(d);
                            float f8 = point.y;
                            f = f2;
                            float f9 = normalizedTouchData.y;
                            float f10 = (f8 - f9) * fSin;
                            float fSin2 = (point.x - f6) * ((float) Math.sin(d));
                            float fCos2 = (point.y - f9) * ((float) Math.cos(d));
                            float f11 = f7 + f10;
                            float f12 = 2;
                            float f13 = normalizedTouchData.minor / f12;
                            float f14 = (f11 * f11) / (f13 * f13);
                            float f15 = fSin2 - fCos2;
                            float f16 = normalizedTouchData.major / f12;
                            if (((f15 * f15) / (f16 * f16)) + f14 <= 1.0f) {
                                i2++;
                                z3 = z6 | (sensorPixelPosition == SensorPixelPosition.TARGET ? z : z2);
                            } else {
                                z3 = z6;
                            }
                            i = i12;
                        } else {
                            f = f2;
                            z3 = z6;
                        }
                        if (i6 == progressionLastElement2) {
                            break;
                        }
                        i6 += i8;
                        rect3 = rect;
                        z5 = z2;
                        f2 = f;
                    }
                } else {
                    f = f2;
                    z2 = z5;
                }
                if (i3 == progressionLastElement) {
                    break;
                }
                i3 += i5;
                z4 = z;
                rect3 = rect;
                z5 = z2;
                f2 = f;
            }
        } else {
            z = true;
            z2 = false;
            z3 = false;
            i = 0;
            i2 = 0;
        }
        return (((float) i2) / ((float) i) < ellipseOverlapDetectorParams.minOverlap || !z3) ? z2 : z;
    }
}
