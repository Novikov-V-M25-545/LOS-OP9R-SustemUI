package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TextButtonColors {
    public long background;
    public BorderStroke border;
    public long content;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextButtonColors)) {
            return false;
        }
        TextButtonColors textButtonColors = (TextButtonColors) obj;
        long j = this.content;
        long j2 = textButtonColors.content;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.background, textButtonColors.background) && Intrinsics.areEqual(this.border, textButtonColors.border);
    }

    public final int hashCode() {
        long j = this.content;
        int i = Color.$r8$clinit;
        int iM = Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.background);
        BorderStroke borderStroke = this.border;
        return iM + (borderStroke == null ? 0 : borderStroke.hashCode());
    }

    public final String toString() {
        String strM442toStringimpl = Color.m442toStringimpl(this.content);
        String strM442toStringimpl2 = Color.m442toStringimpl(this.background);
        BorderStroke borderStroke = this.border;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("TextButtonColors(content=", strM442toStringimpl, ", background=", strM442toStringimpl2, ", border=");
        sbM.append(borderStroke);
        sbM.append(")");
        return sbM.toString();
    }
}
