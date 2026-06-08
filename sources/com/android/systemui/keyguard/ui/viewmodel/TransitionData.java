package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionData {
    public IntraBlueprintTransition.Config config;
    public long start;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransitionData)) {
            return false;
        }
        TransitionData transitionData = (TransitionData) obj;
        return Intrinsics.areEqual(this.config, transitionData.config) && this.start == transitionData.start;
    }

    public final int hashCode() {
        return Long.hashCode(this.start) + (this.config.hashCode() * 31);
    }

    public final String toString() {
        return "TransitionData(config=" + this.config + ", start=" + this.start + ")";
    }
}
