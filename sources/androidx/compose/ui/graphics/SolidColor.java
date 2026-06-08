package androidx.compose.ui.graphics;

import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SolidColor extends Brush {
    public final long value;

    public SolidColor(long j) {
        this.value = j;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo430applyToPq9zytI(float f, long j, AndroidPaint androidPaint) {
        androidPaint.setAlpha(1.0f);
        long jColor = this.value;
        if (f != 1.0f) {
            jColor = ColorKt.Color(Color.m441getRedimpl(jColor), Color.m440getGreenimpl(jColor), Color.m438getBlueimpl(jColor), Color.m437getAlphaimpl(jColor) * f, Color.m439getColorSpaceimpl(jColor));
        }
        androidPaint.m420setColor8_81llA(jColor);
        if (androidPaint.internalShader != null) {
            androidPaint.setShader(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SolidColor)) {
            return false;
        }
        long j = ((SolidColor) obj).value;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.value, j);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) Color.m442toStringimpl(this.value)) + ')';
    }
}
