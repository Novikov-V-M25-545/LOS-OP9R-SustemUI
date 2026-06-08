package com.android.systemui.media.remedia.shared.model;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaColorScheme {
    public long background;
    public long onPrimary;
    public long primary;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaColorScheme)) {
            return false;
        }
        MediaColorScheme mediaColorScheme = (MediaColorScheme) obj;
        long j = this.primary;
        long j2 = mediaColorScheme.primary;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.onPrimary, mediaColorScheme.onPrimary) && ULong.m2651equalsimpl0(this.background, mediaColorScheme.background);
    }

    public final int hashCode() {
        long j = this.primary;
        int i = Color.$r8$clinit;
        return Long.hashCode(this.background) + Scale$$ExternalSyntheticOutline0.m(Long.hashCode(j) * 31, 31, this.onPrimary);
    }

    public final String toString() {
        String strM442toStringimpl = Color.m442toStringimpl(this.primary);
        String strM442toStringimpl2 = Color.m442toStringimpl(this.onPrimary);
        return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("MediaColorScheme(primary=", strM442toStringimpl, ", onPrimary=", strM442toStringimpl2, ", background="), Color.m442toStringimpl(this.background), ")");
    }
}
