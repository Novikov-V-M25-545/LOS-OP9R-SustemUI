package com.android.systemui.brightness.ui.compose;

import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContainerColors {
    public final long idleColor;
    public final long mirrorColor;

    public ContainerColors(long j, long j2) {
        this.idleColor = j;
        this.mirrorColor = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContainerColors)) {
            return false;
        }
        ContainerColors containerColors = (ContainerColors) obj;
        long j = containerColors.idleColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.idleColor, j) && ULong.m2651equalsimpl0(this.mirrorColor, containerColors.mirrorColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.mirrorColor) + (Long.hashCode(this.idleColor) * 31);
    }

    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("ContainerColors(idleColor=", Color.m442toStringimpl(this.idleColor), ", mirrorColor=", Color.m442toStringimpl(this.mirrorColor), ")");
    }
}
