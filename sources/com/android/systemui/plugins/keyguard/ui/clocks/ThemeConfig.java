package com.android.systemui.plugins.keyguard.ui.clocks;

import android.R;
import android.content.Context;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec$SpecVersion;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpecs;
import com.google.ux.material.libmonet.dynamiccolor.Variant;
import com.google.ux.material.libmonet.hct.Cam16;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.hct.ViewingConditions;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.ColorUtils;
import com.google.ux.material.libmonet.utils.MathUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ThemeConfig {
    public static final int $stable = 0;
    private final boolean isDarkTheme;
    private final Integer seedColor;

    public ThemeConfig(boolean z, Integer num) {
        this.isDarkTheme = z;
        this.seedColor = num;
    }

    public static /* synthetic */ ThemeConfig copy$default(ThemeConfig themeConfig, boolean z, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            z = themeConfig.isDarkTheme;
        }
        if ((i & 2) != 0) {
            num = themeConfig.seedColor;
        }
        return themeConfig.copy(z, num);
    }

    public final boolean component1() {
        return this.isDarkTheme;
    }

    public final Integer component2() {
        return this.seedColor;
    }

    public final ThemeConfig copy(boolean z, Integer num) {
        return new ThemeConfig(z, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeConfig)) {
            return false;
        }
        ThemeConfig themeConfig = (ThemeConfig) obj;
        return this.isDarkTheme == themeConfig.isDarkTheme && Intrinsics.areEqual(this.seedColor, themeConfig.seedColor);
    }

    public final int getAodColor(Context context) {
        Integer num = this.seedColor;
        if (num == null) {
            return context.getResources().getColor(R.color.system_accent1_100);
        }
        int iIntValue = num.intValue();
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        int i = iIntValue & 255;
        double dLinearized = ColorUtils.linearized((16711680 & iIntValue) >> 16);
        double dLinearized2 = ColorUtils.linearized((65280 & iIntValue) >> 8);
        double dLinearized3 = ColorUtils.linearized(i);
        double d = (0.18051042d * dLinearized3) + (0.35762064d * dLinearized2) + (0.41233895d * dLinearized);
        double d2 = (0.0722d * dLinearized3) + (0.7152d * dLinearized2) + (0.2126d * dLinearized);
        double d3 = (dLinearized3 * 0.95034478d) + (dLinearized2 * 0.11916382d) + (dLinearized * 0.01932141d);
        double[][] dArr = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[2] * d3) + (dArr2[1] * d2) + (dArr2[0] * d);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[2] * d3) + (dArr3[1] * d2) + (dArr3[0] * d);
        double[] dArr4 = dArr[2];
        double d6 = (d3 * dArr4[2]) + (d2 * dArr4[1]) + (d * dArr4[0]);
        double[] dArr5 = viewingConditions.rgbD;
        double d7 = viewingConditions.c;
        double d8 = viewingConditions.aw;
        double d9 = dArr5[0] * d4;
        double d10 = dArr5[1] * d5;
        double d11 = dArr5[2] * d6;
        double d12 = viewingConditions.fl;
        double dPow = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d9, d12, 100.0d), 0.42d);
        double dPow2 = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d10, d12, 100.0d), 0.42d);
        double dPow3 = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d11, d12, 100.0d), 0.42d);
        double dM$1 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d9, 400.0d, dPow) / (dPow + 27.13d);
        double dM$12 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d10, 400.0d, dPow2) / (dPow2 + 27.13d);
        double dM$13 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d11, 400.0d, dPow3) / (dPow3 + 27.13d);
        double d13 = ((((-12.0d) * dM$12) + (dM$1 * 11.0d)) + dM$13) / 11.0d;
        double dM$14 = CubicBezierEasing$$ExternalSyntheticOutline0.m$1(dM$13, 2.0d, dM$1 + dM$12, 9.0d);
        double d14 = dM$12 * 20.0d;
        double dM = CubicBezierEasing$$ExternalSyntheticOutline0.m(dM$13, 21.0d, (dM$1 * 20.0d) + d14, 20.0d);
        double d15 = (((dM$1 * 40.0d) + d14) + dM$13) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(dM$14, d13));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double radians = Math.toRadians(degrees);
        double dPow4 = (Math.pow((d15 * viewingConditions.nbb) / d8, viewingConditions.z * d7) * 100.0d) / 100.0d;
        Math.sqrt(dPow4);
        if (degrees < 20.14d) {
            degrees += 360.0d;
        }
        double dPow5 = Math.pow((Math.hypot(d13, dM$14) * (((((Math.cos(Math.toRadians(degrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.nc) * viewingConditions.ncb)) / (dM + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
        double dSqrt = Math.sqrt(dPow4) * dPow5;
        double d16 = viewingConditions.flRoot * dSqrt;
        Math.sqrt((dPow5 * d7) / (d8 + 4.0d));
        Math.log1p(d16 * 0.0228d);
        Math.cos(radians);
        Math.sin(radians);
        ColorUtils.labF(MathUtils.matrixMultiply(new double[]{ColorUtils.linearized(ColorUtils.redFromArgb(iIntValue)), ColorUtils.linearized(ColorUtils.greenFromArgb(iIntValue)), ColorUtils.linearized(i)}, ColorUtils.SRGB_TO_XYZ)[1] / 100.0d);
        if (iIntValue == 0 || dSqrt < 5.0d) {
            iIntValue = -14979341;
        }
        Hct hct = new Hct(iIntValue);
        ColorSpec$SpecVersion colorSpec$SpecVersion = ColorSpec$SpecVersion.SPEC_2025;
        ColorSpec2021 colorSpec2021 = ColorSpecs.get(colorSpec$SpecVersion);
        Variant variant = Variant.TONAL_SPOT;
        TonalPalette primaryPalette = colorSpec2021.getPrimaryPalette(variant, hct, false, 0.0d);
        TonalPalette secondaryPalette = ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant, hct, false, 0.0d);
        TonalPalette tertiaryPalette = ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant, hct, false, 0.0d);
        TonalPalette neutralPalette = ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant, hct, false, 0.0d);
        TonalPalette neutralVariantPalette = ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant, hct, false, 0.0d);
        TonalPalette tonalPalette = (TonalPalette) ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant, hct, false, 0.0d).orElse(TonalPalette.fromHueAndChroma(25.0d, 84.0d));
        com.android.systemui.monet.TonalPalette tonalPalette2 = new com.android.systemui.monet.TonalPalette(primaryPalette);
        new com.android.systemui.monet.TonalPalette(secondaryPalette);
        new com.android.systemui.monet.TonalPalette(tertiaryPalette);
        new com.android.systemui.monet.TonalPalette(neutralPalette);
        new com.android.systemui.monet.TonalPalette(neutralVariantPalette);
        new com.android.systemui.monet.TonalPalette(tonalPalette);
        return ((Integer) tonalPalette2.allShades.get(3)).intValue();
    }

    public final int getDefaultColor(Context context) {
        Integer num = this.seedColor;
        if (num == null) {
            return this.isDarkTheme ? context.getResources().getColor(R.color.system_accent1_100) : context.getResources().getColor(R.color.system_accent2_600);
        }
        num.getClass();
        return num.intValue();
    }

    public final Integer getSeedColor() {
        return this.seedColor;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isDarkTheme) * 31;
        Integer num = this.seedColor;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final boolean isDarkTheme() {
        return this.isDarkTheme;
    }

    public String toString() {
        return "ThemeConfig(isDarkTheme=" + this.isDarkTheme + ", seedColor=" + this.seedColor + ")";
    }
}
