package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SizeInfo {
    public long cellSize;
    public PaddingValuesImpl contentPadding;
    public long gridSize;
    public float maxHeight;
    public float verticalArrangement;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SizeInfo) {
            SizeInfo sizeInfo = (SizeInfo) obj;
            if (this.cellSize == sizeInfo.cellSize && Dp.m740equalsimpl0(this.verticalArrangement, sizeInfo.verticalArrangement) && IntSize.m762equalsimpl0(this.gridSize, sizeInfo.gridSize) && this.contentPadding.equals(sizeInfo.contentPadding) && Dp.m740equalsimpl0(this.maxHeight, sizeInfo.maxHeight)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.cellSize) * 31;
        float f = this.verticalArrangement;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.maxHeight) + ((this.contentPadding.hashCode() + Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, f, 31), 31, this.gridSize)) * 31);
    }

    public final String toString() {
        String strM747toStringimpl = DpSize.m747toStringimpl(this.cellSize);
        String strM741toStringimpl = Dp.m741toStringimpl(this.verticalArrangement);
        String strM763toStringimpl = IntSize.m763toStringimpl(this.gridSize);
        PaddingValuesImpl paddingValuesImpl = this.contentPadding;
        String strM741toStringimpl2 = Dp.m741toStringimpl(this.maxHeight);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("SizeInfo(cellSize=", strM747toStringimpl, ", verticalArrangement=", strM741toStringimpl, ", gridSize=");
        sbM.append(strM763toStringimpl);
        sbM.append(", contentPadding=");
        sbM.append(paddingValuesImpl);
        sbM.append(", maxHeight=");
        return MediaType$$ExternalSyntheticOutline0.m(sbM, strM741toStringimpl2, ")");
    }
}
