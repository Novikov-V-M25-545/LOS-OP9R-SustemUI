package androidx.compose.ui.unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DpOffset {
    public long packedValue;

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m743toStringimpl(long j) {
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) Dp.m741toStringimpl(Dp.m739constructorimpl(Float.intBitsToFloat((int) (j >> 32))))) + ", " + ((Object) Dp.m741toStringimpl(Dp.m739constructorimpl(Float.intBitsToFloat((int) (j & 4294967295L))))) + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DpOffset) && this.packedValue == ((DpOffset) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m743toStringimpl(this.packedValue);
    }
}
