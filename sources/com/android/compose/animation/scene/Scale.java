package com.android.compose.animation.scene;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Scale {
    public final long pivot;
    public final float scaleX;
    public final float scaleY;
    public static final Scale Default = new Scale(1.0f, 1.0f, 9205357640488583168L);
    public static final Scale Zero = new Scale(0.0f, 0.0f, 0);
    public static final Scale Unspecified = new Scale(Float.MAX_VALUE, Float.MAX_VALUE, 9205357640488583168L);

    public Scale(float f, float f2, long j) {
        this.scaleX = f;
        this.scaleY = f2;
        this.pivot = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scale)) {
            return false;
        }
        Scale scale = (Scale) obj;
        return Float.compare(this.scaleX, scale.scaleX) == 0 && Float.compare(this.scaleY, scale.scaleY) == 0 && Offset.m381equalsimpl0(this.pivot, scale.pivot);
    }

    public final int hashCode() {
        return Long.hashCode(this.pivot) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.scaleX) * 31, this.scaleY, 31);
    }

    public final String toString() {
        return MediaType$$ExternalSyntheticOutline0.m(CubicBezierEasing$$ExternalSyntheticOutline0.m("Scale(scaleX=", this.scaleX, ", scaleY=", this.scaleY, ", pivot="), Offset.m386toStringimpl(this.pivot), ")");
    }
}
