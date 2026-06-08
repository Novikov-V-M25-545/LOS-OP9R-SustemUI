package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import kotlin.ULong;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InteractionsConfig {
    public final long focusOutlineColor;
    public final float focusOutlineCornerRadius;
    public final float focusOutlinePadding;
    public final float focusOutlineStrokeWidth;
    public final float hoverOverlayAlpha;
    public final long hoverOverlayColor;
    public final float hoverPadding;
    public final float pressedOverlayAlpha;
    public final long pressedOverlayColor;
    public final float pressedPadding;
    public final float surfaceCornerRadius;

    public InteractionsConfig(long j, long j2, long j3, float f, float f2, float f3, float f4, float f5, int i) {
        long j4 = (i & 1) != 0 ? Color.Transparent : j;
        float f6 = (i & 2) != 0 ? 0.0f : 0.11f;
        long j5 = (i & 4) != 0 ? Color.Transparent : j2;
        float f7 = (i & 8) == 0 ? 0.15f : 0.0f;
        long j6 = (i & 16) != 0 ? Color.Transparent : j3;
        float fM739constructorimpl = (i & 32) != 0 ? Dp.m739constructorimpl(0) : f;
        float fM739constructorimpl2 = (i & 64) != 0 ? Dp.m739constructorimpl(0) : f2;
        float fM739constructorimpl3 = (i & 128) != 0 ? Dp.m739constructorimpl(0) : f3;
        float fM739constructorimpl4 = (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? Dp.m739constructorimpl(0) : f4;
        float fM739constructorimpl5 = (i & 512) != 0 ? Dp.m739constructorimpl(0) : f5;
        this.hoverOverlayColor = j4;
        this.hoverOverlayAlpha = f6;
        this.pressedOverlayColor = j5;
        this.pressedOverlayAlpha = f7;
        this.focusOutlineColor = j6;
        this.focusOutlineStrokeWidth = fM739constructorimpl;
        this.focusOutlinePadding = fM739constructorimpl2;
        this.surfaceCornerRadius = fM739constructorimpl3;
        this.focusOutlineCornerRadius = fM739constructorimpl4;
        this.hoverPadding = fM739constructorimpl5;
        this.pressedPadding = fM739constructorimpl5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractionsConfig)) {
            return false;
        }
        InteractionsConfig interactionsConfig = (InteractionsConfig) obj;
        long j = interactionsConfig.hoverOverlayColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.hoverOverlayColor, j) && Float.compare(this.hoverOverlayAlpha, interactionsConfig.hoverOverlayAlpha) == 0 && ULong.m2651equalsimpl0(this.pressedOverlayColor, interactionsConfig.pressedOverlayColor) && Float.compare(this.pressedOverlayAlpha, interactionsConfig.pressedOverlayAlpha) == 0 && ULong.m2651equalsimpl0(this.focusOutlineColor, interactionsConfig.focusOutlineColor) && Dp.m740equalsimpl0(this.focusOutlineStrokeWidth, interactionsConfig.focusOutlineStrokeWidth) && Dp.m740equalsimpl0(this.focusOutlinePadding, interactionsConfig.focusOutlinePadding) && Dp.m740equalsimpl0(this.surfaceCornerRadius, interactionsConfig.surfaceCornerRadius) && Dp.m740equalsimpl0(this.focusOutlineCornerRadius, interactionsConfig.focusOutlineCornerRadius) && Dp.m740equalsimpl0(this.hoverPadding, interactionsConfig.hoverPadding) && Dp.m740equalsimpl0(this.pressedPadding, interactionsConfig.pressedPadding);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        int iM = Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Long.hashCode(this.hoverOverlayColor) * 31, this.hoverOverlayAlpha, 31), 31, this.pressedOverlayColor), this.pressedOverlayAlpha, 31), 31, this.focusOutlineColor);
        float f = Dp.Hairline;
        return Float.hashCode(this.pressedPadding) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iM, this.focusOutlineStrokeWidth, 31), this.focusOutlinePadding, 31), this.surfaceCornerRadius, 31), this.focusOutlineCornerRadius, 31), this.hoverPadding, 31);
    }

    public final String toString() {
        String strM442toStringimpl = Color.m442toStringimpl(this.hoverOverlayColor);
        String strM442toStringimpl2 = Color.m442toStringimpl(this.pressedOverlayColor);
        String strM442toStringimpl3 = Color.m442toStringimpl(this.focusOutlineColor);
        String strM741toStringimpl = Dp.m741toStringimpl(this.focusOutlineStrokeWidth);
        String strM741toStringimpl2 = Dp.m741toStringimpl(this.focusOutlinePadding);
        String strM741toStringimpl3 = Dp.m741toStringimpl(this.surfaceCornerRadius);
        String strM741toStringimpl4 = Dp.m741toStringimpl(this.focusOutlineCornerRadius);
        String strM741toStringimpl5 = Dp.m741toStringimpl(this.hoverPadding);
        String strM741toStringimpl6 = Dp.m741toStringimpl(this.pressedPadding);
        StringBuilder sb = new StringBuilder("InteractionsConfig(hoverOverlayColor=");
        sb.append(strM442toStringimpl);
        sb.append(", hoverOverlayAlpha=");
        sb.append(this.hoverOverlayAlpha);
        sb.append(", pressedOverlayColor=");
        sb.append(strM442toStringimpl2);
        sb.append(", pressedOverlayAlpha=");
        sb.append(this.pressedOverlayAlpha);
        sb.append(", focusOutlineColor=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, strM442toStringimpl3, ", focusOutlineStrokeWidth=", strM741toStringimpl, ", focusOutlinePadding=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, strM741toStringimpl2, ", surfaceCornerRadius=", strM741toStringimpl3, ", focusOutlineCornerRadius=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, strM741toStringimpl4, ", hoverPadding=", strM741toStringimpl5, ", pressedPadding=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, strM741toStringimpl6, ")");
    }
}
