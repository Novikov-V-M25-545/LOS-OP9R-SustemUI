package androidx.compose.foundation.contextmenu;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.OverscrollConfiguration$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextMenuColors {
    public long backgroundColor;
    public long disabledIconColor;
    public long disabledTextColor;
    public long iconColor;
    public long textColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ContextMenuColors)) {
            return false;
        }
        long j = this.backgroundColor;
        ContextMenuColors contextMenuColors = (ContextMenuColors) obj;
        long j2 = contextMenuColors.backgroundColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.textColor, contextMenuColors.textColor) && ULong.m2651equalsimpl0(this.iconColor, contextMenuColors.iconColor) && ULong.m2651equalsimpl0(this.disabledTextColor, contextMenuColors.disabledTextColor) && ULong.m2651equalsimpl0(this.disabledIconColor, contextMenuColors.disabledIconColor);
    }

    public final int hashCode() {
        long j = this.backgroundColor;
        int i = Color.$r8$clinit;
        return Long.hashCode(this.disabledIconColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.textColor), 31, this.iconColor), 31, this.disabledTextColor);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.backgroundColor, ", textColor=", sb);
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.textColor, ", iconColor=", sb);
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.iconColor, ", disabledTextColor=", sb);
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.disabledTextColor, ", disabledIconColor=", sb);
        sb.append((Object) Color.m442toStringimpl(this.disabledIconColor));
        sb.append(')');
        return sb.toString();
    }
}
