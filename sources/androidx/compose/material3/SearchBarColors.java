package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBarColors {
    public long containerColor;
    public long dividerColor;
    public TextFieldColors inputFieldColors;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchBarColors)) {
            return false;
        }
        long j = this.containerColor;
        SearchBarColors searchBarColors = (SearchBarColors) obj;
        long j2 = searchBarColors.containerColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.dividerColor, searchBarColors.dividerColor) && Intrinsics.areEqual(this.inputFieldColors, searchBarColors.inputFieldColors);
    }

    public final int hashCode() {
        long j = this.containerColor;
        int i = Color.$r8$clinit;
        return this.inputFieldColors.hashCode() + Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.dividerColor);
    }
}
