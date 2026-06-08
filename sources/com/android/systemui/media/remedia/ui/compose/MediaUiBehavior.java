package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaUiBehavior {
    public final MediaCarouselVisibility carouselVisibility;
    public final boolean isCarouselDismissible;
    public final Function0 isCarouselScrollFalseTouch;
    public final boolean isCarouselScrollingEnabled;

    public MediaUiBehavior(boolean z, boolean z2, MediaCarouselVisibility mediaCarouselVisibility, Function0 function0, int i) {
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? true : z2;
        function0 = (i & 8) != 0 ? null : function0;
        this.isCarouselDismissible = z;
        this.isCarouselScrollingEnabled = z2;
        this.carouselVisibility = mediaCarouselVisibility;
        this.isCarouselScrollFalseTouch = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaUiBehavior)) {
            return false;
        }
        MediaUiBehavior mediaUiBehavior = (MediaUiBehavior) obj;
        return this.isCarouselDismissible == mediaUiBehavior.isCarouselDismissible && this.isCarouselScrollingEnabled == mediaUiBehavior.isCarouselScrollingEnabled && this.carouselVisibility == mediaUiBehavior.carouselVisibility && Intrinsics.areEqual(this.isCarouselScrollFalseTouch, mediaUiBehavior.isCarouselScrollFalseTouch);
    }

    public final int hashCode() {
        int iHashCode = (this.carouselVisibility.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isCarouselDismissible) * 31, 31, this.isCarouselScrollingEnabled)) * 31;
        Function0 function0 = this.isCarouselScrollFalseTouch;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("MediaUiBehavior(isCarouselDismissible=", ", isCarouselScrollingEnabled=", ", carouselVisibility=", this.isCarouselDismissible, this.isCarouselScrollingEnabled);
        sbM.append(this.carouselVisibility);
        sbM.append(", isCarouselScrollFalseTouch=");
        sbM.append(this.isCarouselScrollFalseTouch);
        sbM.append(")");
        return sbM.toString();
    }
}
