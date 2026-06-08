package com.google.ux.material.libmonet.dynamiccolor;

import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticLambda22;
import com.google.ux.material.libmonet.dislike.DislikeAnalyzer;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.temperature.TemperatureCache;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ColorSpec2021 {
    public static boolean isFidelity(DynamicScheme dynamicScheme) {
        Variant variant = dynamicScheme.variant;
        return variant == Variant.FIDELITY || variant == Variant.CONTENT;
    }

    public static boolean isMonochrome(DynamicScheme dynamicScheme) {
        return dynamicScheme.variant == Variant.MONOCHROME;
    }

    public DynamicColor background() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "background";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(21);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(22);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor controlActivated() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "control_activated";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(2);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(3);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor controlNormal() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "control_normal";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(2);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(3);
        return builder.build();
    }

    public DynamicColor error() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "error";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(14);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(15);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(16);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(12);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public DynamicColor errorContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "error_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(2);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(3);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(4);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(7);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public Optional getErrorPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return Optional.empty();
            default:
                throw new RuntimeException(null, null);
        }
    }

    public Hct getHct(DynamicScheme dynamicScheme, DynamicColor dynamicColor) {
        double tone = getTone(dynamicScheme, dynamicColor);
        TonalPalette tonalPalette = (TonalPalette) dynamicColor.palette.apply(dynamicScheme);
        return Hct.from(tonalPalette.hue, tonalPalette.chroma, tone);
    }

    public TonalPalette getNeutralPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.hue, 2.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.hue, 6.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(hct.hue, 10.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.hue + 15.0d), 8.0d);
            case 5:
            case 6:
                return TonalPalette.fromHueAndChroma(hct.hue, hct.chroma / 8.0d);
            case 7:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(hct.hue, 10.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    public TonalPalette getNeutralVariantPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.hue, 2.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.hue, 8.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(hct.hue, 12.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.hue + 15.0d), 12.0d);
            case 5:
                return TonalPalette.fromHueAndChroma(hct.hue, (hct.chroma / 8.0d) + 4.0d);
            case 6:
                return TonalPalette.fromHueAndChroma(hct.hue, (hct.chroma / 8.0d) + 4.0d);
            case 7:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(hct.hue, 16.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    public TonalPalette getPrimaryPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.hue, 12.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.hue, 36.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(hct.hue, 200.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.hue + 240.0d), 40.0d);
            case 5:
            case 6:
                return TonalPalette.fromHueAndChroma(hct.hue, hct.chroma);
            case 7:
                return TonalPalette.fromHueAndChroma(hct.hue, 48.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.hue - 50.0d), 48.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    public TonalPalette getSecondaryPalette(Variant variant, Hct hct, boolean z, double d) {
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.hue, 8.0d);
            case 2:
                return TonalPalette.fromHueAndChroma(hct.hue, 16.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d}), 24.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d}), 24.0d);
            case 5:
            case 6:
                double d2 = hct.hue;
                double d3 = hct.chroma;
                return TonalPalette.fromHueAndChroma(d2, Math.max(d3 - 32.0d, d3 * 0.5d));
            case 7:
                return TonalPalette.fromHueAndChroma(hct.hue, 16.0d);
            case 8:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.hue - 50.0d), 36.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    public TonalPalette getTertiaryPalette(Variant variant, Hct hct, boolean z, double d) {
        double d2;
        double dAbs = 0.0d;
        switch (variant.ordinal()) {
            case 0:
                return TonalPalette.fromHueAndChroma(hct.hue, 0.0d);
            case 1:
                return TonalPalette.fromHueAndChroma(hct.hue, 16.0d);
            case 2:
            case 7:
                return TonalPalette.fromHueAndChroma(MathUtils.sanitizeDegreesDouble(hct.hue + 60.0d), 24.0d);
            case 3:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d}), 32.0d);
            case 4:
                return TonalPalette.fromHueAndChroma(DynamicScheme.getRotatedHue(hct, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d}), 32.0d);
            case 5:
                TemperatureCache temperatureCache = new TemperatureCache(hct);
                Hct hct2 = temperatureCache.precomputedComplement;
                if (hct2 == null) {
                    double d3 = ((Hct) temperatureCache.getHctsByTemp().get(0)).hue;
                    double dDoubleValue = ((Double) temperatureCache.getTempsByHct().get((Hct) temperatureCache.getHctsByTemp().get(0))).doubleValue();
                    double d4 = temperatureCache.getWarmest().hue;
                    double dDoubleValue2 = ((Double) temperatureCache.getTempsByHct().get(temperatureCache.getWarmest())).doubleValue() - dDoubleValue;
                    double d5 = hct.hue;
                    boolean z2 = d3 >= d4 ? d3 <= d5 || d5 <= d4 : d3 <= d5 && d5 <= d4;
                    double d6 = z2 ? d4 : d3;
                    if (!z2) {
                        d3 = d4;
                    }
                    Hct hct3 = (Hct) temperatureCache.getHctsByHue().get((int) Math.round(hct.hue));
                    double relativeTemperature = 1.0d - temperatureCache.getRelativeTemperature(hct);
                    double d7 = 1000.0d;
                    while (dAbs <= 360.0d) {
                        double dSanitizeDegreesDouble = MathUtils.sanitizeDegreesDouble((1.0d * dAbs) + d6);
                        if (d6 >= d3 ? d6 <= dSanitizeDegreesDouble || dSanitizeDegreesDouble <= d3 : d6 <= dSanitizeDegreesDouble && dSanitizeDegreesDouble <= d3) {
                            d2 = d3;
                            Hct hct4 = (Hct) temperatureCache.getHctsByHue().get((int) Math.round(dSanitizeDegreesDouble));
                            double dAbs2 = Math.abs(relativeTemperature - ((((Double) temperatureCache.getTempsByHct().get(hct4)).doubleValue() - dDoubleValue) / dDoubleValue2));
                            if (dAbs2 < d7) {
                                hct3 = hct4;
                                d7 = dAbs2;
                            }
                        } else {
                            d2 = d3;
                        }
                        dAbs += 1.0d;
                        d3 = d2;
                    }
                    temperatureCache.precomputedComplement = hct3;
                    hct2 = hct3;
                }
                Hct hctFixIfDisliked = DislikeAnalyzer.fixIfDisliked(hct2);
                return new TonalPalette(hctFixIfDisliked.hue, hctFixIfDisliked.chroma, hctFixIfDisliked);
            case 6:
                TemperatureCache temperatureCache2 = new TemperatureCache(hct);
                int iRound = (int) Math.round(hct.hue);
                Hct hct5 = (Hct) temperatureCache2.getHctsByHue().get(iRound);
                double relativeTemperature2 = temperatureCache2.getRelativeTemperature(hct5);
                ArrayList arrayList = new ArrayList();
                arrayList.add(hct5);
                double dAbs3 = 0.0d;
                int i = 0;
                while (i < 360) {
                    int i2 = (iRound + i) % 360;
                    if (i2 < 0) {
                        i2 += 360;
                    }
                    double relativeTemperature3 = temperatureCache2.getRelativeTemperature((Hct) temperatureCache2.getHctsByHue().get(i2));
                    dAbs3 += Math.abs(relativeTemperature3 - relativeTemperature2);
                    i++;
                    relativeTemperature2 = relativeTemperature3;
                }
                int i3 = 6;
                double d8 = dAbs3 / ((double) 6);
                double relativeTemperature4 = temperatureCache2.getRelativeTemperature(hct5);
                int i4 = 1;
                while (true) {
                    if (arrayList.size() < i3) {
                        int i5 = (iRound + i4) % 360;
                        if (i5 < 0) {
                            i5 += 360;
                        }
                        Hct hct6 = (Hct) temperatureCache2.getHctsByHue().get(i5);
                        double relativeTemperature5 = temperatureCache2.getRelativeTemperature(hct6);
                        dAbs += Math.abs(relativeTemperature5 - relativeTemperature4);
                        boolean z3 = dAbs >= ((double) arrayList.size()) * d8;
                        int i6 = 1;
                        while (z3 && arrayList.size() < i3) {
                            arrayList.add(hct6);
                            z3 = dAbs >= ((double) (arrayList.size() + i6)) * d8;
                            i6++;
                            i3 = 6;
                        }
                        i4++;
                        if (i4 > 360) {
                            while (arrayList.size() < 6) {
                                arrayList.add(hct6);
                            }
                        } else {
                            relativeTemperature4 = relativeTemperature5;
                            i3 = 6;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(hct);
                int iFloor = (int) Math.floor((((double) 3) - 1.0d) / 2.0d);
                for (int i7 = 1; i7 < iFloor + 1; i7++) {
                    int size = 0 - i7;
                    while (size < 0) {
                        size += arrayList.size();
                    }
                    if (size >= arrayList.size()) {
                        size %= arrayList.size();
                    }
                    arrayList2.add(0, (Hct) arrayList.get(size));
                }
                int i8 = 3 - iFloor;
                for (int i9 = 1; i9 < i8; i9++) {
                    int size2 = i9;
                    while (size2 < 0) {
                        size2 += arrayList.size();
                    }
                    if (size2 >= arrayList.size()) {
                        size2 %= arrayList.size();
                    }
                    arrayList2.add((Hct) arrayList.get(size2));
                }
                Hct hctFixIfDisliked2 = DislikeAnalyzer.fixIfDisliked((Hct) arrayList2.get(2));
                return new TonalPalette(hctFixIfDisliked2.hue, hctFixIfDisliked2.chroma, hctFixIfDisliked2);
            case 8:
                return TonalPalette.fromHueAndChroma(hct.hue, 36.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double getTone(com.google.ux.material.libmonet.dynamiccolor.DynamicScheme r35, com.google.ux.material.libmonet.dynamiccolor.DynamicColor r36) {
        /*
            Method dump skipped, instruction units count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021.getTone(com.google.ux.material.libmonet.dynamiccolor.DynamicScheme, com.google.ux.material.libmonet.dynamiccolor.DynamicColor):double");
    }

    public DynamicColor inverseOnSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "inverse_on_surface";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(13);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(14);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(23);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(15);
        return builder.build();
    }

    public DynamicColor inversePrimary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "inverse_primary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(4);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(5);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(9);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda37;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda6(6);
        return builder.build();
    }

    public DynamicColor inverseSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "inverse_surface";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(4);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(5);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor onBackground() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_background";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(21);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(22);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(11);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda37;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda6(24);
        return builder.build();
    }

    public DynamicColor onError() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_error";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(4);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(5);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(19);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(6);
        return builder.build();
    }

    public DynamicColor onErrorContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_error_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(11);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(12);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(10);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda37;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda6(14);
        return builder.build();
    }

    public DynamicColor onPrimary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(17);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(27);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(8);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(0);
        return builder.build();
    }

    public DynamicColor onPrimaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(23);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(15);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(16);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(24);
        return builder.build();
    }

    public DynamicColor onPrimaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary_fixed";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(6);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(7);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(0);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda37;
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda372 = new ColorSpec2021$$ExternalSyntheticLambda37(1);
        colorSpec2021$$ExternalSyntheticLambda372.f$0 = this;
        VarHandle.storeStoreFence();
        builder.secondBackground = colorSpec2021$$ExternalSyntheticLambda372;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(8);
        return builder.build();
    }

    public DynamicColor onPrimaryFixedVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_primary_fixed_variant";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(17);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(18);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(13);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(14);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.secondBackground = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(19);
        return builder.build();
    }

    public DynamicColor onSecondary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(28);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(29);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(13);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda37;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda9(1);
        return builder.build();
    }

    public DynamicColor onSecondaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(11);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(21);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(22);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(12);
        return builder.build();
    }

    public DynamicColor onSecondaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary_fixed";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(7);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(3);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(9);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(10);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.secondBackground = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(8);
        return builder.build();
    }

    public DynamicColor onSecondaryFixedVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_secondary_fixed_variant";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(27);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(28);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(17);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(18);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.secondBackground = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(1);
        return builder.build();
    }

    public DynamicColor onSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_surface";
        int i = 0;
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(i);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(i);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(i);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(i);
        return builder.build();
    }

    public DynamicColor onSurfaceVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_surface_variant";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(22);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(29);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(10);
        return builder.build();
    }

    public DynamicColor onTertiary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(23);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(24);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(6);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda0(25);
        return builder.build();
    }

    public DynamicColor onTertiaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(16);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(24);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(25);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(18);
        return builder.build();
    }

    public DynamicColor onTertiaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary_fixed";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(6);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(7);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(1);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(2);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.secondBackground = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda0(8);
        return builder.build();
    }

    public DynamicColor onTertiaryFixedVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_tertiary_fixed_variant";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(13);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(14);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(4);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(5);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.secondBackground = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda0(15);
        return builder.build();
    }

    public DynamicColor outline() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "outline";
        int i = 0;
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(i);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(13);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(i);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda6(23);
        return builder.build();
    }

    public DynamicColor outlineVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "outline_variant";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(24);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(25);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(26);
        return builder.build();
    }

    public DynamicColor primary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(29);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(1);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(2);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(28);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public DynamicColor primaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(18);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(4);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2021$$ExternalSyntheticLambda37;
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(19);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda372 = new ColorSpec2021$$ExternalSyntheticLambda37(5);
        colorSpec2021$$ExternalSyntheticLambda372.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda372;
        return builder.build();
    }

    public DynamicColor primaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_fixed";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(3);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(4);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(5);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(29);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public DynamicColor primaryFixedDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "primary_fixed_dim";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(14);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(15);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(16);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(3);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda37;
        return builder.build();
    }

    public DynamicColor secondary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(11);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(12);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(13);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(2);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda37;
        return builder.build();
    }

    public DynamicColor secondaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(17);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(26);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2021$$ExternalSyntheticLambda2;
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda22;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(23);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda23 = new ColorSpec2021$$ExternalSyntheticLambda2(27);
        colorSpec2021$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda23;
        return builder.build();
    }

    public DynamicColor secondaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_fixed";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(7);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(8);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda1(9);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(20);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public DynamicColor secondaryFixedDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "secondary_fixed_dim";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(28);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(29);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda6(1);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(8);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda37;
        return builder.build();
    }

    public DynamicColor surface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(20);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(21);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceBright() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_bright";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(27);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(28);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(9);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(10);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceContainerHigh() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_high";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(17);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda3(26);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceContainerHighest() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_highest";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda1(21);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda1(22);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceContainerLow() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_low";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(25);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(26);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceContainerLowest() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_container_lowest";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(19);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(20);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_dim";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda9(0);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(9);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceTint() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_tint";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(29);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(1);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor surfaceVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "surface_variant";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(26);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(28);
        builder.isBackground = true;
        return builder.build();
    }

    public DynamicColor tertiary() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(10);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(11);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda0(12);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(3);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public DynamicColor tertiaryContainer() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_container";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda3(25);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(6);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.tone = colorSpec2021$$ExternalSyntheticLambda37;
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda3(27);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda372 = new ColorSpec2021$$ExternalSyntheticLambda37(7);
        colorSpec2021$$ExternalSyntheticLambda372.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda372;
        return builder.build();
    }

    public DynamicColor tertiaryFixed() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_fixed";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda6(25);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda6(26);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda6(27);
        ColorSpec2021$$ExternalSyntheticLambda37 colorSpec2021$$ExternalSyntheticLambda37 = new ColorSpec2021$$ExternalSyntheticLambda37(12);
        colorSpec2021$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda37;
        return builder.build();
    }

    public DynamicColor tertiaryFixedDim() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "tertiary_fixed_dim";
        int i = 11;
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(i);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(12);
        builder.isBackground = true;
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda2 = new ColorSpec2021$$ExternalSyntheticLambda2(0);
        colorSpec2021$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = colorSpec2021$$ExternalSyntheticLambda2;
        builder.contrastCurve = new ColorSpec2021$$ExternalSyntheticLambda14(13);
        ColorSpec2021$$ExternalSyntheticLambda2 colorSpec2021$$ExternalSyntheticLambda22 = new ColorSpec2021$$ExternalSyntheticLambda2(i);
        colorSpec2021$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = colorSpec2021$$ExternalSyntheticLambda22;
        return builder.build();
    }

    public DynamicColor textPrimaryInverse() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "text_primary_inverse";
        builder.palette = new ColorSpec2021$$ExternalSyntheticLambda9(2);
        builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(1);
        return builder.build();
    }
}
