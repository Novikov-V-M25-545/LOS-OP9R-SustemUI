package com.android.mechanics.spec.builder;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.mechanics.spring.SpringParameters;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MaterialSprings {

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final long f12default;
    public final long fast;
    public final long slow;
    public final float stabilityThreshold;

    public MaterialSprings(long j, long j2, long j3, float f) {
        this.f12default = j;
        this.fast = j2;
        this.slow = j3;
        this.stabilityThreshold = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialSprings)) {
            return false;
        }
        MaterialSprings materialSprings = (MaterialSprings) obj;
        return SpringParameters.m896equalsimpl0(this.f12default, materialSprings.f12default) && SpringParameters.m896equalsimpl0(this.fast, materialSprings.fast) && SpringParameters.m896equalsimpl0(this.slow, materialSprings.slow) && Float.compare(this.stabilityThreshold, materialSprings.stabilityThreshold) == 0;
    }

    public final int hashCode() {
        int i = SpringParameters.$r8$clinit;
        return Float.hashCode(this.stabilityThreshold) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.f12default) * 31, 31, this.fast), 31, this.slow);
    }

    public final String toString() {
        String strM898toStringimpl = SpringParameters.m898toStringimpl(this.f12default);
        String strM898toStringimpl2 = SpringParameters.m898toStringimpl(this.fast);
        String strM898toStringimpl3 = SpringParameters.m898toStringimpl(this.slow);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("MaterialSprings(default=", strM898toStringimpl, ", fast=", strM898toStringimpl2, ", slow=");
        sbM.append(strM898toStringimpl3);
        sbM.append(", stabilityThreshold=");
        sbM.append(this.stabilityThreshold);
        sbM.append(")");
        return sbM.toString();
    }
}
