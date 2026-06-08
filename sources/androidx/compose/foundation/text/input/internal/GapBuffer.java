package androidx.compose.foundation.text.input.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GapBuffer {
    public char[] buffer;
    public int capacity;
    public int gapEnd;
    public int gapStart;

    public final int gapLength() {
        return this.gapEnd - this.gapStart;
    }

    public final String toString() {
        return "";
    }
}
