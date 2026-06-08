package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisibleDecoration implements Decoration {
    public final float angle;
    public final float borderAlpha;
    public final long color;
    public final float iconAlpha;
    public final long offset;
    public final long size;

    public VisibleDecoration(float f, float f2, long j, long j2, long j3, float f3) {
        this.iconAlpha = f;
        this.borderAlpha = f2;
        this.size = j;
        this.offset = j2;
        this.color = j3;
        this.angle = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleDecoration)) {
            return false;
        }
        VisibleDecoration visibleDecoration = (VisibleDecoration) obj;
        if (Float.compare(1.0f, 1.0f) != 0 || Float.compare(this.iconAlpha, visibleDecoration.iconAlpha) != 0 || Float.compare(this.borderAlpha, visibleDecoration.borderAlpha) != 0 || !Size.m399equalsimpl0(this.size, visibleDecoration.size) || !Offset.m381equalsimpl0(this.offset, visibleDecoration.offset)) {
            return false;
        }
        long j = visibleDecoration.color;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.color, j) && Float.compare(this.angle, visibleDecoration.angle) == 0;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public final float getAlpha() {
        return 1.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public final float getBorderAlpha() {
        return this.borderAlpha;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public final float getIconAlpha() {
        return this.iconAlpha;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* JADX INFO: renamed from: getOffset-F1C5BW0 */
    public final long mo2530getOffsetF1C5BW0() {
        return this.offset;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public final long mo2531getSizeNHjbRc() {
        return this.size;
    }

    public final int hashCode() {
        int iM = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(1.0f) * 31, this.iconAlpha, 31), this.borderAlpha, 31), 31, this.size), 31, this.offset);
        int i = Color.$r8$clinit;
        return Float.hashCode(this.angle) + Scale$$ExternalSyntheticOutline0.m(iM, 31, this.color);
    }

    public final String toString() {
        String strM404toStringimpl = Size.m404toStringimpl(this.size);
        String strM386toStringimpl = Offset.m386toStringimpl(this.offset);
        String strM442toStringimpl = Color.m442toStringimpl(this.color);
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("VisibleDecoration(alpha=1.0, iconAlpha=", this.iconAlpha, ", borderAlpha=", this.borderAlpha, ", size=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, strM404toStringimpl, ", offset=", strM386toStringimpl, ", color=");
        sbM.append(strM442toStringimpl);
        sbM.append(", angle=");
        sbM.append(this.angle);
        sbM.append(")");
        return sbM.toString();
    }
}
