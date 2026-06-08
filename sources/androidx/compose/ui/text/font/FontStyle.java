package androidx.compose.ui.text.font;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontStyle {
    public int value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FontStyle m690boximpl(int i) {
        FontStyle fontStyle = new FontStyle();
        fontStyle.value = i;
        VarHandle.storeStoreFence();
        return fontStyle;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FontStyle) && this.value == ((FontStyle) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid";
    }
}
