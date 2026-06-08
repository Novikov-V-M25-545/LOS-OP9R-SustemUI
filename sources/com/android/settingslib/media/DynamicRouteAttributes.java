package com.android.settingslib.media;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DynamicRouteAttributes {
    public boolean deselectable;
    public boolean selectable;
    public boolean selected;
    public boolean transferable;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicRouteAttributes)) {
            return false;
        }
        DynamicRouteAttributes dynamicRouteAttributes = (DynamicRouteAttributes) obj;
        return this.transferable == dynamicRouteAttributes.transferable && this.selected == dynamicRouteAttributes.selected && this.selectable == dynamicRouteAttributes.selectable && this.deselectable == dynamicRouteAttributes.deselectable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.deselectable) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.transferable) * 31, 31, this.selected), 31, this.selectable);
    }

    public final String toString() {
        boolean z = this.transferable;
        boolean z2 = this.selected;
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", deselectable=", ")", BiometricUnlockLogger$$ExternalSyntheticOutline0.m("DynamicRouteAttributes(transferable=", ", selected=", ", selectable=", z, z2), this.selectable, this.deselectable);
    }
}
