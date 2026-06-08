package androidx.compose.animation;

import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlingCalculator {
    public Density density;
    public float friction;
    public float magicPhysicalCoefficient;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FlingInfo {
        public float distance;
        public long duration;
        public float initialVelocity;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlingInfo)) {
                return false;
            }
            FlingInfo flingInfo = (FlingInfo) obj;
            return Float.compare(this.initialVelocity, flingInfo.initialVelocity) == 0 && Float.compare(this.distance, flingInfo.distance) == 0 && this.duration == flingInfo.duration;
        }

        public final int hashCode() {
            return Long.hashCode(this.duration) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.initialVelocity) * 31, this.distance, 31);
        }

        public final String toString() {
            return "FlingInfo(initialVelocity=" + this.initialVelocity + ", distance=" + this.distance + ", duration=" + this.duration + ')';
        }
    }

    public final FlingInfo flingInfo(float f) {
        double splineDeceleration = getSplineDeceleration(f);
        double d = FlingCalculatorKt.DecelerationRate;
        double d2 = d - 1.0d;
        float fExp = (float) (Math.exp((d / d2) * splineDeceleration) * ((double) (this.friction * this.magicPhysicalCoefficient)));
        long jExp = (long) (Math.exp(splineDeceleration / d2) * 1000.0d);
        FlingInfo flingInfo = new FlingInfo();
        flingInfo.initialVelocity = f;
        flingInfo.distance = fExp;
        flingInfo.duration = jExp;
        VarHandle.storeStoreFence();
        return flingInfo;
    }

    public final double getSplineDeceleration(float f) {
        float[] fArr = AndroidFlingSpline.SplinePositions;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.friction * this.magicPhysicalCoefficient)));
    }
}
