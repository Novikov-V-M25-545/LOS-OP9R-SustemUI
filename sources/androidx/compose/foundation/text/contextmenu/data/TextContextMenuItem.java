package androidx.compose.foundation.text.contextmenu.data;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextContextMenuItem extends TextContextMenuComponent {
    public String label;
    public int leadingIcon;
    public Function1 onClick;

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.key);
        sb.append(", label=\"");
        sb.append(this.label);
        sb.append("\", leadingIcon=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.leadingIcon, ')');
    }
}
