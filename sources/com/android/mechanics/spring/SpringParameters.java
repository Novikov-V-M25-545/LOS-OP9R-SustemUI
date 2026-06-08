package com.android.mechanics.spring;

import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpringParameters {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Snap = SpringParametersKt.SpringParameters(100000.0f, 1.0f);
    public long packedValue;

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m896equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getStiffness-impl, reason: not valid java name */
    public static final float m897getStiffnessimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m898toStringimpl(long j) {
        return AppCompatTextHelper$$ExternalSyntheticOutline0.m("MechanicsSpringSpec(stiffness=", m897getStiffnessimpl(j), ", dampingRatio=", Float.intBitsToFloat((int) (j & 4294967295L)), ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SpringParameters) && this.packedValue == ((SpringParameters) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m898toStringimpl(this.packedValue);
    }
}
