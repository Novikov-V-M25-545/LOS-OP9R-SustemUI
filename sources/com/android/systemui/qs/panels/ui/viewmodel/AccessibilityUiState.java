package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AccessibilityUiState {
    public int accessibilityRole;
    public String clickLabel;
    public String contentDescription;
    public String stateDescription;
    public ToggleableState toggleableState;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityUiState)) {
            return false;
        }
        AccessibilityUiState accessibilityUiState = (AccessibilityUiState) obj;
        return Intrinsics.areEqual(this.contentDescription, accessibilityUiState.contentDescription) && Intrinsics.areEqual(this.stateDescription, accessibilityUiState.stateDescription) && this.accessibilityRole == accessibilityUiState.accessibilityRole && this.toggleableState == accessibilityUiState.toggleableState && Intrinsics.areEqual(this.clickLabel, accessibilityUiState.clickLabel);
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.accessibilityRole, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.contentDescription.hashCode() * 31, this.stateDescription, 31), 31);
        ToggleableState toggleableState = this.toggleableState;
        int iHashCode = (iM + (toggleableState == null ? 0 : toggleableState.hashCode())) * 31;
        String str = this.clickLabel;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.contentDescription;
        String str2 = this.stateDescription;
        String strM644toStringimpl = Role.m644toStringimpl(this.accessibilityRole);
        ToggleableState toggleableState = this.toggleableState;
        String str3 = this.clickLabel;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("AccessibilityUiState(contentDescription=", str, ", stateDescription=", str2, ", accessibilityRole=");
        sbM.append(strM644toStringimpl);
        sbM.append(", toggleableState=");
        sbM.append(toggleableState);
        sbM.append(", clickLabel=");
        return MediaType$$ExternalSyntheticOutline0.m(sbM, str3, ")");
    }
}
