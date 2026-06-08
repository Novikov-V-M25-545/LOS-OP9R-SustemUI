package com.android.systemui.surfaceeffects.ripple;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.systemui.surfaceeffects.ripple.RippleShader;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RippleAnimationConfig {
    public float centerX;
    public float centerY;
    public int color;
    public float maxHeight;
    public float maxWidth;
    public float pixelDensity;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleAnimationConfig)) {
            return false;
        }
        RippleAnimationConfig rippleAnimationConfig = (RippleAnimationConfig) obj;
        RippleShader.RippleShape rippleShape = RippleShader.RippleShape.CIRCLE;
        return Float.compare(this.centerX, rippleAnimationConfig.centerX) == 0 && Float.compare(this.centerY, rippleAnimationConfig.centerY) == 0 && Float.compare(this.maxWidth, rippleAnimationConfig.maxWidth) == 0 && Float.compare(this.maxHeight, rippleAnimationConfig.maxHeight) == 0 && Float.compare(this.pixelDensity, rippleAnimationConfig.pixelDensity) == 0 && this.color == rippleAnimationConfig.color && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(100, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.color, FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(RippleShader.RippleShape.CIRCLE.hashCode() * 31, 31, 1500L), this.centerX, 31), this.centerY, 31), this.maxWidth, 31), this.maxHeight, 31), this.pixelDensity, 31), 31), 31), 0.0f, 923521);
    }

    public final String toString() {
        RippleShader.RippleShape rippleShape = RippleShader.RippleShape.CIRCLE;
        float f = this.centerX;
        float f2 = this.centerY;
        float f3 = this.maxWidth;
        float f4 = this.maxHeight;
        float f5 = this.pixelDensity;
        int i = this.color;
        StringBuilder sb = new StringBuilder("RippleAnimationConfig(rippleShape=");
        sb.append(rippleShape);
        sb.append(", duration=1500, centerX=");
        sb.append(f);
        sb.append(", centerY=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sb, f2, ", maxWidth=", f3, ", maxHeight=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sb, f4, ", pixelDensity=", f5, ", color=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i, ", opacity=100, sparkleStrength=0.0, baseRingFadeParams=null, sparkleRingFadeParams=null, centerFillFadeParams=null, shouldDistort=false)");
    }
}
