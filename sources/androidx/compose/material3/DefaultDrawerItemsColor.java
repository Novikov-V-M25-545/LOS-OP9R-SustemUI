package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultDrawerItemsColor {
    public long selectedBadgeColor;
    public long selectedContainerColor;
    public long selectedIconColor;
    public long selectedTextColor;
    public long unselectedBadgeColor;
    public long unselectedContainerColor;
    public long unselectedIconColor;
    public long unselectedTextColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultDrawerItemsColor)) {
            return false;
        }
        long j = this.selectedIconColor;
        DefaultDrawerItemsColor defaultDrawerItemsColor = (DefaultDrawerItemsColor) obj;
        long j2 = defaultDrawerItemsColor.selectedIconColor;
        int i = Color.$r8$clinit;
        if (ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.unselectedIconColor, defaultDrawerItemsColor.unselectedIconColor) && ULong.m2651equalsimpl0(this.selectedTextColor, defaultDrawerItemsColor.selectedTextColor) && ULong.m2651equalsimpl0(this.unselectedTextColor, defaultDrawerItemsColor.unselectedTextColor) && ULong.m2651equalsimpl0(this.selectedContainerColor, defaultDrawerItemsColor.selectedContainerColor) && ULong.m2651equalsimpl0(this.unselectedContainerColor, defaultDrawerItemsColor.unselectedContainerColor) && ULong.m2651equalsimpl0(this.selectedBadgeColor, defaultDrawerItemsColor.selectedBadgeColor)) {
            return ULong.m2651equalsimpl0(this.unselectedBadgeColor, defaultDrawerItemsColor.unselectedBadgeColor);
        }
        return false;
    }

    public final int hashCode() {
        long j = this.selectedIconColor;
        int i = Color.$r8$clinit;
        return Long.hashCode(this.unselectedBadgeColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.unselectedIconColor), 31, this.selectedTextColor), 31, this.unselectedTextColor), 31, this.selectedContainerColor), 31, this.unselectedContainerColor), 31, this.selectedBadgeColor);
    }
}
