package androidx.compose.foundation.shape;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DpCornerSize implements CornerSize {
    public float size;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DpCornerSize) && Dp.m740equalsimpl0(this.size, ((DpCornerSize) obj).size);
    }

    public final int hashCode() {
        float f = this.size;
        float f2 = Dp.Hairline;
        return Float.hashCode(f);
    }

    @Override // androidx.compose.foundation.shape.CornerSize
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public final float mo179toPxTmRCtEA(long j, Density density) {
        return density.mo58toPx0680j_4(this.size);
    }

    public final String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(new StringBuilder("CornerSize(size = "), this.size, ".dp)");
    }
}
