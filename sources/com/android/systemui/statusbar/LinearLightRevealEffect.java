package com.android.systemui.statusbar;

import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LinearLightRevealEffect implements LightRevealEffect {
    public PathInterpolator interpolator;
    public boolean isVertical;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LinearLightRevealEffect) && this.isVertical == ((LinearLightRevealEffect) obj).isVertical;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVertical);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public final void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        float interpolation = this.interpolator.getInterpolation(f);
        float f2 = (1 - interpolation) - 0.7f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float f3 = 3.3333333f * f2;
        if (lightRevealScrim.startColorAlpha != f3) {
            lightRevealScrim.startColorAlpha = f3;
            lightRevealScrim.invalidate();
        }
        float f4 = interpolation - 0.6f;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - (2.5000002f * f4));
        float fLerp = MathUtils.lerp(0.3f, 1.0f, interpolation);
        if (this.isVertical) {
            float f5 = lightRevealScrim.viewWidth / 2;
            float f6 = fLerp * f5;
            lightRevealScrim.setRevealGradientBounds(f5 - f6, 0.0f, f6 + f5, lightRevealScrim.viewHeight);
        } else {
            float f7 = lightRevealScrim.viewHeight / 2;
            float f8 = fLerp * f7;
            lightRevealScrim.setRevealGradientBounds(0.0f, f7 - f8, lightRevealScrim.viewWidth, f8 + f7);
        }
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("LinearLightRevealEffect(isVertical=", ")", this.isVertical);
    }
}
