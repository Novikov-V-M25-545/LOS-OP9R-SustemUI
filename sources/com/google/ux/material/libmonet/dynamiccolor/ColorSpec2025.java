package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.contrast.Contrast;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorSpec2025 extends ColorSpec2021 {
    public static double findBestToneForChroma(double d, double d2, double d3, boolean z) {
        Hct hctFrom = Hct.from(d, d2, d3);
        double d4 = d3;
        while (hctFrom.chroma < d2 && d3 >= 0.0d && d3 <= 100.0d) {
            d3 += z ? -1.0d : 1.0d;
            Hct hctFrom2 = Hct.from(d, d2, d3);
            if (hctFrom.chroma < hctFrom2.chroma) {
                d4 = d3;
                hctFrom = hctFrom2;
            }
        }
        return d4;
    }

    public static ContrastCurve getContrastCurve(double d) {
        return d == 1.5d ? new ContrastCurve(1.5d, 1.5d, 3.0d, 4.5d) : d == 3.0d ? new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d) : d == 4.5d ? new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d) : d == 6.0d ? new ContrastCurve(6.0d, 6.0d, 7.0d, 11.0d) : d == 7.0d ? new ContrastCurve(7.0d, 7.0d, 11.0d, 21.0d) : d == 9.0d ? new ContrastCurve(9.0d, 9.0d, 11.0d, 21.0d) : d == 11.0d ? new ContrastCurve(11.0d, 11.0d, 21.0d, 21.0d) : d == 21.0d ? new ContrastCurve(21.0d, 21.0d, 21.0d, 21.0d) : new ContrastCurve(d, d, 7.0d, 21.0d);
    }

    public static double getExpressiveNeutralHue(Hct hct) {
        return DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 71.0d, 124.0d, 253.0d, 278.0d, 300.0d, 360.0d}, new double[]{10.0d, 0.0d, 10.0d, 0.0d, 10.0d, 0.0d});
    }

    public static double getVibrantNeutralHue(Hct hct) {
        return DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d});
    }

    public static double tMaxC(TonalPalette tonalPalette, double d, double d2, double d3) {
        return MathUtils.clampDouble(d, d2, findBestToneForChroma(tonalPalette.hue, tonalPalette.chroma * d3, 100.0d, true));
    }

    public static double tMinC(TonalPalette tonalPalette, double d, double d2) {
        return MathUtils.clampDouble(d, d2, findBestToneForChroma(tonalPalette.hue, tonalPalette.chroma, 0.0d, false));
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor background() {
        DynamicColor.Builder builder = surface().toBuilder();
        builder.name = "background";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.background(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor controlActivated() {
        DynamicColor.Builder builder = primaryContainer().toBuilder();
        builder.name = "control_activated";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.controlActivated(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor controlNormal() {
        DynamicColor.Builder builder = onSurfaceVariant().toBuilder();
        builder.name = "control_normal";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.controlNormal(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor error() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "error";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(12);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(13);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(19);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(14);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(20);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.error(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor errorContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "error_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(21);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda10(22);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(8);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(9);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(24);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.errorContainer(), builder.build());
    }

    public final DynamicColor errorDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "error_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(6);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda6(7);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(18);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(8);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(19);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return builder.build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final Optional getErrorPalette(Variant variant, Hct hct, boolean z, double d) {
        double piecewiseValue = DynamicScheme.getPiecewiseValue(hct, new double[]{0.0d, 3.0d, 13.0d, 23.0d, 33.0d, 43.0d, 153.0d, 273.0d, 360.0d}, new double[]{12.0d, 22.0d, 32.0d, 12.0d, 22.0d, 32.0d, 22.0d, 12.0d});
        int iOrdinal = variant.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? super.getErrorPalette(variant, hct, z, d) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 64.0d)) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 80.0d)) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 60.0d)) : Optional.of(TonalPalette.fromHueAndChroma(piecewiseValue, 50.0d));
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final Hct getHct(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        TonalPalette tonalPalette = (TonalPalette) dynamicColor.palette.apply(dynamicScheme);
        double tone = getTone(dynamicScheme, dynamicColor);
        double d = tonalPalette.hue;
        Function function = dynamicColor.chromaMultiplier;
        return Hct.from(d, tonalPalette.chroma * (function == null ? 1.0d : ((Double) function.apply(dynamicScheme)).doubleValue()), tone);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final TonalPalette getNeutralPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            return TonalPalette.fromHueAndChroma(hct.hue, 1.4d);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.hue, 5.0d);
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                return super.getNeutralPalette(variant, hct, z, d);
            }
            return TonalPalette.fromHueAndChroma(getExpressiveNeutralHue(hct), z ? Hct.isYellow(getExpressiveNeutralHue(hct)) ? 6 : 14 : 18);
        }
        double vibrantNeutralHue = getVibrantNeutralHue(hct);
        getVibrantNeutralHue(hct);
        return TonalPalette.fromHueAndChroma(vibrantNeutralHue, 28.0d);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final TonalPalette getNeutralVariantPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            return TonalPalette.fromHueAndChroma(hct.hue, 1.4d * 2.2d);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.hue, ((double) 5) * 1.7d);
        }
        if (iOrdinal == 3) {
            double vibrantNeutralHue = getVibrantNeutralHue(hct);
            getVibrantNeutralHue(hct);
            return TonalPalette.fromHueAndChroma(vibrantNeutralHue, 36.120000000000005d);
        }
        if (iOrdinal != 4) {
            return super.getNeutralVariantPalette(variant, hct, z, d);
        }
        double expressiveNeutralHue = getExpressiveNeutralHue(hct);
        return TonalPalette.fromHueAndChroma(expressiveNeutralHue, ((double) (z ? Hct.isYellow(getExpressiveNeutralHue(hct)) ? 6 : 14 : 18)) * ((expressiveNeutralHue < 105.0d || expressiveNeutralHue >= 125.0d) ? 2.3d : 1.6d));
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final TonalPalette getPrimaryPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            double d2 = hct.hue;
            return TonalPalette.fromHueAndChroma(d2, Hct.isBlue(d2) ? 12 : 8);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.hue, z ? 26.0d : 32.0d);
        }
        if (iOrdinal == 3) {
            return TonalPalette.fromHueAndChroma(hct.hue, 74.0d);
        }
        if (iOrdinal != 4) {
            return super.getPrimaryPalette(variant, hct, z, d);
        }
        return TonalPalette.fromHueAndChroma(hct.hue, z ? 36 : 48);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final TonalPalette getSecondaryPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        if (iOrdinal == 1) {
            double d2 = hct.hue;
            return TonalPalette.fromHueAndChroma(d2, Hct.isBlue(d2) ? 6 : 4);
        }
        if (iOrdinal == 2) {
            return TonalPalette.fromHueAndChroma(hct.hue, 16.0d);
        }
        if (iOrdinal == 3) {
            return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d}), 56.0d);
        }
        if (iOrdinal != 4) {
            return super.getSecondaryPalette(variant, hct, z, d);
        }
        return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-160.0d, 155.0d, -100.0d, 96.0d, -96.0d, -156.0d, -165.0d, -160.0d}), z ? 16 : 24);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final TonalPalette getTertiaryPalette(Variant variant, Hct hct, boolean z, double d) {
        int iOrdinal = variant.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? super.getTertiaryPalette(variant, hct, z, d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-165.0d, 160.0d, -105.0d, 101.0d, -101.0d, -160.0d, -170.0d, -165.0d}), 48.0d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 71.0d, 105.0d, 140.0d, 161.0d, 253.0d, 333.0d, 360.0d}, new double[]{-72.0d, 35.0d, 24.0d, -24.0d, 62.0d, 50.0d, 62.0d, -72.0d}), 56.0d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 20.0d, 71.0d, 161.0d, 333.0d, 360.0d}, new double[]{-40.0d, 48.0d, -32.0d, 40.0d, -32.0d}), 28.0d) : TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 38.0d, 105.0d, 161.0d, 204.0d, 278.0d, 333.0d, 360.0d}, new double[]{-32.0d, 26.0d, 10.0d, -39.0d, 24.0d, -15.0d, -32.0d}), 20.0d);
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final double getTone(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        Function function;
        Function function2 = dynamicColor.toneDeltaPair;
        boolean z = dynamicColor.isBackground;
        String str = dynamicColor.name;
        ToneDeltaPair toneDeltaPair = function2 == null ? null : (ToneDeltaPair) function2.apply(dynamicScheme);
        if (toneDeltaPair != null) {
            double d = toneDeltaPair.delta;
            DynamicColor dynamicColor2 = toneDeltaPair.roleA;
            DynamicColor dynamicColor3 = toneDeltaPair.roleB;
            TonePolarity tonePolarity = toneDeltaPair.polarity;
            ToneDeltaPair.DeltaConstraint deltaConstraint = toneDeltaPair.constraint;
            if (tonePolarity == TonePolarity.DARKER || ((tonePolarity == TonePolarity.RELATIVE_LIGHTER && dynamicScheme.isDark) || (tonePolarity == TonePolarity.RELATIVE_DARKER && !dynamicScheme.isDark))) {
                d = -d;
            }
            boolean zEquals = str.equals(dynamicColor2.name);
            DynamicColor dynamicColor4 = zEquals ? dynamicColor2 : dynamicColor3;
            if (zEquals) {
                dynamicColor2 = dynamicColor3;
            }
            double dDoubleValue = ((Double) dynamicColor4.tone.apply(dynamicScheme)).doubleValue();
            double tone = dynamicColor2.getTone(dynamicScheme);
            double d2 = dynamicScheme.contrastLevel;
            double d3 = d * ((double) (zEquals ? 1 : -1));
            int iOrdinal = deltaConstraint.ordinal();
            if (iOrdinal == 0) {
                dDoubleValue = MathUtils.clampDouble(0.0d, 100.0d, tone + d3);
            } else if (iOrdinal == 1) {
                dDoubleValue = d3 > 0.0d ? MathUtils.clampDouble(0.0d, 100.0d, MathUtils.clampDouble(tone, tone + d3, dDoubleValue)) : MathUtils.clampDouble(0.0d, 100.0d, MathUtils.clampDouble(tone + d3, tone, dDoubleValue));
            } else if (iOrdinal == 2) {
                dDoubleValue = d3 > 0.0d ? MathUtils.clampDouble(tone + d3, 100.0d, dDoubleValue) : MathUtils.clampDouble(0.0d, tone + d3, dDoubleValue);
            }
            double dForegroundTone = dDoubleValue;
            Function function3 = dynamicColor.background;
            if (function3 != null && dynamicColor.contrastCurve != null) {
                DynamicColor dynamicColor5 = (DynamicColor) function3.apply(dynamicScheme);
                ContrastCurve contrastCurve = (ContrastCurve) dynamicColor.contrastCurve.apply(dynamicScheme);
                if (dynamicColor5 != null && contrastCurve != null) {
                    double tone2 = ColorSpecs.get(dynamicScheme.specVersion).getTone(dynamicScheme, dynamicColor5);
                    double d4 = contrastCurve.get(d2);
                    if (Contrast.ratioOfTones(tone2, dForegroundTone) < d4 || d2 < 0.0d) {
                        dForegroundTone = DynamicColor.foregroundTone(tone2, d4);
                    }
                }
            }
            double d5 = dForegroundTone;
            return (!z || str.endsWith("_fixed_dim")) ? d5 : d5 >= 57.0d ? MathUtils.clampDouble(65.0d, 100.0d, d5) : MathUtils.clampDouble(0.0d, 49.0d, d5);
        }
        double dDoubleValue2 = ((Double) dynamicColor.tone.apply(dynamicScheme)).doubleValue();
        Function function4 = dynamicColor.background;
        if (function4 == null || function4.apply(dynamicScheme) == null || (function = dynamicColor.contrastCurve) == null || function.apply(dynamicScheme) == null) {
            return dDoubleValue2;
        }
        double tone3 = ((DynamicColor) dynamicColor.background.apply(dynamicScheme)).getTone(dynamicScheme);
        ColorSpec$SpecVersion colorSpec$SpecVersion = dynamicScheme.specVersion;
        double d6 = dynamicScheme.contrastLevel;
        double d7 = ((ContrastCurve) dynamicColor.contrastCurve.apply(dynamicScheme)).get(d6);
        if (Contrast.ratioOfTones(tone3, dDoubleValue2) < d7 || d6 < 0.0d) {
            dDoubleValue2 = DynamicColor.foregroundTone(tone3, d7);
        }
        double dClampDouble = dDoubleValue2;
        if (z && !str.endsWith("_fixed_dim")) {
            dClampDouble = dClampDouble >= 57.0d ? MathUtils.clampDouble(65.0d, 100.0d, dClampDouble) : MathUtils.clampDouble(0.0d, 49.0d, dClampDouble);
        }
        double d8 = dClampDouble;
        Function function5 = dynamicColor.secondBackground;
        if (function5 != null && function5.apply(dynamicScheme) != null) {
            DynamicColor dynamicColor6 = (DynamicColor) dynamicColor.background.apply(dynamicScheme);
            dynamicColor6.getClass();
            double tone4 = ColorSpecs.get(colorSpec$SpecVersion).getTone(dynamicScheme, dynamicColor6);
            DynamicColor dynamicColor7 = (DynamicColor) dynamicColor.secondBackground.apply(dynamicScheme);
            dynamicColor7.getClass();
            double tone5 = ColorSpecs.get(colorSpec$SpecVersion).getTone(dynamicScheme, dynamicColor7);
            double dMax = Math.max(tone4, tone5);
            double dMin = Math.min(tone4, tone5);
            if (Contrast.ratioOfTones(dMax, d8) < d7 || Contrast.ratioOfTones(dMin, d8) < d7) {
                double dLighter = Contrast.lighter(dMax, d7);
                double dDarker = Contrast.darker(dMin, d7);
                ArrayList arrayList = new ArrayList();
                if (dLighter != -1.0d) {
                    arrayList.add(Double.valueOf(dLighter));
                }
                if (dDarker != -1.0d) {
                    arrayList.add(Double.valueOf(dDarker));
                }
                if (DynamicColor.tonePrefersLightForeground(tone4) || DynamicColor.tonePrefersLightForeground(tone5)) {
                    if (dLighter < 0.0d) {
                        return 100.0d;
                    }
                    return dLighter;
                }
                if (arrayList.size() == 1) {
                    return ((Double) arrayList.get(0)).doubleValue();
                }
                if (dDarker < 0.0d) {
                    return 0.0d;
                }
                return dDarker;
            }
        }
        return d8;
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor inverseOnSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "inverse_on_surface";
        int i = 2;
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(i);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(i);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(3);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.inverseOnSurface(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor inversePrimary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "inverse_primary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(9);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda10(10);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(4);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(11);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.inversePrimary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor inverseSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "inverse_surface";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(24);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(25);
        builder.isBackground = true;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.inverseSurface(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onBackground() {
        DynamicColor.Builder builder = onSurface().toBuilder();
        builder.name = "on_background";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onBackground(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onError() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_error";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(7);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(17);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(9);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onError(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onErrorContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_error_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(7);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(3);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(8);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onErrorContainer(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onPrimary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(23);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(13);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(8);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onPrimary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onPrimaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(10);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(18);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(11);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onPrimaryContainer(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onPrimaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary_fixed";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(1);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(29);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(2);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onPrimaryFixed(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onPrimaryFixedVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary_fixed_variant";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(27);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(11);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(28);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onPrimaryFixedVariant(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onSecondary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(18);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(25);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(19);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onSecondary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onSecondaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(25);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(10);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(26);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onSecondaryContainer(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onSecondaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary_fixed";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(2);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(14);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(3);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onSecondaryFixed(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onSecondaryFixedVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary_fixed_variant";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(29);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(12);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(1);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onSecondaryFixedVariant(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_surface";
        int i = 0;
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(i);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda2;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda3(i);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(i);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(26);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onSurface(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onSurfaceVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_surface_variant";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(14);
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda3(15);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(5);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(16);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onSurfaceVariant(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onTertiary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(22);
        int i = 1;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(i);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(i);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onTertiary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onTertiaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(12);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(22);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(13);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onTertiaryContainer(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onTertiaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary_fixed";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(19);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(7);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda10(20);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onTertiaryFixed(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor onTertiaryFixedVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary_fixed_variant";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(20);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(26);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(21);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.onTertiaryFixedVariant(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor outline() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "outline";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(11);
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda3(12);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(4);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(13);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.outline(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor outlineVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "outline_variant";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(6);
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda3(7);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(1);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(8);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.outlineVariant(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(16);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(23);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(25);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        int i = 26;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(i);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.primary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(2);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda6(3);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(14);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(15);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(4);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.primaryContainer(), builder.build());
    }

    public final DynamicColor primaryDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(24);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda3(25);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(10);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(27);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(11);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return builder.build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_fixed";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(9);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(2);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda4;
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(3);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda42;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(10);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.primaryFixed(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor primaryFixedDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_fixed_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(20);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(6);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda4;
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(7);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.primaryFixedDim(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(28);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda3(29);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(12);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(1);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(13);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.secondary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_container";
        int i = 27;
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(i);
        int i2 = 28;
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(i2);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(i);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(i2);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(29);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.secondaryContainer(), builder.build());
    }

    public final DynamicColor secondaryDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(21);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda3(22);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(8);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda3(23);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(9);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return builder.build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_fixed";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(15);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(21);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda2;
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(22);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(17);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.secondaryFixed(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor secondaryFixedDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_fixed_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(18);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(5);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda2;
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(6);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.secondaryFixedDim(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(21);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(22);
        builder.isBackground = true;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surface(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceBright() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_bright";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(3);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda3(4);
        builder.isBackground = true;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda3(5);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceBright(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(23);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda10(0);
        builder.isBackground = true;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda10(17);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceContainer(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceContainerHigh() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_high";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda3(17);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda3(18);
        builder.isBackground = true;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda3(19);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceContainerHigh(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceContainerHighest() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_highest";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(14);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda10(15);
        builder.isBackground = true;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda10(16);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceContainerHighest(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceContainerLow() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_low";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(4);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda10(5);
        builder.isBackground = true;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda10(6);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceContainerLow(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceContainerLowest() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_lowest";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda10(12);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda10(13);
        builder.isBackground = true;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceContainerLowest(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(0);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda6(9);
        builder.isBackground = true;
        builder.chromaMultiplier = new ColorSpec2025$$ExternalSyntheticLambda6(16);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceDim(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceTint() {
        DynamicColor.Builder builder = primary().toBuilder();
        builder.name = "surface_tint";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceTint(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor surfaceVariant() {
        DynamicColor.Builder builder = surfaceContainerHighest().toBuilder();
        builder.name = "surface_variant";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.surfaceVariant(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(4);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(5);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(15);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(6);
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(16);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.tertiary(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_container";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda1(18);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda1(19);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda2 = new ColorSpec2025$$ExternalSyntheticLambda2(23);
        colorSpec2025$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda2;
        ColorSpec2025$$ExternalSyntheticLambda2 colorSpec2025$$ExternalSyntheticLambda22 = new ColorSpec2025$$ExternalSyntheticLambda2(24);
        colorSpec2025$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda1(20);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.tertiaryContainer(), builder.build());
    }

    public final DynamicColor tertiaryDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(14);
        builder.tone = new ColorSpec2025$$ExternalSyntheticLambda6(15);
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(23);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda4;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(17);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(24);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return builder.build();
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_fixed";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(10);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(20);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda4;
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(21);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2025$$ExternalSyntheticLambda42;
        builder.contrastCurve = new ColorSpec2025$$ExternalSyntheticLambda6(11);
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.tertiaryFixed(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor tertiaryFixedDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_fixed_dim";
        builder.palette = new ColorSpec2025$$ExternalSyntheticLambda6(5);
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda4 = new ColorSpec2025$$ExternalSyntheticLambda4(16);
        colorSpec2025$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2025$$ExternalSyntheticLambda4;
        builder.isBackground = true;
        ColorSpec2025$$ExternalSyntheticLambda4 colorSpec2025$$ExternalSyntheticLambda42 = new ColorSpec2025$$ExternalSyntheticLambda4(17);
        colorSpec2025$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2025$$ExternalSyntheticLambda42;
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.tertiaryFixedDim(), builder.build());
    }

    @Override // com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021
    public final DynamicColor textPrimaryInverse() {
        DynamicColor.Builder builder = inverseOnSurface().toBuilder();
        builder.name = "text_primary_inverse";
        return ColorSpec2025$$ExternalSyntheticOutline0.m(super.textPrimaryInverse(), builder.build());
    }

    public static double tMaxC(TonalPalette tonalPalette) {
        return tMaxC(tonalPalette, 0.0d, 100.0d, 1.0d);
    }
}
