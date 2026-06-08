package androidx.compose.ui.node;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TouchBoundsExpansion {
    public static final Companion Companion = null;
    public static final long None = Companion.pack$ui_release(0, 0, 0, 0);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final int access$unpack(int i, long j) {
            Companion companion = TouchBoundsExpansion.Companion;
            return ((int) (j >> (i * 15))) & 32767;
        }

        public static long pack$ui_release(int i, int i2, int i3, int i4) {
            return (((long) (i2 & 32767)) << 15) | ((long) (i & 32767)) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
        }
    }
}
