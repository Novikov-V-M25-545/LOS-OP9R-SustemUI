package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwitchColors {
    public long checkedBorderColor;
    public long checkedIconColor;
    public long checkedThumbColor;
    public long checkedTrackColor;
    public long disabledCheckedBorderColor;
    public long disabledCheckedIconColor;
    public long disabledCheckedThumbColor;
    public long disabledCheckedTrackColor;
    public long disabledUncheckedBorderColor;
    public long disabledUncheckedIconColor;
    public long disabledUncheckedThumbColor;
    public long disabledUncheckedTrackColor;
    public long uncheckedBorderColor;
    public long uncheckedIconColor;
    public long uncheckedThumbColor;
    public long uncheckedTrackColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SwitchColors)) {
            return false;
        }
        long j = this.checkedThumbColor;
        SwitchColors switchColors = (SwitchColors) obj;
        long j2 = switchColors.checkedThumbColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.checkedTrackColor, switchColors.checkedTrackColor) && ULong.m2651equalsimpl0(this.checkedBorderColor, switchColors.checkedBorderColor) && ULong.m2651equalsimpl0(this.checkedIconColor, switchColors.checkedIconColor) && ULong.m2651equalsimpl0(this.uncheckedThumbColor, switchColors.uncheckedThumbColor) && ULong.m2651equalsimpl0(this.uncheckedTrackColor, switchColors.uncheckedTrackColor) && ULong.m2651equalsimpl0(this.uncheckedBorderColor, switchColors.uncheckedBorderColor) && ULong.m2651equalsimpl0(this.uncheckedIconColor, switchColors.uncheckedIconColor) && ULong.m2651equalsimpl0(this.disabledCheckedThumbColor, switchColors.disabledCheckedThumbColor) && ULong.m2651equalsimpl0(this.disabledCheckedTrackColor, switchColors.disabledCheckedTrackColor) && ULong.m2651equalsimpl0(this.disabledCheckedBorderColor, switchColors.disabledCheckedBorderColor) && ULong.m2651equalsimpl0(this.disabledCheckedIconColor, switchColors.disabledCheckedIconColor) && ULong.m2651equalsimpl0(this.disabledUncheckedThumbColor, switchColors.disabledUncheckedThumbColor) && ULong.m2651equalsimpl0(this.disabledUncheckedTrackColor, switchColors.disabledUncheckedTrackColor) && ULong.m2651equalsimpl0(this.disabledUncheckedBorderColor, switchColors.disabledUncheckedBorderColor) && ULong.m2651equalsimpl0(this.disabledUncheckedIconColor, switchColors.disabledUncheckedIconColor);
    }

    public final int hashCode() {
        long j = this.checkedThumbColor;
        int i = Color.$r8$clinit;
        return Long.hashCode(this.disabledUncheckedIconColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.checkedTrackColor), 31, this.checkedBorderColor), 31, this.checkedIconColor), 31, this.uncheckedThumbColor), 31, this.uncheckedTrackColor), 31, this.uncheckedBorderColor), 31, this.uncheckedIconColor), 31, this.disabledCheckedThumbColor), 31, this.disabledCheckedTrackColor), 31, this.disabledCheckedBorderColor), 31, this.disabledCheckedIconColor), 31, this.disabledUncheckedThumbColor), 31, this.disabledUncheckedTrackColor), 31, this.disabledUncheckedBorderColor);
    }
}
