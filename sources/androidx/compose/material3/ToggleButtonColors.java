package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleButtonColors {
    public final long checkedContainerColor;
    public final long checkedContentColor;
    public final long containerColor;
    public final long contentColor;
    public final long disabledContainerColor;
    public final long disabledContentColor;

    public ToggleButtonColors(long j, long j2, long j3, long j4, long j5, long j6) {
        this.containerColor = j;
        this.contentColor = j2;
        this.disabledContainerColor = j3;
        this.disabledContentColor = j4;
        this.checkedContainerColor = j5;
        this.checkedContentColor = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ToggleButtonColors)) {
            return false;
        }
        ToggleButtonColors toggleButtonColors = (ToggleButtonColors) obj;
        long j = toggleButtonColors.containerColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.containerColor, j) && ULong.m2651equalsimpl0(this.contentColor, toggleButtonColors.contentColor) && ULong.m2651equalsimpl0(this.disabledContainerColor, toggleButtonColors.disabledContainerColor) && ULong.m2651equalsimpl0(this.disabledContentColor, toggleButtonColors.disabledContentColor) && ULong.m2651equalsimpl0(this.checkedContainerColor, toggleButtonColors.checkedContainerColor) && ULong.m2651equalsimpl0(this.checkedContentColor, toggleButtonColors.checkedContentColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.checkedContentColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.containerColor) * 31, 31, this.contentColor), 31, this.disabledContainerColor), 31, this.disabledContentColor), 31, this.checkedContainerColor);
    }
}
