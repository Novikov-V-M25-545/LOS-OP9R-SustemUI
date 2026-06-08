package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LengthMeasurer {
    /* JADX INFO: renamed from: closestProgressTo-XgqJiTY, reason: not valid java name */
    public static long m803closestProgressToXgqJiTY(Cubic cubic, float f) {
        float[] fArr = cubic.points;
        int i = 1;
        long jM2constructorimpl = FloatFloatPair.m2constructorimpl(fArr[0], fArr[1]);
        float f2 = 0.0f;
        float f3 = f;
        while (true) {
            float f4 = 3;
            float f5 = i / f4;
            long jM802pointOnCurveOOQOV4g$graphics_shapes = cubic.m802pointOnCurveOOQOV4g$graphics_shapes(f5);
            float fM806getDistanceDnnuFBc = PointKt.m806getDistanceDnnuFBc(PointKt.m809minusybeJwSQ(jM802pointOnCurveOOQOV4g$graphics_shapes, jM2constructorimpl));
            if (fM806getDistanceDnnuFBc >= f3) {
                return FloatFloatPair.m2constructorimpl(f5 - ((1.0f - (f3 / fM806getDistanceDnnuFBc)) / f4), f);
            }
            f3 -= fM806getDistanceDnnuFBc;
            f2 += fM806getDistanceDnnuFBc;
            if (i == 3) {
                return FloatFloatPair.m2constructorimpl(1.0f, f2);
            }
            i++;
            jM2constructorimpl = jM802pointOnCurveOOQOV4g$graphics_shapes;
        }
    }
}
