package com.google.android.msdl.data.model;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HapticCompositionPrimitive {
    public final int delayMillis;
    public final int primitiveId;
    public final float scale;

    public HapticCompositionPrimitive(int i, float f, int i2) {
        this.primitiveId = i;
        this.scale = f;
        this.delayMillis = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HapticCompositionPrimitive)) {
            return false;
        }
        HapticCompositionPrimitive hapticCompositionPrimitive = (HapticCompositionPrimitive) obj;
        return this.primitiveId == hapticCompositionPrimitive.primitiveId && Float.compare(this.scale, hapticCompositionPrimitive.scale) == 0 && this.delayMillis == hapticCompositionPrimitive.delayMillis;
    }

    public final int hashCode() {
        return Integer.hashCode(this.delayMillis) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Integer.hashCode(this.primitiveId) * 31, this.scale, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HapticCompositionPrimitive(primitiveId=");
        sb.append(this.primitiveId);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", delayMillis=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.delayMillis, ")");
    }
}
