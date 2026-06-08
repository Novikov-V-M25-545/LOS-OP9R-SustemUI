package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Utils {
    public static final long Zero = FloatFloatPair.m2constructorimpl(0.0f, 0.0f);
    public static final float FloatPi = 3.1415927f;

    public static final long directionVector(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (fSqrt > 0.0f) {
            return FloatFloatPair.m2constructorimpl(f / fSqrt, f2 / fSqrt);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    public static final float interpolate(float f, float f2, float f3) {
        return (f3 * f2) + ((1 - f3) * f);
    }

    public static final float positiveModulo(float f) {
        return ((f % 1.0f) + 1.0f) % 1.0f;
    }

    /* JADX INFO: renamed from: radialToCartesian-L6JJ3z0$default, reason: not valid java name */
    public static long m813radialToCartesianL6JJ3z0$default(float f, float f2) {
        double d = f2;
        return PointKt.m810plusybeJwSQ(PointKt.m811timesso9K2fw(f, FloatFloatPair.m2constructorimpl((float) Math.cos(d), (float) Math.sin(d))), Zero);
    }
}
