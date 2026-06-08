package androidx.window.layout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FoldingFeature$State {
    public static final FoldingFeature$State FLAT;
    public static final FoldingFeature$State HALF_OPENED;
    public static final FoldingFeature$State HORIZONTAL;
    public static final FoldingFeature$State VERTICAL;
    public final /* synthetic */ int $r8$classId;
    public final String description;

    static {
        int i = 1;
        VERTICAL = new FoldingFeature$State("VERTICAL", i);
        HORIZONTAL = new FoldingFeature$State("HORIZONTAL", i);
        int i2 = 0;
        FLAT = new FoldingFeature$State("FLAT", i2);
        HALF_OPENED = new FoldingFeature$State("HALF_OPENED", i2);
    }

    public /* synthetic */ FoldingFeature$State(String str, int i) {
        this.$r8$classId = i;
        this.description = str;
    }

    public final String toString() {
        switch (this.$r8$classId) {
        }
        return this.description;
    }
}
