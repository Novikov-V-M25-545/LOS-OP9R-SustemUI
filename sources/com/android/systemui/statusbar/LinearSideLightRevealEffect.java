package com.android.systemui.statusbar;

import android.util.MathUtils;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LinearSideLightRevealEffect implements LightRevealEffect {
    public boolean isVertical;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LinearSideLightRevealEffect) && this.isVertical == ((LinearSideLightRevealEffect) obj).isVertical;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVertical);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public final void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        float f2 = (1 - f) - 0.0f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float f3 = f2 * 1.0f;
        if (lightRevealScrim.startColorAlpha != f3) {
            lightRevealScrim.startColorAlpha = f3;
            lightRevealScrim.invalidate();
        }
        float f4 = f - 0.95f;
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - (19.999996f * (f4 >= 0.0f ? f4 : 0.0f)));
        float fLerp = MathUtils.lerp(0.95f, 1.0f, f);
        if (this.isVertical) {
            int i = lightRevealScrim.viewWidth;
            float f5 = lightRevealScrim.viewHeight;
            lightRevealScrim.setRevealGradientBounds((-i) * fLerp, (-r1) * fLerp, i * fLerp, (fLerp * f5) + f5);
            return;
        }
        int i2 = lightRevealScrim.viewWidth;
        float f6 = i2;
        lightRevealScrim.setRevealGradientBounds((-i2) * fLerp, (-r1) * fLerp, (f6 * fLerp) + f6, lightRevealScrim.viewHeight * fLerp);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("LinearSideLightRevealEffect(isVertical=", ")", this.isVertical);
    }
}
