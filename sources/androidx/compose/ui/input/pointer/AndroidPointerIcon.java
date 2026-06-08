package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidPointerIcon implements PointerIcon {
    public android.view.PointerIcon pointerIcon;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (AndroidPointerIcon.class.equals(obj != null ? obj.getClass() : null)) {
            return Intrinsics.areEqual(this.pointerIcon, ((AndroidPointerIcon) obj).pointerIcon);
        }
        return false;
    }

    public final int hashCode() {
        return this.pointerIcon.hashCode();
    }

    public final String toString() {
        return "AndroidPointerIcon(pointerIcon=" + this.pointerIcon + ')';
    }
}
