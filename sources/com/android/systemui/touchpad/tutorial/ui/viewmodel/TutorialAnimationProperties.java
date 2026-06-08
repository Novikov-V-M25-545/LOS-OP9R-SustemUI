package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TutorialAnimationProperties {
    public final String progressEndMarker;
    public final String progressStartMarker;
    public final int successAnimation;

    public TutorialAnimationProperties(int i, String str, String str2) {
        this.progressStartMarker = str;
        this.progressEndMarker = str2;
        this.successAnimation = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TutorialAnimationProperties)) {
            return false;
        }
        TutorialAnimationProperties tutorialAnimationProperties = (TutorialAnimationProperties) obj;
        return Intrinsics.areEqual(this.progressStartMarker, tutorialAnimationProperties.progressStartMarker) && Intrinsics.areEqual(this.progressEndMarker, tutorialAnimationProperties.progressEndMarker) && this.successAnimation == tutorialAnimationProperties.successAnimation;
    }

    public final int hashCode() {
        return Integer.hashCode(this.successAnimation) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.progressStartMarker.hashCode() * 31, this.progressEndMarker, 31);
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("TutorialAnimationProperties(progressStartMarker=", this.progressStartMarker, ", progressEndMarker=", this.progressEndMarker, ", successAnimation="), this.successAnimation, ")");
    }
}
