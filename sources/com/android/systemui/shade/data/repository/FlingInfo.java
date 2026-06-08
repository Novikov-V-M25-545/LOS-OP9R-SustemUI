package com.android.systemui.shade.data.repository;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlingInfo {
    public boolean expand;
    public UUID id;
    public float velocity;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlingInfo)) {
            return false;
        }
        FlingInfo flingInfo = (FlingInfo) obj;
        return this.expand == flingInfo.expand && Float.compare(this.velocity, flingInfo.velocity) == 0 && Intrinsics.areEqual(this.id, flingInfo.id);
    }

    public final int hashCode() {
        return this.id.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.expand) * 31, this.velocity, 31);
    }

    public final String toString() {
        return "FlingInfo(expand=" + this.expand + ", velocity=" + this.velocity + ", id=" + this.id + ")";
    }
}
