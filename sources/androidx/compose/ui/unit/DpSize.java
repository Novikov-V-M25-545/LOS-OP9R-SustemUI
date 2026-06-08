package androidx.compose.ui.unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DpSize {
    public long packedValue;

    /* JADX INFO: renamed from: copy-DwJknco$default, reason: not valid java name */
    public static long m744copyDwJknco$default(float f, float f2, int i, long j) {
        if ((i & 1) != 0) {
            f = m746getWidthD9Ej5fM(j);
        }
        if ((i & 2) != 0) {
            f2 = m745getHeightD9Ej5fM(j);
        }
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m745getHeightD9Ej5fM(long j) {
        return Dp.m739constructorimpl(Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m746getWidthD9Ej5fM(long j) {
        return Dp.m739constructorimpl(Float.intBitsToFloat((int) (j >> 32)));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m747toStringimpl(long j) {
        if (j == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) Dp.m741toStringimpl(m746getWidthD9Ej5fM(j))) + " x " + ((Object) Dp.m741toStringimpl(m745getHeightD9Ej5fM(j)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DpSize) && this.packedValue == ((DpSize) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m747toStringimpl(this.packedValue);
    }
}
