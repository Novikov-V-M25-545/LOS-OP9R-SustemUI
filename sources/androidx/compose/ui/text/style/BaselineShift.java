package androidx.compose.ui.text.style;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BaselineShift {
    public float multiplier;

    public final boolean equals(Object obj) {
        return (obj instanceof BaselineShift) && Float.compare(this.multiplier, ((BaselineShift) obj).multiplier) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.multiplier);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.multiplier + ')';
    }
}
