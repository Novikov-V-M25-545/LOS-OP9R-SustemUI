package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ColorStyle implements TextForegroundStyle {
    public long value;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorStyle)) {
            return false;
        }
        long j = this.value;
        long j2 = ((ColorStyle) obj).value;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2);
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public final float getAlpha() {
        return Color.m437getAlphaimpl(this.value);
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public final Brush getBrush() {
        return null;
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: getColor-0d7_KjU */
    public final long mo707getColor0d7_KjU() {
        return this.value;
    }

    public final int hashCode() {
        long j = this.value;
        int i = Color.$r8$clinit;
        return Long.hashCode(j);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) Color.m442toStringimpl(this.value)) + ')';
    }
}
