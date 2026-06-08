package com.android.compose;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformSliderColors {
    public long disabledIconColor;
    public long disabledIndicatorColor;
    public long disabledLabelColor;
    public long disabledTrackColor;
    public long iconColor;
    public long indicatorColor;
    public long labelColorOnIndicator;
    public long labelColorOnTrack;
    public long trackColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformSliderColors)) {
            return false;
        }
        PlatformSliderColors platformSliderColors = (PlatformSliderColors) obj;
        long j = this.trackColor;
        long j2 = platformSliderColors.trackColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.indicatorColor, platformSliderColors.indicatorColor) && ULong.m2651equalsimpl0(this.iconColor, platformSliderColors.iconColor) && ULong.m2651equalsimpl0(this.labelColorOnIndicator, platformSliderColors.labelColorOnIndicator) && ULong.m2651equalsimpl0(this.labelColorOnTrack, platformSliderColors.labelColorOnTrack) && ULong.m2651equalsimpl0(this.disabledTrackColor, platformSliderColors.disabledTrackColor) && ULong.m2651equalsimpl0(this.disabledIndicatorColor, platformSliderColors.disabledIndicatorColor) && ULong.m2651equalsimpl0(this.disabledIconColor, platformSliderColors.disabledIconColor) && ULong.m2651equalsimpl0(this.disabledLabelColor, platformSliderColors.disabledLabelColor);
    }

    public final int hashCode() {
        long j = this.trackColor;
        int i = Color.$r8$clinit;
        return Long.hashCode(this.disabledLabelColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.indicatorColor), 31, this.iconColor), 31, this.labelColorOnIndicator), 31, this.labelColorOnTrack), 31, this.disabledTrackColor), 31, this.disabledIndicatorColor), 31, this.disabledIconColor);
    }

    public final String toString() {
        String strM442toStringimpl = Color.m442toStringimpl(this.trackColor);
        String strM442toStringimpl2 = Color.m442toStringimpl(this.indicatorColor);
        String strM442toStringimpl3 = Color.m442toStringimpl(this.iconColor);
        String strM442toStringimpl4 = Color.m442toStringimpl(this.labelColorOnIndicator);
        String strM442toStringimpl5 = Color.m442toStringimpl(this.labelColorOnTrack);
        String strM442toStringimpl6 = Color.m442toStringimpl(this.disabledTrackColor);
        String strM442toStringimpl7 = Color.m442toStringimpl(this.disabledIndicatorColor);
        String strM442toStringimpl8 = Color.m442toStringimpl(this.disabledIconColor);
        String strM442toStringimpl9 = Color.m442toStringimpl(this.disabledLabelColor);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("PlatformSliderColors(trackColor=", strM442toStringimpl, ", indicatorColor=", strM442toStringimpl2, ", iconColor=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl3, ", labelColorOnIndicator=", strM442toStringimpl4, ", labelColorOnTrack=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl5, ", disabledTrackColor=", strM442toStringimpl6, ", disabledIndicatorColor=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl7, ", disabledIconColor=", strM442toStringimpl8, ", disabledLabelColor=");
        return MediaType$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl9, ")");
    }
}
