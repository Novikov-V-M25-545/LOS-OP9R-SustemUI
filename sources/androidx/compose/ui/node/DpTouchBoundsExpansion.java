package androidx.compose.ui.node;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DpTouchBoundsExpansion {
    public float bottom;
    public float end;
    public float start;
    public float top;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpTouchBoundsExpansion)) {
            return false;
        }
        DpTouchBoundsExpansion dpTouchBoundsExpansion = (DpTouchBoundsExpansion) obj;
        return Dp.m740equalsimpl0(this.start, dpTouchBoundsExpansion.start) && Dp.m740equalsimpl0(this.top, dpTouchBoundsExpansion.top) && Dp.m740equalsimpl0(this.end, dpTouchBoundsExpansion.end) && Dp.m740equalsimpl0(this.bottom, dpTouchBoundsExpansion.bottom);
    }

    public final int hashCode() {
        float f = this.start;
        float f2 = Dp.Hairline;
        return Boolean.hashCode(true) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(f) * 31, this.top, 31), this.end, 31), this.bottom, 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) Dp.m741toStringimpl(this.start)) + ", top=" + ((Object) Dp.m741toStringimpl(this.top)) + ", end=" + ((Object) Dp.m741toStringimpl(this.end)) + ", bottom=" + ((Object) Dp.m741toStringimpl(this.bottom)) + ", isLayoutDirectionAware=true)";
    }
}
