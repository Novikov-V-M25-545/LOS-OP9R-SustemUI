package com.android.systemui.lowlight.shared.model;

import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightActionEntry {
    public final Provider action;
    public final LowLightDisplayBehavior behavior;

    public LowLightActionEntry(LowLightDisplayBehavior lowLightDisplayBehavior, Provider provider) {
        this.behavior = lowLightDisplayBehavior;
        this.action = provider;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LowLightActionEntry)) {
            return false;
        }
        LowLightActionEntry lowLightActionEntry = (LowLightActionEntry) obj;
        return this.behavior == lowLightActionEntry.behavior && Intrinsics.areEqual(this.action, lowLightActionEntry.action);
    }

    public final int hashCode() {
        return this.action.hashCode() + (this.behavior.hashCode() * 31);
    }

    public final String toString() {
        return "LowLightActionEntry(behavior=" + this.behavior + ", action=" + this.action + ")";
    }
}
