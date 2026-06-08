package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileColors {
    public final long background;
    public final long icon;
    public final long iconBackground;
    public final long label;
    public final long secondaryLabel;

    public TileColors(long j, long j2, long j3, long j4, long j5) {
        this.background = j;
        this.iconBackground = j2;
        this.label = j3;
        this.secondaryLabel = j4;
        this.icon = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileColors)) {
            return false;
        }
        TileColors tileColors = (TileColors) obj;
        long j = tileColors.background;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.background, j) && ULong.m2651equalsimpl0(this.iconBackground, tileColors.iconBackground) && ULong.m2651equalsimpl0(this.label, tileColors.label) && ULong.m2651equalsimpl0(this.secondaryLabel, tileColors.secondaryLabel) && ULong.m2651equalsimpl0(this.icon, tileColors.icon);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.icon) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.background) * 31, 31, this.iconBackground), 31, this.label), 31, this.secondaryLabel);
    }

    public final String toString() {
        String strM442toStringimpl = Color.m442toStringimpl(this.background);
        String strM442toStringimpl2 = Color.m442toStringimpl(this.iconBackground);
        String strM442toStringimpl3 = Color.m442toStringimpl(this.label);
        String strM442toStringimpl4 = Color.m442toStringimpl(this.secondaryLabel);
        String strM442toStringimpl5 = Color.m442toStringimpl(this.icon);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("TileColors(background=", strM442toStringimpl, ", iconBackground=", strM442toStringimpl2, ", label=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl3, ", secondaryLabel=", strM442toStringimpl4, ", icon=");
        return MediaType$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl5, ")");
    }
}
