package androidx.graphics.shapes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedCorner {
    public long center;
    public float cornerRadius;
    public long d1;
    public long d2;
    public float expectedRoundCut;
    public long p0;
    public long p1;
    public long p2;
    public float smoothing;

    /* JADX WARN: Removed duplicated region for block: B:6:0x009d  */
    /* JADX INFO: renamed from: computeFlankingCurve-oAJzIJU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.graphics.shapes.Cubic m812computeFlankingCurveoAJzIJU(float r16, float r17, long r18, long r20, long r22, long r24, long r26, float r28) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.RoundedCorner.m812computeFlankingCurveoAJzIJU(float, float, long, long, long, long, long, float):androidx.graphics.shapes.Cubic");
    }

    public final float calculateActualSmoothingValue(float f) {
        float f2 = this.expectedRoundCut;
        float f3 = this.smoothing;
        if (f > getExpectedCut()) {
            return f3;
        }
        if (f > f2) {
            return ((f - f2) * f3) / (getExpectedCut() - f2);
        }
        return 0.0f;
    }

    public final float getExpectedCut() {
        return (1 + this.smoothing) * this.expectedRoundCut;
    }
}
