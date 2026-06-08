package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PathSpec {
    public final AndroidPath path;
    public final float viewportHeight;
    public final float viewportWidth;

    public PathSpec(float f, float f2, AndroidPath androidPath) {
        this.path = androidPath;
        this.viewportWidth = f;
        this.viewportHeight = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSpec)) {
            return false;
        }
        PathSpec pathSpec = (PathSpec) obj;
        return this.path.equals(pathSpec.path) && Dp.m740equalsimpl0(this.viewportWidth, pathSpec.viewportWidth) && Dp.m740equalsimpl0(this.viewportHeight, pathSpec.viewportHeight);
    }

    public final int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        float f = Dp.Hairline;
        return Float.hashCode(this.viewportHeight) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, this.viewportWidth, 31);
    }

    public final String toString() {
        String strM741toStringimpl = Dp.m741toStringimpl(this.viewportWidth);
        String strM741toStringimpl2 = Dp.m741toStringimpl(this.viewportHeight);
        StringBuilder sb = new StringBuilder("PathSpec(path=");
        sb.append(this.path);
        sb.append(", viewportWidth=");
        sb.append(strM741toStringimpl);
        sb.append(", viewportHeight=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, strM741toStringimpl2, ")");
    }
}
