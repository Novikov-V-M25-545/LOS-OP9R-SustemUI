package com.android.systemui.surfaceeffects.glowboxeffect;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GlowBoxConfig {
    public int color;
    public float endCenterX;
    public float endCenterY;
    public float height;
    public float startCenterX;
    public float startCenterY;
    public float width;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GlowBoxConfig)) {
            return false;
        }
        GlowBoxConfig glowBoxConfig = (GlowBoxConfig) obj;
        return Float.compare(this.startCenterX, glowBoxConfig.startCenterX) == 0 && Float.compare(this.startCenterY, glowBoxConfig.startCenterY) == 0 && Float.compare(this.endCenterX, glowBoxConfig.endCenterX) == 0 && Float.compare(this.endCenterY, glowBoxConfig.endCenterY) == 0 && Float.compare(this.width, glowBoxConfig.width) == 0 && Float.compare(this.height, glowBoxConfig.height) == 0 && this.color == glowBoxConfig.color && Float.compare(700.0f, 700.0f) == 0;
    }

    public final int hashCode() {
        return Long.hashCode(800L) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.color, FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.startCenterX) * 31, this.startCenterY, 31), this.endCenterX, 31), this.endCenterY, 31), this.width, 31), this.height, 31), 31), 700.0f, 31), 31, 3000L), 31, 800L);
    }

    public final String toString() {
        float f = this.startCenterX;
        float f2 = this.startCenterY;
        float f3 = this.endCenterX;
        float f4 = this.endCenterY;
        float f5 = this.width;
        float f6 = this.height;
        int i = this.color;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("GlowBoxConfig(startCenterX=", f, ", startCenterY=", f2, ", endCenterX=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, f3, ", endCenterY=", f4, ", width=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, f5, ", height=", f6, ", color=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, i, ", blurAmount=700.0, duration=3000, easeInDuration=800, easeOutDuration=800)");
    }
}
