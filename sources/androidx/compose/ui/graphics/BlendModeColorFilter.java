package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import androidx.compose.foundation.OverscrollConfiguration$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BlendModeColorFilter {
    public int blendMode;
    public long color;
    public final ColorFilter nativeColorFilter;

    public BlendModeColorFilter(ColorFilter colorFilter) {
        this.nativeColorFilter = colorFilter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlendModeColorFilter)) {
            return false;
        }
        long j = this.color;
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) obj;
        long j2 = blendModeColorFilter.color;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && this.blendMode == blendModeColorFilter.blendMode;
    }

    public final int hashCode() {
        long j = this.color;
        int i = Color.$r8$clinit;
        return Integer.hashCode(this.blendMode) + (Long.hashCode(j) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.color, ", blendMode=", sb);
        sb.append((Object) BlendMode.m429toStringimpl(this.blendMode));
        sb.append(')');
        return sb.toString();
    }
}
