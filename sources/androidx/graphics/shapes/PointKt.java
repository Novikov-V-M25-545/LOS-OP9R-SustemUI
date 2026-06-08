package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PointKt {
    /* JADX INFO: renamed from: div-so9K2fw, reason: not valid java name */
    public static final long m804divso9K2fw(float f, long j) {
        return FloatFloatPair.m2constructorimpl(m807getXDnnuFBc(j) / f, m808getYDnnuFBc(j) / f);
    }

    /* JADX INFO: renamed from: dotProduct-ybeJwSQ, reason: not valid java name */
    public static final float m805dotProductybeJwSQ(long j, long j2) {
        return (m808getYDnnuFBc(j2) * m808getYDnnuFBc(j)) + (m807getXDnnuFBc(j2) * m807getXDnnuFBc(j));
    }

    /* JADX INFO: renamed from: getDistance-DnnuFBc, reason: not valid java name */
    public static final float m806getDistanceDnnuFBc(long j) {
        return (float) Math.sqrt((m808getYDnnuFBc(j) * m808getYDnnuFBc(j)) + (m807getXDnnuFBc(j) * m807getXDnnuFBc(j)));
    }

    /* JADX INFO: renamed from: getX-DnnuFBc, reason: not valid java name */
    public static final float m807getXDnnuFBc(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getY-DnnuFBc, reason: not valid java name */
    public static final float m808getYDnnuFBc(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: minus-ybeJwSQ, reason: not valid java name */
    public static final long m809minusybeJwSQ(long j, long j2) {
        return FloatFloatPair.m2constructorimpl(m807getXDnnuFBc(j) - m807getXDnnuFBc(j2), m808getYDnnuFBc(j) - m808getYDnnuFBc(j2));
    }

    /* JADX INFO: renamed from: plus-ybeJwSQ, reason: not valid java name */
    public static final long m810plusybeJwSQ(long j, long j2) {
        return FloatFloatPair.m2constructorimpl(m807getXDnnuFBc(j2) + m807getXDnnuFBc(j), m808getYDnnuFBc(j2) + m808getYDnnuFBc(j));
    }

    /* JADX INFO: renamed from: times-so9K2fw, reason: not valid java name */
    public static final long m811timesso9K2fw(float f, long j) {
        return FloatFloatPair.m2constructorimpl(m807getXDnnuFBc(j) * f, m808getYDnnuFBc(j) * f);
    }
}
