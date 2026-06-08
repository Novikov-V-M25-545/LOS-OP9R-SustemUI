package com.android.wm.shell.windowdecor.common;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DrawableInsets {
    public final int b;
    public final int l;
    public final int r;
    public final int t;

    public DrawableInsets(int i, int i2, int i3, int i4) {
        this.l = i;
        this.t = i2;
        this.r = i3;
        this.b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawableInsets)) {
            return false;
        }
        DrawableInsets drawableInsets = (DrawableInsets) obj;
        return this.l == drawableInsets.l && this.t == drawableInsets.t && this.r == drawableInsets.r && this.b == drawableInsets.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.r, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.t, Integer.hashCode(this.l) * 31, 31), 31);
    }

    public final String toString() {
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.l, this.t, "DrawableInsets(l=", ", t=", ", r="), this.r, ", b=", this.b, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DrawableInsets(int i, int i2, int i3) {
        i = (i2 & 1) != 0 ? 0 : i;
        this(0, i, 0, i);
    }
}
