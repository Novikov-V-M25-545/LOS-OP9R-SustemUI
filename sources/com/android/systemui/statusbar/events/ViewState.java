package com.android.systemui.statusbar.events;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewState {
    public final String contentDescription;
    public final PrivacyDotCorner corner;
    public final View designatedCorner;
    public final boolean dotDuplicatedByAvControlsChip;
    public final Rect landscapeRect;
    public final boolean layoutRtl;
    public final int paddingTop;
    public final Rect portraitRect;
    public final boolean qsExpanded;
    public final int rotation;
    public final Rect seascapeRect;
    public final boolean shadeExpanded;
    public final boolean systemPrivacyEventIsActive;
    public final boolean systemPrivacyEventLocationOnlyIsActive;
    public final Rect upsideDownRect;
    public final boolean viewInitialized;

    public ViewState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Rect rect, Rect rect2, Rect rect3, Rect rect4, boolean z7, int i, int i2, PrivacyDotCorner privacyDotCorner, View view, String str) {
        this.viewInitialized = z;
        this.systemPrivacyEventIsActive = z2;
        this.systemPrivacyEventLocationOnlyIsActive = z3;
        this.shadeExpanded = z4;
        this.qsExpanded = z5;
        this.dotDuplicatedByAvControlsChip = z6;
        this.portraitRect = rect;
        this.landscapeRect = rect2;
        this.upsideDownRect = rect3;
        this.seascapeRect = rect4;
        this.layoutRtl = z7;
        this.rotation = i;
        this.paddingTop = i2;
        this.corner = privacyDotCorner;
        this.designatedCorner = view;
        this.contentDescription = str;
    }

    public static ViewState copy$default(ViewState viewState, boolean z, boolean z2, boolean z3, boolean z4, Rect rect, Rect rect2, Rect rect3, Rect rect4, boolean z5, int i, int i2, PrivacyDotCorner privacyDotCorner, View view, String str, int i3) {
        boolean z6 = (i3 & 1) != 0 ? viewState.viewInitialized : true;
        boolean z7 = (i3 & 2) != 0 ? viewState.systemPrivacyEventIsActive : z;
        boolean z8 = (i3 & 4) != 0 ? viewState.systemPrivacyEventLocationOnlyIsActive : false;
        boolean z9 = (i3 & 8) != 0 ? viewState.shadeExpanded : z2;
        boolean z10 = (i3 & 16) != 0 ? viewState.qsExpanded : z3;
        boolean z11 = (i3 & 32) != 0 ? viewState.dotDuplicatedByAvControlsChip : z4;
        Rect rect5 = (i3 & 64) != 0 ? viewState.portraitRect : rect;
        Rect rect6 = (i3 & 128) != 0 ? viewState.landscapeRect : rect2;
        Rect rect7 = (i3 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? viewState.upsideDownRect : rect3;
        Rect rect8 = (i3 & 512) != 0 ? viewState.seascapeRect : rect4;
        boolean z12 = (i3 & LineageHardwareManager.FEATURE_VIBRATOR) != 0 ? viewState.layoutRtl : z5;
        int i4 = (i3 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? viewState.rotation : i;
        int i5 = (i3 & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? viewState.paddingTop : i2;
        PrivacyDotCorner privacyDotCorner2 = (i3 & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? viewState.corner : privacyDotCorner;
        View view2 = (i3 & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0 ? viewState.designatedCorner : view;
        String str2 = (i3 & 32768) != 0 ? viewState.contentDescription : str;
        viewState.getClass();
        return new ViewState(z6, z7, z8, z9, z10, z11, rect5, rect6, rect7, rect8, z12, i4, i5, privacyDotCorner2, view2, str2);
    }

    public final Rect contentRectForRotation(int i) {
        if (i == 0) {
            Rect rect = this.portraitRect;
            rect.getClass();
            return rect;
        }
        if (i == 1) {
            Rect rect2 = this.landscapeRect;
            rect2.getClass();
            return rect2;
        }
        if (i == 2) {
            Rect rect3 = this.upsideDownRect;
            rect3.getClass();
            return rect3;
        }
        if (i != 3) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "not a rotation (", ")"));
        }
        Rect rect4 = this.seascapeRect;
        rect4.getClass();
        return rect4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewState)) {
            return false;
        }
        ViewState viewState = (ViewState) obj;
        return this.viewInitialized == viewState.viewInitialized && this.systemPrivacyEventIsActive == viewState.systemPrivacyEventIsActive && this.systemPrivacyEventLocationOnlyIsActive == viewState.systemPrivacyEventLocationOnlyIsActive && this.shadeExpanded == viewState.shadeExpanded && this.qsExpanded == viewState.qsExpanded && this.dotDuplicatedByAvControlsChip == viewState.dotDuplicatedByAvControlsChip && Intrinsics.areEqual(this.portraitRect, viewState.portraitRect) && Intrinsics.areEqual(this.landscapeRect, viewState.landscapeRect) && Intrinsics.areEqual(this.upsideDownRect, viewState.upsideDownRect) && Intrinsics.areEqual(this.seascapeRect, viewState.seascapeRect) && this.layoutRtl == viewState.layoutRtl && this.rotation == viewState.rotation && this.paddingTop == viewState.paddingTop && this.corner == viewState.corner && Intrinsics.areEqual(this.designatedCorner, viewState.designatedCorner) && Intrinsics.areEqual(this.contentDescription, viewState.contentDescription);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.viewInitialized) * 31, 31, this.systemPrivacyEventIsActive), 31, this.systemPrivacyEventLocationOnlyIsActive), 31, this.shadeExpanded), 31, this.qsExpanded), 31, this.dotDuplicatedByAvControlsChip);
        Rect rect = this.portraitRect;
        int iHashCode = (iM + (rect == null ? 0 : rect.hashCode())) * 31;
        Rect rect2 = this.landscapeRect;
        int iHashCode2 = (iHashCode + (rect2 == null ? 0 : rect2.hashCode())) * 31;
        Rect rect3 = this.upsideDownRect;
        int iHashCode3 = (iHashCode2 + (rect3 == null ? 0 : rect3.hashCode())) * 31;
        Rect rect4 = this.seascapeRect;
        int iM2 = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.paddingTop, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rotation, TransitionData$$ExternalSyntheticOutline0.m((iHashCode3 + (rect4 == null ? 0 : rect4.hashCode())) * 31, 31, this.layoutRtl), 31), 31);
        PrivacyDotCorner privacyDotCorner = this.corner;
        int iHashCode4 = (iM2 + (privacyDotCorner == null ? 0 : privacyDotCorner.hashCode())) * 31;
        View view = this.designatedCorner;
        int iHashCode5 = (iHashCode4 + (view == null ? 0 : view.hashCode())) * 31;
        String str = this.contentDescription;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final boolean shouldShowDot() {
        return (!this.systemPrivacyEventIsActive || this.shadeExpanded || this.qsExpanded || this.dotDuplicatedByAvControlsChip) ? false : true;
    }

    public final String toString() {
        Rect rect = this.portraitRect;
        Rect rect2 = this.landscapeRect;
        Rect rect3 = this.upsideDownRect;
        Rect rect4 = this.seascapeRect;
        View view = this.designatedCorner;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("ViewState(viewInitialized=", ", systemPrivacyEventIsActive=", ", systemPrivacyEventLocationOnlyIsActive=", this.viewInitialized, this.systemPrivacyEventIsActive);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", shadeExpanded=", ", qsExpanded=", sbM, this.systemPrivacyEventLocationOnlyIsActive, this.shadeExpanded);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", dotDuplicatedByAvControlsChip=", ", portraitRect=", sbM, this.qsExpanded, this.dotDuplicatedByAvControlsChip);
        sbM.append(rect);
        sbM.append(", landscapeRect=");
        sbM.append(rect2);
        sbM.append(", upsideDownRect=");
        sbM.append(rect3);
        sbM.append(", seascapeRect=");
        sbM.append(rect4);
        sbM.append(", layoutRtl=");
        sbM.append(this.layoutRtl);
        sbM.append(", rotation=");
        sbM.append(this.rotation);
        sbM.append(", paddingTop=");
        sbM.append(this.paddingTop);
        sbM.append(", corner=");
        sbM.append(this.corner);
        sbM.append(", designatedCorner=");
        sbM.append(view);
        sbM.append(", contentDescription=");
        sbM.append(this.contentDescription);
        sbM.append(")");
        return sbM.toString();
    }
}
