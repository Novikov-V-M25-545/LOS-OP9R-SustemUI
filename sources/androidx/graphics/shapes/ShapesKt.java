package androidx.graphics.shapes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShapesKt {
    public static final RoundedPolygon star(int i, float f, CornerRounding cornerRounding) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Star radii must both be greater than 0");
        }
        if (f >= 1.0f) {
            throw new IllegalArgumentException("innerRadius must be less than radius");
        }
        float[] fArr = new float[i * 4];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = Utils.FloatPi / i;
            long jM813radialToCartesianL6JJ3z0$default = Utils.m813radialToCartesianL6JJ3z0$default(1.0f, 2 * f2 * i3);
            fArr[i2] = PointKt.m807getXDnnuFBc(jM813radialToCartesianL6JJ3z0$default) + 0.0f;
            fArr[i2 + 1] = PointKt.m808getYDnnuFBc(jM813radialToCartesianL6JJ3z0$default) + 0.0f;
            long jM813radialToCartesianL6JJ3z0$default2 = Utils.m813radialToCartesianL6JJ3z0$default(f, f2 * ((i3 * 2) + 1));
            int i4 = i2 + 3;
            fArr[i2 + 2] = PointKt.m807getXDnnuFBc(jM813radialToCartesianL6JJ3z0$default2) + 0.0f;
            i2 += 4;
            fArr[i4] = PointKt.m808getYDnnuFBc(jM813radialToCartesianL6JJ3z0$default2) + 0.0f;
        }
        return RoundedPolygonKt.RoundedPolygon(fArr, cornerRounding, null, 0.0f, 0.0f);
    }
}
