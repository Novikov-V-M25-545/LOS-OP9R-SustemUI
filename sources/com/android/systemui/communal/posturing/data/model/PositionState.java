package com.android.systemui.communal.posturing.data.model;

import com.android.systemui.communal.posturing.shared.model.ConfidenceLevel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PositionState {
    public ConfidenceLevel orientation;
    public ConfidenceLevel stationary;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PositionState)) {
            return false;
        }
        PositionState positionState = (PositionState) obj;
        return Intrinsics.areEqual(this.stationary, positionState.stationary) && Intrinsics.areEqual(this.orientation, positionState.orientation);
    }

    public final int hashCode() {
        return this.orientation.hashCode() + (this.stationary.hashCode() * 31);
    }

    public final String toString() {
        return "PositionState(stationary=" + this.stationary + ", orientation=" + this.orientation + ")";
    }
}
