package androidx.compose.foundation;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BorderStroke {
    public SolidColor brush;
    public float width;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderStroke)) {
            return false;
        }
        BorderStroke borderStroke = (BorderStroke) obj;
        return Dp.m740equalsimpl0(this.width, borderStroke.width) && this.brush.equals(borderStroke.brush);
    }

    public final int hashCode() {
        float f = this.width;
        float f2 = Dp.Hairline;
        return this.brush.hashCode() + (Float.hashCode(f) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) Dp.m741toStringimpl(this.width)) + ", brush=" + this.brush + ')';
    }
}
