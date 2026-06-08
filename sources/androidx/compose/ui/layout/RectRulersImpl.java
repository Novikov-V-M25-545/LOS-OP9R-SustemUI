package androidx.compose.ui.layout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RectRulersImpl implements RectRulers {
    public HorizontalRuler bottom;
    public VerticalRuler left;
    public String name;
    public VerticalRuler right;
    public HorizontalRuler top;

    @Override // androidx.compose.ui.layout.RectRulers
    public final HorizontalRuler getBottom() {
        return this.bottom;
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public final VerticalRuler getLeft() {
        return this.left;
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public final VerticalRuler getRight() {
        return this.right;
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public final HorizontalRuler getTop() {
        return this.top;
    }

    public final String toString() {
        String str = this.name;
        if (str == null) {
            return super.toString();
        }
        return "RectRulers(" + str + ')';
    }
}
