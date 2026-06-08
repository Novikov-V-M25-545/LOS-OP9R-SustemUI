package com.android.compose.animation.scene;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SharedTargetValue {
    public SceneTransitionLayoutState sourceState;
    public Object value;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedTargetValue)) {
            return false;
        }
        SharedTargetValue sharedTargetValue = (SharedTargetValue) obj;
        return Intrinsics.areEqual(this.sourceState, sharedTargetValue.sourceState) && Intrinsics.areEqual(this.value, sharedTargetValue.value);
    }

    public final int hashCode() {
        int iHashCode = this.sourceState.hashCode() * 31;
        Object obj = this.value;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "SharedTargetValue(sourceState=" + this.sourceState + ", value=" + this.value + ")";
    }
}
