package com.android.systemui.surfaceeffects.turbulencenoise;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.util.Random;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TurbulenceNoiseAnimationConfig {
    public int color;
    public float height;
    public float noiseOffsetX;
    public float noiseOffsetY;
    public float noiseOffsetZ;
    public float pixelDensity;
    public float width;

    static {
        new Random();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TurbulenceNoiseAnimationConfig)) {
            return false;
        }
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = (TurbulenceNoiseAnimationConfig) obj;
        return Float.compare(2.14f, 2.14f) == 0 && Float.compare(0.6f, 0.6f) == 0 && Float.compare(this.noiseOffsetX, turbulenceNoiseAnimationConfig.noiseOffsetX) == 0 && Float.compare(this.noiseOffsetY, turbulenceNoiseAnimationConfig.noiseOffsetY) == 0 && Float.compare(this.noiseOffsetZ, turbulenceNoiseAnimationConfig.noiseOffsetZ) == 0 && Float.compare(0.42f, 0.42f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.3f, 0.3f) == 0 && this.color == turbulenceNoiseAnimationConfig.color && Float.compare(this.width, turbulenceNoiseAnimationConfig.width) == 0 && Float.compare(this.height, turbulenceNoiseAnimationConfig.height) == 0 && Float.compare(30000.0f, 30000.0f) == 0 && Float.compare(1350.0f, 1350.0f) == 0 && Float.compare(1350.0f, 1350.0f) == 0 && Float.compare(this.pixelDensity, turbulenceNoiseAnimationConfig.pixelDensity) == 0 && Float.compare(0.26f, 0.26f) == 0 && Float.compare(0.09f, 0.09f) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.color, FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(2.14f) * 31, 0.6f, 31), this.noiseOffsetX, 31), this.noiseOffsetY, 31), this.noiseOffsetZ, 31), 0.42f, 31), 0.0f, 31), 0.3f, 31), 31), 31), this.width, 31), this.height, 31), 30000.0f, 31), 1350.0f, 31), 1350.0f, 31), this.pixelDensity, 31), 0.26f, 31), 0.09f, 31);
    }

    public final String toString() {
        float f = this.noiseOffsetX;
        float f2 = this.noiseOffsetY;
        float f3 = this.noiseOffsetZ;
        int i = this.color;
        float f4 = this.width;
        float f5 = this.height;
        float f6 = this.pixelDensity;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("TurbulenceNoiseAnimationConfig(gridCount=2.14, luminosityMultiplier=0.6, noiseOffsetX=", f, ", noiseOffsetY=", f2, ", noiseOffsetZ=");
        sbM.append(f3);
        sbM.append(", noiseMoveSpeedX=0.42, noiseMoveSpeedY=0.0, noiseMoveSpeedZ=0.3, color=");
        sbM.append(i);
        sbM.append(", screenColor=-16777216, width=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, f4, ", height=", f5, ", maxDuration=30000.0, easeInDuration=1350.0, easeOutDuration=1350.0, pixelDensity=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(sbM, f6, ", lumaMatteBlendFactor=0.26, lumaMatteOverallBrightness=0.09, shouldInverseNoiseLuminosity=false)");
    }
}
