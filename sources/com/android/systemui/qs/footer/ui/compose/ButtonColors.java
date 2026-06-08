package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ButtonColors {
    public final long background;
    public final long icon;

    public ButtonColors(long j, long j2) {
        this.icon = j;
        this.background = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonColors)) {
            return false;
        }
        ButtonColors buttonColors = (ButtonColors) obj;
        long j = buttonColors.icon;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.icon, j) && ULong.m2651equalsimpl0(this.background, buttonColors.background);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.background) + (Long.hashCode(this.icon) * 31);
    }

    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("ButtonColors(icon=", Color.m442toStringimpl(this.icon), ", background=", Color.m442toStringimpl(this.background), ")");
    }
}
