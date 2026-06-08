package androidx.compose.ui.unit;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Dp implements Comparable {
    public static final float Hairline = m739constructorimpl(0.0f);
    public static final float Infinity = m739constructorimpl(Float.POSITIVE_INFINITY);
    public static final float Unspecified = m739constructorimpl(Float.NaN);
    public float value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Dp m738boximpl(float f) {
        Dp dp = new Dp();
        dp.value = f;
        VarHandle.storeStoreFence();
        return dp;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m740equalsimpl0(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m741toStringimpl(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.value, ((Dp) obj).value);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Dp) && Float.compare(this.value, ((Dp) obj).value) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.value);
    }

    public final String toString() {
        return m741toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m739constructorimpl(float f) {
        return f;
    }
}
