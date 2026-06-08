package androidx.compose.foundation.layout;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FixedDpInsets implements WindowInsets {
    public float bottomDp;
    public float leftDp;
    public float rightDp;
    public float topDp;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FixedDpInsets)) {
            return false;
        }
        FixedDpInsets fixedDpInsets = (FixedDpInsets) obj;
        return Dp.m740equalsimpl0(this.leftDp, fixedDpInsets.leftDp) && Dp.m740equalsimpl0(this.topDp, fixedDpInsets.topDp) && Dp.m740equalsimpl0(this.rightDp, fixedDpInsets.rightDp) && Dp.m740equalsimpl0(this.bottomDp, fixedDpInsets.bottomDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getBottom(Density density) {
        return density.mo52roundToPx0680j_4(this.bottomDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getLeft(Density density, LayoutDirection layoutDirection) {
        return density.mo52roundToPx0680j_4(this.leftDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getRight(Density density, LayoutDirection layoutDirection) {
        return density.mo52roundToPx0680j_4(this.rightDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getTop(Density density) {
        return density.mo52roundToPx0680j_4(this.topDp);
    }

    public final int hashCode() {
        float f = this.leftDp;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.bottomDp) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(f) * 31, this.topDp, 31), this.rightDp, 31);
    }

    public final String toString() {
        return "Insets(left=" + ((Object) Dp.m741toStringimpl(this.leftDp)) + ", top=" + ((Object) Dp.m741toStringimpl(this.topDp)) + ", right=" + ((Object) Dp.m741toStringimpl(this.rightDp)) + ", bottom=" + ((Object) Dp.m741toStringimpl(this.bottomDp)) + ')';
    }
}
