package com.android.systemui.volume.ui.compose.slider;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AccessibilityParams {
    public final String contentDescription;
    public final String stateDescription;

    public AccessibilityParams(String str, String str2) {
        this.contentDescription = str;
        this.stateDescription = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityParams)) {
            return false;
        }
        AccessibilityParams accessibilityParams = (AccessibilityParams) obj;
        return Intrinsics.areEqual(this.contentDescription, accessibilityParams.contentDescription) && Intrinsics.areEqual(this.stateDescription, accessibilityParams.stateDescription);
    }

    public final int hashCode() {
        int iHashCode = this.contentDescription.hashCode() * 31;
        String str = this.stateDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("AccessibilityParams(contentDescription=", this.contentDescription, ", stateDescription=", this.stateDescription, ")");
    }
}
