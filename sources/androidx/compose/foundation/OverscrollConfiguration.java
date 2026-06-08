package androidx.compose.foundation;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OverscrollConfiguration {
    public PaddingValuesImpl drawPadding;
    public long glowColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!OverscrollConfiguration.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) obj;
        long j = this.glowColor;
        long j2 = overscrollConfiguration.glowColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && this.drawPadding.equals(overscrollConfiguration.drawPadding);
    }

    public final int hashCode() {
        long j = this.glowColor;
        int i = Color.$r8$clinit;
        return this.drawPadding.hashCode() + (Long.hashCode(j) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.glowColor, ", drawPadding=", sb);
        sb.append(this.drawPadding);
        sb.append(')');
        return sb.toString();
    }
}
