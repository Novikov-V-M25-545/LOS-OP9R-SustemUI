package androidx.compose.foundation.lazy.grid;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridItemSpan {
    public long packedValue;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GridItemSpan m155boximpl(long j) {
        GridItemSpan gridItemSpan = new GridItemSpan();
        gridItemSpan.packedValue = j;
        VarHandle.storeStoreFence();
        return gridItemSpan;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m156toStringimpl(long j) {
        return "GridItemSpan(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GridItemSpan) && this.packedValue == ((GridItemSpan) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m156toStringimpl(this.packedValue);
    }
}
