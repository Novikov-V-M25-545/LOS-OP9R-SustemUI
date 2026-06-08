package androidx.compose.foundation.text.contextmenu.data;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessTextKey {
    public int id;

    public final boolean equals(Object obj) {
        return (obj instanceof ProcessTextKey) && this.id == ((ProcessTextKey) obj).id;
    }

    public final int hashCode() {
        return this.id;
    }
}
