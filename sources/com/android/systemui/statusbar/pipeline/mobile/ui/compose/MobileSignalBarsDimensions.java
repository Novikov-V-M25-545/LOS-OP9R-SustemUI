package com.android.systemui.statusbar.pipeline.mobile.ui.compose;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileSignalBarsDimensions {
    public final long barBaseHeight;
    public final long barsHorizontalPadding;
    public final long barsLevelIncrement;
    public final long totalWidth;

    public MobileSignalBarsDimensions(long j, long j2, long j3, long j4) {
        this.totalWidth = j;
        this.barsHorizontalPadding = j2;
        this.barBaseHeight = j3;
        this.barsLevelIncrement = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileSignalBarsDimensions)) {
            return false;
        }
        MobileSignalBarsDimensions mobileSignalBarsDimensions = (MobileSignalBarsDimensions) obj;
        return TextUnit.m766equalsimpl0(this.totalWidth, mobileSignalBarsDimensions.totalWidth) && TextUnit.m766equalsimpl0(this.barsHorizontalPadding, mobileSignalBarsDimensions.barsHorizontalPadding) && TextUnit.m766equalsimpl0(this.barBaseHeight, mobileSignalBarsDimensions.barBaseHeight) && TextUnit.m766equalsimpl0(this.barsLevelIncrement, mobileSignalBarsDimensions.barsLevelIncrement);
    }

    public final int hashCode() {
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        return Long.hashCode(this.barsLevelIncrement) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.totalWidth) * 31, 31, this.barsHorizontalPadding), 31, this.barBaseHeight);
    }

    public final String toString() {
        String strM770toStringimpl = TextUnit.m770toStringimpl(this.totalWidth);
        String strM770toStringimpl2 = TextUnit.m770toStringimpl(this.barsHorizontalPadding);
        String strM770toStringimpl3 = TextUnit.m770toStringimpl(this.barBaseHeight);
        String strM770toStringimpl4 = TextUnit.m770toStringimpl(this.barsLevelIncrement);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("MobileSignalBarsDimensions(totalWidth=", strM770toStringimpl, ", barsHorizontalPadding=", strM770toStringimpl2, ", barBaseHeight=");
        sbM.append(strM770toStringimpl3);
        sbM.append(", barsLevelIncrement=");
        sbM.append(strM770toStringimpl4);
        sbM.append(")");
        return sbM.toString();
    }
}
