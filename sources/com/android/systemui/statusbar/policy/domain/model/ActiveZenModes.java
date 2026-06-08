package com.android.systemui.statusbar.policy.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveZenModes {
    public int count;
    public ZenModeInfo main;
    public List names;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveZenModes)) {
            return false;
        }
        ActiveZenModes activeZenModes = (ActiveZenModes) obj;
        return Intrinsics.areEqual(this.names, activeZenModes.names) && Intrinsics.areEqual(this.main, activeZenModes.main);
    }

    public final int hashCode() {
        int iHashCode = this.names.hashCode() * 31;
        ZenModeInfo zenModeInfo = this.main;
        return iHashCode + (zenModeInfo == null ? 0 : zenModeInfo.hashCode());
    }

    public final String toString() {
        return "ActiveZenModes(names=" + this.names + ", main=" + this.main + ")";
    }
}
