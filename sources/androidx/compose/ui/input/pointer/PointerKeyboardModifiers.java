package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerKeyboardModifiers {
    public int packedValue;

    public final boolean equals(Object obj) {
        return (obj instanceof PointerKeyboardModifiers) && this.packedValue == ((PointerKeyboardModifiers) obj).packedValue;
    }

    public final int hashCode() {
        return Integer.hashCode(this.packedValue);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.packedValue + ')';
    }
}
