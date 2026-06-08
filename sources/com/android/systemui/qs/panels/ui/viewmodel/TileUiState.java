package com.android.systemui.qs.panels.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileUiState {
    public AccessibilityUiState accessibilityUiState;
    public boolean handlesLongClick;
    public boolean handlesSecondaryClick;
    public String label;
    public String secondaryLabel;
    public Drawable sideDrawable;
    public int state;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileUiState)) {
            return false;
        }
        TileUiState tileUiState = (TileUiState) obj;
        return Intrinsics.areEqual(this.label, tileUiState.label) && Intrinsics.areEqual(this.secondaryLabel, tileUiState.secondaryLabel) && this.state == tileUiState.state && this.handlesLongClick == tileUiState.handlesLongClick && this.handlesSecondaryClick == tileUiState.handlesSecondaryClick && Intrinsics.areEqual(this.sideDrawable, tileUiState.sideDrawable) && Intrinsics.areEqual(this.accessibilityUiState, tileUiState.accessibilityUiState);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.state, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, this.secondaryLabel, 31), 31), 31, this.handlesLongClick), 31, this.handlesSecondaryClick);
        Drawable drawable = this.sideDrawable;
        return this.accessibilityUiState.hashCode() + ((iM + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.label;
        String str2 = this.secondaryLabel;
        int i = this.state;
        boolean z = this.handlesLongClick;
        boolean z2 = this.handlesSecondaryClick;
        Drawable drawable = this.sideDrawable;
        AccessibilityUiState accessibilityUiState = this.accessibilityUiState;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("TileUiState(label=", str, ", secondaryLabel=", str2, ", state=");
        sbM.append(i);
        sbM.append(", handlesLongClick=");
        sbM.append(z);
        sbM.append(", handlesSecondaryClick=");
        sbM.append(z2);
        sbM.append(", sideDrawable=");
        sbM.append(drawable);
        sbM.append(", accessibilityUiState=");
        sbM.append(accessibilityUiState);
        sbM.append(")");
        return sbM.toString();
    }
}
