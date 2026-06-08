package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RippleConfiguration {
    public long color;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleConfiguration)) {
            return false;
        }
        long j = this.color;
        long j2 = ((RippleConfiguration) obj).color;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2);
    }

    public final int hashCode() {
        long j = this.color;
        int i = Color.$r8$clinit;
        return Long.hashCode(j) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) Color.m442toStringimpl(this.color)) + ", rippleAlpha=null)";
    }
}
