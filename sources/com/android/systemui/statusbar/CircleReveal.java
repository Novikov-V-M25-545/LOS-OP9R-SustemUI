package com.android.systemui.statusbar;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CircleReveal implements LightRevealEffect {
    public final int centerX;
    public final int centerY;
    public final int endRadius;

    public CircleReveal(int i, int i2, int i3) {
        this.centerX = i;
        this.centerY = i2;
        this.endRadius = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CircleReveal)) {
            return false;
        }
        CircleReveal circleReveal = (CircleReveal) obj;
        return this.centerX == circleReveal.centerX && this.centerY == circleReveal.centerY && this.endRadius == circleReveal.endRadius;
    }

    public final int hashCode() {
        return Integer.hashCode(this.endRadius) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(0, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.centerY, Integer.hashCode(this.centerX) * 31, 31), 31);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public final void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        float f2 = f - 0.5f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float f3 = (this.endRadius * f) + 0;
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - (2.0f * f2));
        float f4 = this.centerX;
        float f5 = this.centerY;
        lightRevealScrim.setRevealGradientBounds(f4 - f3, f5 - f3, f4 + f3, f5 + f3);
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.centerX, this.centerY, "CircleReveal(centerX=", ", centerY=", ", startRadius=0, endRadius="), this.endRadius, ")");
    }
}
