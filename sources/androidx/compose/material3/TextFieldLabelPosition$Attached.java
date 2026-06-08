package androidx.compose.material3;

import androidx.compose.ui.Alignment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldLabelPosition$Attached {
    public final Alignment.Horizontal expandedAlignment;
    public final Alignment.Horizontal minimizedAlignment;

    public TextFieldLabelPosition$Attached() {
        Alignment.Companion companion = Alignment.Companion;
        Alignment.Horizontal start = companion.getStart();
        Alignment.Horizontal start2 = companion.getStart();
        this.minimizedAlignment = start;
        this.expandedAlignment = start2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldLabelPosition$Attached)) {
            return false;
        }
        TextFieldLabelPosition$Attached textFieldLabelPosition$Attached = (TextFieldLabelPosition$Attached) obj;
        return Intrinsics.areEqual(this.minimizedAlignment, textFieldLabelPosition$Attached.minimizedAlignment) && Intrinsics.areEqual(this.expandedAlignment, textFieldLabelPosition$Attached.expandedAlignment);
    }

    public final int hashCode() {
        return this.expandedAlignment.hashCode() + ((this.minimizedAlignment.hashCode() + (Boolean.hashCode(false) * 31)) * 31);
    }

    public final String toString() {
        return "Attached(alwaysMinimize=false, minimizedAlignment=" + this.minimizedAlignment + ", expandedAlignment=" + this.expandedAlignment + ')';
    }
}
