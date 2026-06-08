package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import androidx.graphics.shapes.Shapes_androidKt;
import java.util.Arrays;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class Cubic {
    public final float[] points;

    public Cubic(float[] fArr) {
        this.points = fArr;
        if (fArr.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cubic)) {
            return false;
        }
        return Arrays.equals(this.points, ((Cubic) obj).points);
    }

    public final float getAnchor1X() {
        return this.points[6];
    }

    public final float getAnchor1Y() {
        return this.points[7];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.points);
    }

    /* JADX INFO: renamed from: pointOnCurve-OOQOV4g$graphics_shapes, reason: not valid java name */
    public final long m802pointOnCurveOOQOV4g$graphics_shapes(float f) {
        float f2 = 1 - f;
        float[] fArr = this.points;
        float f3 = f2 * f2 * f2;
        float f4 = 3 * f;
        float f5 = f4 * f2 * f2;
        float f6 = f4 * f * f2;
        float f7 = f * f * f;
        return FloatFloatPair.m2constructorimpl((getAnchor1X() * f7) + (fArr[4] * f6) + (fArr[2] * f5) + (fArr[0] * f3), (getAnchor1Y() * f7) + (fArr[5] * f6) + (fArr[3] * f5) + (fArr[1] * f3));
    }

    public final Pair split(float f) {
        float f2 = 1 - f;
        long jM802pointOnCurveOOQOV4g$graphics_shapes = m802pointOnCurveOOQOV4g$graphics_shapes(f);
        float[] fArr = this.points;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        float f7 = f2 * f2;
        float f8 = 2 * f2 * f;
        float f9 = f * f;
        return new Pair(CubicKt.Cubic(f3, f4, (f5 * f) + (f3 * f2), (f6 * f) + (f4 * f2), (fArr[4] * f9) + (f5 * f8) + (f3 * f7), (fArr[5] * f9) + (f6 * f8) + (f4 * f7), PointKt.m807getXDnnuFBc(jM802pointOnCurveOOQOV4g$graphics_shapes), PointKt.m808getYDnnuFBc(jM802pointOnCurveOOQOV4g$graphics_shapes)), CubicKt.Cubic(PointKt.m807getXDnnuFBc(jM802pointOnCurveOOQOV4g$graphics_shapes), PointKt.m808getYDnnuFBc(jM802pointOnCurveOOQOV4g$graphics_shapes), (getAnchor1X() * f9) + (fArr[4] * f8) + (fArr[2] * f7), (getAnchor1Y() * f9) + (fArr[5] * f8) + (fArr[3] * f7), (getAnchor1X() * f) + (fArr[4] * f2), (getAnchor1Y() * f) + (fArr[5] * f2), getAnchor1X(), getAnchor1Y()));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("anchor0: (");
        float[] fArr = this.points;
        sb.append(fArr[0]);
        sb.append(", ");
        sb.append(fArr[1]);
        sb.append(") control0: (");
        sb.append(fArr[2]);
        sb.append(", ");
        sb.append(fArr[3]);
        sb.append("), control1: (");
        sb.append(fArr[4]);
        sb.append(", ");
        sb.append(fArr[5]);
        sb.append("), anchor1: (");
        sb.append(getAnchor1X());
        sb.append(", ");
        sb.append(getAnchor1Y());
        sb.append(')');
        return sb.toString();
    }

    public final MutableCubic transformed(Shapes_androidKt.AnonymousClass1 anonymousClass1) {
        float[] fArr = new float[8];
        MutableCubic mutableCubic = new MutableCubic(fArr);
        float[] fArr2 = this.points;
        System.arraycopy(fArr2, 0, fArr, 0, (6 & 8) != 0 ? fArr2.length : 6);
        mutableCubic.transformOnePoint(anonymousClass1, 0);
        mutableCubic.transformOnePoint(anonymousClass1, 2);
        mutableCubic.transformOnePoint(anonymousClass1, 4);
        mutableCubic.transformOnePoint(anonymousClass1, 6);
        return mutableCubic;
    }
}
