package com.android.systemui.keyguard.shared.model;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSurfaceBehindModel {
    public final float alpha;
    public final float animateFromAlpha;
    public final float animateFromTranslationY;
    public final float startVelocity;

    public KeyguardSurfaceBehindModel(float f, float f2, float f3, float f4) {
        this.alpha = f;
        this.animateFromAlpha = f2;
        this.animateFromTranslationY = f3;
        this.startVelocity = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardSurfaceBehindModel)) {
            return false;
        }
        KeyguardSurfaceBehindModel keyguardSurfaceBehindModel = (KeyguardSurfaceBehindModel) obj;
        return Float.compare(this.alpha, keyguardSurfaceBehindModel.alpha) == 0 && Float.compare(this.animateFromAlpha, keyguardSurfaceBehindModel.animateFromAlpha) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.animateFromTranslationY, keyguardSurfaceBehindModel.animateFromTranslationY) == 0 && Float.compare(this.startVelocity, keyguardSurfaceBehindModel.startVelocity) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.startVelocity) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.alpha) * 31, this.animateFromAlpha, 31), 0.0f, 31), this.animateFromTranslationY, 31);
    }

    public final String toString() {
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("KeyguardSurfaceBehindModel(alpha=", this.alpha, ", animateFromAlpha=", this.animateFromAlpha, ", translationY=0.0, animateFromTranslationY=");
        sbM.append(this.animateFromTranslationY);
        sbM.append(", startVelocity=");
        sbM.append(this.startVelocity);
        sbM.append(")");
        return sbM.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyguardSurfaceBehindModel(float f, int i) {
        f = (i & 1) != 0 ? 1.0f : f;
        this(f, f, 0.0f, 0.0f);
    }
}
