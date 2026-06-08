package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelRadioButtonBarColors {
    public long iconColor;
    public long indicatorBackgroundColor;
    public long indicatorColor;
    public long labelColor;
    public long selectedIconColor;
    public long selectedLabelColor;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumePanelRadioButtonBarColors)) {
            return false;
        }
        VolumePanelRadioButtonBarColors volumePanelRadioButtonBarColors = (VolumePanelRadioButtonBarColors) obj;
        long j = this.indicatorColor;
        long j2 = volumePanelRadioButtonBarColors.indicatorColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.indicatorBackgroundColor, volumePanelRadioButtonBarColors.indicatorBackgroundColor) && ULong.m2651equalsimpl0(this.iconColor, volumePanelRadioButtonBarColors.iconColor) && ULong.m2651equalsimpl0(this.selectedIconColor, volumePanelRadioButtonBarColors.selectedIconColor) && ULong.m2651equalsimpl0(this.labelColor, volumePanelRadioButtonBarColors.labelColor) && ULong.m2651equalsimpl0(this.selectedLabelColor, volumePanelRadioButtonBarColors.selectedLabelColor);
    }

    public final int hashCode() {
        long j = this.indicatorColor;
        int i = Color.$r8$clinit;
        return Long.hashCode(this.selectedLabelColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.indicatorBackgroundColor), 31, this.iconColor), 31, this.selectedIconColor), 31, this.labelColor);
    }

    public final String toString() {
        String strM442toStringimpl = Color.m442toStringimpl(this.indicatorColor);
        String strM442toStringimpl2 = Color.m442toStringimpl(this.indicatorBackgroundColor);
        String strM442toStringimpl3 = Color.m442toStringimpl(this.iconColor);
        String strM442toStringimpl4 = Color.m442toStringimpl(this.selectedIconColor);
        String strM442toStringimpl5 = Color.m442toStringimpl(this.labelColor);
        String strM442toStringimpl6 = Color.m442toStringimpl(this.selectedLabelColor);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("VolumePanelRadioButtonBarColors(indicatorColor=", strM442toStringimpl, ", indicatorBackgroundColor=", strM442toStringimpl2, ", iconColor=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, strM442toStringimpl3, ", selectedIconColor=", strM442toStringimpl4, ", labelColor=");
        sbM.append(strM442toStringimpl5);
        sbM.append(", selectedLabelColor=");
        sbM.append(strM442toStringimpl6);
        sbM.append(")");
        return sbM.toString();
    }
}
