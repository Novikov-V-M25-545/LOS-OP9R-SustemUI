package androidx.compose.ui.unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextUnitType {
    public long type;

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m773equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m774toStringimpl(long j) {
        return m773equalsimpl0(j, 0L) ? "Unspecified" : m773equalsimpl0(j, 4294967296L) ? "Sp" : m773equalsimpl0(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextUnitType) && this.type == ((TextUnitType) obj).type;
    }

    public final int hashCode() {
        return Long.hashCode(this.type);
    }

    public final String toString() {
        return m774toStringimpl(this.type);
    }
}
