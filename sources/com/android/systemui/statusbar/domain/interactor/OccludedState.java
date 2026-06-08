package com.android.systemui.statusbar.domain.interactor;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OccludedState {
    public final boolean occluded;

    public OccludedState(boolean z) {
        this.occluded = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OccludedState) && this.occluded == ((OccludedState) obj).occluded;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Boolean.hashCode(this.occluded) * 31);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("OccludedState(occluded=", ", animate=false)", this.occluded);
    }
}
