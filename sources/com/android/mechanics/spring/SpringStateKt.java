package com.android.mechanics.spring;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpringStateKt {
    public static final long SpringState(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = SpringState.$r8$clinit;
        return jFloatToRawIntBits;
    }

    /* JADX INFO: renamed from: calculateUpdatedState-HmwrNDQ, reason: not valid java name */
    public static final long m902calculateUpdatedStateHmwrNDQ(long j, long j2, long j3) {
        double dSin;
        double dCos;
        if ((SpringParameters.m897getStiffnessimpl(j3) >= 100000.0f && Float.intBitsToFloat((int) (j3 & 4294967295L)) == 1.0f) || SpringState.m899equalsimpl0(j, SpringState.AtRest)) {
            return SpringState.AtRest;
        }
        double dSqrt = Math.sqrt(SpringParameters.m897getStiffnessimpl(j3));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float fM900getDisplacementimpl = SpringState.m900getDisplacementimpl(j);
        float fM901getVelocityimpl = SpringState.m901getVelocityimpl(j);
        double d = j2 / 1.0E9d;
        double d2 = fIntBitsToFloat;
        double d3 = d2 * d2;
        double d4 = ((double) (-fIntBitsToFloat)) * dSqrt;
        if (fIntBitsToFloat > 1.0f) {
            double dSqrt2 = Math.sqrt(d3 - ((double) 1)) * dSqrt;
            double d5 = d4 + dSqrt2;
            double d6 = d4 - dSqrt2;
            double d7 = fM900getDisplacementimpl;
            double d8 = ((d6 * d7) - ((double) fM901getVelocityimpl)) / (d6 - d5);
            double d9 = d7 - d8;
            double d10 = d6 * d;
            double d11 = d * d5;
            dSin = (Math.exp(d11) * d8) + (Math.exp(d10) * d9);
            dCos = (Math.exp(d11) * d8 * d5) + (Math.exp(d10) * d9 * d6);
        } else if (fIntBitsToFloat == 1.0f) {
            double d12 = fM900getDisplacementimpl;
            double d13 = (dSqrt * d12) + ((double) fM901getVelocityimpl);
            double d14 = -dSqrt;
            double d15 = d14 * d;
            double d16 = (d * d13) + d12;
            dSin = Math.exp(d15) * d16;
            dCos = (Math.exp(d15) * d16 * d14) + (Math.exp(d15) * d13);
        } else {
            double d17 = 1;
            double dSqrt3 = Math.sqrt(d17 - d3) * dSqrt;
            double d18 = fM900getDisplacementimpl;
            double d19 = (((-d4) * d18) + ((double) fM901getVelocityimpl)) * (d17 / dSqrt3);
            double d20 = dSqrt3 * d;
            double d21 = d * d4;
            dSin = ((Math.sin(d20) * d19) + (Math.cos(d20) * d18)) * Math.exp(d21);
            dCos = (((Math.cos(d20) * dSqrt3 * d19) + (Math.sin(d20) * (-dSqrt3) * d18)) * Math.exp(d21)) + (d4 * dSin);
        }
        return SpringState((float) dSin, (float) dCos);
    }
}
