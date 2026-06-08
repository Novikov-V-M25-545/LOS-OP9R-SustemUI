package com.android.mechanics.spring;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpringParametersKt {
    public static final long SpringParameters(float f, float f2) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Spring damping constant must be positive.");
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = SpringParameters.$r8$clinit;
        return jFloatToRawIntBits;
    }
}
