package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorModel {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Cmyk;
    public static final long Lab;
    public static final long Rgb;
    public static final long Xyz;

    static {
        long j = 3;
        long j2 = j << 32;
        Rgb = (((long) 0) & 4294967295L) | j2;
        Xyz = (((long) 1) & 4294967295L) | j2;
        Lab = j2 | (((long) 2) & 4294967295L);
        Cmyk = (j & 4294967295L) | (((long) 4) << 32);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m466equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m467toStringimpl(long j) {
        return m466equalsimpl0(j, Rgb) ? "Rgb" : m466equalsimpl0(j, Xyz) ? "Xyz" : m466equalsimpl0(j, Lab) ? "Lab" : m466equalsimpl0(j, Cmyk) ? "Cmyk" : "Unknown";
    }
}
