package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.material3.SnackbarDuration;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SnackbarVisualsWithIcon {
    public final String actionLabel;
    public final SnackbarDuration duration;
    public final int iconRes;
    public final String message;
    public final boolean withDismissAction;

    public SnackbarVisualsWithIcon(String str, int i, int i2, String str2) {
        str2 = (i2 & 4) != 0 ? null : str2;
        SnackbarDuration snackbarDuration = SnackbarDuration.Short;
        this.message = str;
        this.iconRes = i;
        this.actionLabel = str2;
        this.withDismissAction = true;
        this.duration = snackbarDuration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SnackbarVisualsWithIcon)) {
            return false;
        }
        SnackbarVisualsWithIcon snackbarVisualsWithIcon = (SnackbarVisualsWithIcon) obj;
        return Intrinsics.areEqual(this.message, snackbarVisualsWithIcon.message) && this.iconRes == snackbarVisualsWithIcon.iconRes && Intrinsics.areEqual(this.actionLabel, snackbarVisualsWithIcon.actionLabel) && this.withDismissAction == snackbarVisualsWithIcon.withDismissAction && this.duration == snackbarVisualsWithIcon.duration;
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconRes, this.message.hashCode() * 31, 31);
        String str = this.actionLabel;
        return this.duration.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.withDismissAction);
    }

    public final String toString() {
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.iconRes, "SnackbarVisualsWithIcon(message=", this.message, ", iconRes=", ", actionLabel=");
        sbM791m.append(this.actionLabel);
        sbM791m.append(", withDismissAction=");
        sbM791m.append(this.withDismissAction);
        sbM791m.append(", duration=");
        sbM791m.append(this.duration);
        sbM791m.append(")");
        return sbM791m.toString();
    }
}
