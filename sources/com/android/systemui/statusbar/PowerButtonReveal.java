package com.android.systemui.statusbar;

import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.util.leak.RotationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PowerButtonReveal implements LightRevealEffect {
    public final float powerButtonY;

    public PowerButtonReveal(float f) {
        this.powerButtonY = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PowerButtonReveal) && Float.compare(this.powerButtonY, ((PowerButtonReveal) obj).powerButtonY) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.powerButtonY);
    }

    @Override // com.android.systemui.statusbar.LightRevealEffect
    public final void setRevealAmountOnScrim(float f, LightRevealScrim lightRevealScrim) {
        float interpolation = ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN_REVERSE).getInterpolation(f);
        float f2 = interpolation - 0.5f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        lightRevealScrim.setRevealGradientEndColorAlpha(1.0f - (2.0f * f2));
        int rotation = RotationUtils.getRotation(lightRevealScrim.getContext());
        float f3 = this.powerButtonY;
        if (rotation == 0) {
            lightRevealScrim.setRevealGradientBounds((lightRevealScrim.getWidth() * 1.05f) - ((lightRevealScrim.getWidth() * 1.25f) * interpolation), f3 - (lightRevealScrim.getHeight() * interpolation), (lightRevealScrim.getWidth() * 1.25f * interpolation) + (lightRevealScrim.getWidth() * 1.05f), (lightRevealScrim.getHeight() * interpolation) + f3);
            return;
        }
        if (rotation == 1) {
            lightRevealScrim.setRevealGradientBounds(f3 - (lightRevealScrim.getWidth() * interpolation), ((-lightRevealScrim.getHeight()) * 0.05f) - ((lightRevealScrim.getHeight() * 1.25f) * interpolation), (lightRevealScrim.getWidth() * interpolation) + f3, (lightRevealScrim.getHeight() * 1.25f * interpolation) + ((-lightRevealScrim.getHeight()) * 0.05f));
            return;
        }
        lightRevealScrim.setRevealGradientBounds((lightRevealScrim.getWidth() - f3) - (lightRevealScrim.getWidth() * interpolation), (lightRevealScrim.getHeight() * 1.05f) - ((lightRevealScrim.getHeight() * 1.25f) * interpolation), (lightRevealScrim.getWidth() * interpolation) + (lightRevealScrim.getWidth() - f3), (lightRevealScrim.getHeight() * 1.25f * interpolation) + (lightRevealScrim.getHeight() * 1.05f));
    }

    public final String toString() {
        return "PowerButtonReveal(powerButtonY=" + this.powerButtonY + ")";
    }
}
