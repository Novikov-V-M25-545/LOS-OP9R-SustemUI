package androidx.compose.ui.platform;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AccessibilityIterators$AbstractTextSegmentIterator {
    public final int[] segment = new int[2];
    public String text;

    public abstract int[] following(int i);

    public final int[] getRange(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = this.segment;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public abstract int[] preceding(int i);
}
