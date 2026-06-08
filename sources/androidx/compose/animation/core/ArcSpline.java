package androidx.compose.animation.core;

import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ArcSpline {
    public final Arc[][] arcs;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Arc {
        public float arcDistance;
        public float arcVelocity;
        public float ellipseA;
        public float ellipseB;
        public float ellipseCenterX;
        public float ellipseCenterY;
        public boolean isLinear;
        public float[] lut;
        public float oneOverDeltaTime;
        public float time1;
        public float time2;
        public float tmpCosAngle;
        public float tmpSinAngle;
        public float vertical;
        public float x1;
        public float x2;
        public float y1;
        public float y2;

        public final float calcDX() {
            float f = this.ellipseA * this.tmpCosAngle;
            return f * this.vertical * (this.arcVelocity / ((float) Math.hypot(f, (-this.ellipseB) * this.tmpSinAngle)));
        }

        public final float calcDY() {
            float f = this.ellipseA * this.tmpCosAngle;
            float f2 = (-this.ellipseB) * this.tmpSinAngle;
            return f2 * this.vertical * (this.arcVelocity / ((float) Math.hypot(f, f2)));
        }

        public final void setPoint(float f) {
            float f2 = (this.vertical == -1.0f ? this.time2 - f : f - this.time1) * this.oneOverDeltaTime;
            float fM = 0.0f;
            if (f2 > 0.0f) {
                fM = 1.0f;
                if (f2 < 1.0f) {
                    float f3 = f2 * 100;
                    int i = (int) f3;
                    float[] fArr = this.lut;
                    float f4 = fArr[i];
                    fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(fArr[i + 1], f4, f3 - i, f4);
                }
            }
            double d = fM * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(d);
            this.tmpCosAngle = (float) Math.cos(d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ArcSpline(int[] r33, float[] r34, float[][] r35) {
        /*
            Method dump skipped, instruction units count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.ArcSpline.<init>(int[], float[], float[][]):void");
    }
}
