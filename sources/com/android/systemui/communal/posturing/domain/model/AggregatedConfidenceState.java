package com.android.systemui.communal.posturing.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AggregatedConfidenceState {
    public double avgConfidence;
    public float latestConfidence;
    public List rawWindow;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AggregatedConfidenceState) && Intrinsics.areEqual(this.rawWindow, ((AggregatedConfidenceState) obj).rawWindow);
    }

    public final int hashCode() {
        return this.rawWindow.hashCode();
    }

    public final String toString() {
        return "AggregatedConfidenceState(rawWindow=" + this.rawWindow + ")";
    }
}
