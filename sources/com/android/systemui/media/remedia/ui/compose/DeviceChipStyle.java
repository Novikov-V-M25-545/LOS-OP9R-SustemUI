package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceChipStyle {
    public final Color borderColor;
    public final long contentColor;
    public final long fillColor;

    public DeviceChipStyle(long j, long j2, Color color) {
        this.fillColor = j;
        this.contentColor = j2;
        this.borderColor = color;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceChipStyle)) {
            return false;
        }
        DeviceChipStyle deviceChipStyle = (DeviceChipStyle) obj;
        long j = deviceChipStyle.fillColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.fillColor, j) && ULong.m2651equalsimpl0(this.contentColor, deviceChipStyle.contentColor) && Intrinsics.areEqual(this.borderColor, deviceChipStyle.borderColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        int iM = Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.fillColor) * 31, 31, this.contentColor);
        Color color = this.borderColor;
        return iM + (color == null ? 0 : Long.hashCode(color.value));
    }

    public final String toString() {
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("DeviceChipStyle(fillColor=", Color.m442toStringimpl(this.fillColor), ", contentColor=", Color.m442toStringimpl(this.contentColor), ", borderColor=");
        sbM.append(this.borderColor);
        sbM.append(")");
        return sbM.toString();
    }
}
