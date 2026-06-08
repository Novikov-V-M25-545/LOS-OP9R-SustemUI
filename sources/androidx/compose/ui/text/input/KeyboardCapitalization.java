package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardCapitalization {
    public int value;

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m697toStringimpl(int i) {
        return i == -1 ? "Unspecified" : i == 0 ? "None" : i == 1 ? "Characters" : i == 2 ? "Words" : i == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof KeyboardCapitalization) && this.value == ((KeyboardCapitalization) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m697toStringimpl(this.value);
    }
}
