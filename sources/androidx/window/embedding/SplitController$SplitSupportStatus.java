package androidx.window.embedding;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SplitController$SplitSupportStatus {
    public final int rawValue;
    public static final SplitController$SplitSupportStatus SPLIT_AVAILABLE = new SplitController$SplitSupportStatus(0);
    public static final SplitController$SplitSupportStatus SPLIT_UNAVAILABLE = new SplitController$SplitSupportStatus(1);
    public static final SplitController$SplitSupportStatus SPLIT_ERROR_PROPERTY_NOT_DECLARED = new SplitController$SplitSupportStatus(2);

    public SplitController$SplitSupportStatus(int i) {
        this.rawValue = i;
    }

    public final String toString() {
        int i = this.rawValue;
        return i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "SplitSupportStatus: ERROR_SPLIT_PROPERTY_NOT_DECLARED" : "SplitSupportStatus: UNAVAILABLE" : "SplitSupportStatus: AVAILABLE";
    }
}
