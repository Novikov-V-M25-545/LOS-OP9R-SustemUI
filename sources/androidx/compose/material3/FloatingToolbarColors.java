package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FloatingToolbarColors {
    public final long fabContainerColor;
    public final long fabContentColor;
    public final long toolbarContainerColor;
    public final long toolbarContentColor;

    public FloatingToolbarColors(long j, long j2, long j3, long j4) {
        this.toolbarContainerColor = j;
        this.toolbarContentColor = j2;
        this.fabContainerColor = j3;
        this.fabContentColor = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof FloatingToolbarColors)) {
            return false;
        }
        FloatingToolbarColors floatingToolbarColors = (FloatingToolbarColors) obj;
        long j = floatingToolbarColors.toolbarContainerColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.toolbarContainerColor, j) && ULong.m2651equalsimpl0(this.toolbarContentColor, floatingToolbarColors.toolbarContentColor) && ULong.m2651equalsimpl0(this.fabContainerColor, floatingToolbarColors.fabContainerColor) && ULong.m2651equalsimpl0(this.fabContentColor, floatingToolbarColors.fabContentColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.fabContentColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.toolbarContainerColor) * 31, 31, this.toolbarContentColor), 31, this.fabContainerColor);
    }
}
