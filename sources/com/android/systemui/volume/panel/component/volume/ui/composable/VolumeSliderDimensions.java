package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeSliderDimensions {
    public static final VolumeSliderDimensions Defaults;
    public float thumbHeight;
    public float thumbWidth;
    public float trackHeight;
    public float verticalPadding;

    static {
        float fM739constructorimpl = Dp.m739constructorimpl(52);
        float f = 4;
        float fM739constructorimpl2 = Dp.m739constructorimpl(f);
        float fM739constructorimpl3 = Dp.m739constructorimpl(40);
        float fM739constructorimpl4 = Dp.m739constructorimpl(f);
        VolumeSliderDimensions volumeSliderDimensions = new VolumeSliderDimensions();
        volumeSliderDimensions.thumbHeight = fM739constructorimpl;
        volumeSliderDimensions.thumbWidth = fM739constructorimpl2;
        volumeSliderDimensions.trackHeight = fM739constructorimpl3;
        volumeSliderDimensions.verticalPadding = fM739constructorimpl4;
        VarHandle.storeStoreFence();
        Defaults = volumeSliderDimensions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeSliderDimensions)) {
            return false;
        }
        VolumeSliderDimensions volumeSliderDimensions = (VolumeSliderDimensions) obj;
        return Dp.m740equalsimpl0(this.thumbHeight, volumeSliderDimensions.thumbHeight) && Dp.m740equalsimpl0(this.thumbWidth, volumeSliderDimensions.thumbWidth) && Dp.m740equalsimpl0(this.trackHeight, volumeSliderDimensions.trackHeight) && Dp.m740equalsimpl0(this.verticalPadding, volumeSliderDimensions.verticalPadding);
    }

    public final int hashCode() {
        float f = this.thumbHeight;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.verticalPadding) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(f) * 31, this.thumbWidth, 31), this.trackHeight, 31);
    }

    public final String toString() {
        String strM741toStringimpl = Dp.m741toStringimpl(this.thumbHeight);
        String strM741toStringimpl2 = Dp.m741toStringimpl(this.thumbWidth);
        String strM741toStringimpl3 = Dp.m741toStringimpl(this.trackHeight);
        String strM741toStringimpl4 = Dp.m741toStringimpl(this.verticalPadding);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("VolumeSliderDimensions(thumbHeight=", strM741toStringimpl, ", thumbWidth=", strM741toStringimpl2, ", trackHeight=");
        sbM.append(strM741toStringimpl3);
        sbM.append(", verticalPadding=");
        sbM.append(strM741toStringimpl4);
        sbM.append(")");
        return sbM.toString();
    }
}
