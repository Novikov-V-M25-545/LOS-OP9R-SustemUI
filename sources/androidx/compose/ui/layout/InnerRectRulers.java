package androidx.compose.ui.layout;

import java.io.IOException;
import kotlin.text.StringsKt__AppendableKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InnerRectRulers implements RectRulers {
    public HorizontalRuler bottom;
    public VerticalRuler left;
    public VerticalRuler right;
    public RectRulers[] rulers;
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

    public final String toString() throws IOException {
        RectRulers[] rectRulersArr = this.rulers;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "innermostOf(");
        int i = 0;
        for (RectRulers rectRulers : rectRulersArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            StringsKt__AppendableKt.appendElement(sb, rectRulers, null);
        }
        sb.append((CharSequence) ")");
        return sb.toString();
    }
}
