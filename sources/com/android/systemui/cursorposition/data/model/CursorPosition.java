package com.android.systemui.cursorposition.data.model;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CursorPosition {
    public int displayId;
    public float x;
    public float y;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CursorPosition)) {
            return false;
        }
        CursorPosition cursorPosition = (CursorPosition) obj;
        return Float.compare(this.x, cursorPosition.x) == 0 && Float.compare(this.y, cursorPosition.y) == 0 && this.displayId == cursorPosition.displayId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.displayId) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.x) * 31, this.y, 31);
    }

    public final String toString() {
        float f = this.x;
        float f2 = this.y;
        return FixedIntInsets$$ExternalSyntheticOutline0.m(CubicBezierEasing$$ExternalSyntheticOutline0.m("CursorPosition(x=", f, ", y=", f2, ", displayId="), this.displayId, ")");
    }
}
