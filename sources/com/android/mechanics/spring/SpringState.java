package com.android.mechanics.spring;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpringState {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long AtRest = SpringStateKt.SpringState(0.0f, 0.0f);

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m899equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getDisplacement-impl, reason: not valid java name */
    public static final float m900getDisplacementimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getVelocity-impl, reason: not valid java name */
    public static final float m901getVelocityimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }
}
