package com.android.systemui.statusbar.phone.domain.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DarkState {
    public Collection areas;
    public float darkIntensity;
    public int tint;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DarkState)) {
            return false;
        }
        DarkState darkState = (DarkState) obj;
        return Intrinsics.areEqual(this.areas, darkState.areas) && this.tint == darkState.tint && Float.compare(this.darkIntensity, darkState.darkIntensity) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.darkIntensity) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.tint, this.areas.hashCode() * 31, 31);
    }

    public final String toString() {
        Collection collection = this.areas;
        int i = this.tint;
        float f = this.darkIntensity;
        StringBuilder sb = new StringBuilder("DarkState(areas=");
        sb.append(collection);
        sb.append(", tint=");
        sb.append(i);
        sb.append(", darkIntensity=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(sb, f, ")");
    }
}
