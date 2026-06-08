package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardActions {
    public static final KeyboardActions Default = new KeyboardActions(63, null);
    public final Function1 onSearch;

    public KeyboardActions(int i, Function1 function1) {
        this.onSearch = (i & 16) != 0 ? null : function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KeyboardActions) && this.onSearch == ((KeyboardActions) obj).onSearch;
    }

    public final int hashCode() {
        Function1 function1 = this.onSearch;
        return (function1 != null ? function1.hashCode() : 0) * 31;
    }
}
