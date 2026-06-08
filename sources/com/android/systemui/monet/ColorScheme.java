package com.android.systemui.monet;

import android.app.WallpaperColors;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec$SpecVersion;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec2021;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpecs;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.Variant;
import com.google.ux.material.libmonet.hct.Cam16;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.hct.ViewingConditions;
import com.google.ux.material.libmonet.scheme.SchemeContent;
import com.google.ux.material.libmonet.scheme.SchemeExpressive;
import com.google.ux.material.libmonet.scheme.SchemeFruitSalad;
import com.google.ux.material.libmonet.scheme.SchemeMonochrome;
import com.google.ux.material.libmonet.scheme.SchemeNeutral;
import com.google.ux.material.libmonet.scheme.SchemeRainbow;
import com.google.ux.material.libmonet.scheme.SchemeTonalSpot;
import com.google.ux.material.libmonet.scheme.SchemeVibrant;
import com.google.ux.material.libmonet.utils.ColorUtils;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorScheme {
    public final TonalPalette mAccent1;
    public final TonalPalette mAccent2;
    public final TonalPalette mAccent3;
    public final DynamicScheme mMaterialScheme;
    public final TonalPalette mNeutral1;
    public final TonalPalette mNeutral2;
    public final int mSeed;
    public final int mStyle;

    public ColorScheme(int i, boolean z, int i2, double d) {
        DynamicScheme schemeNeutral;
        this.mSeed = i;
        this.mStyle = i2;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        int i3 = i & 255;
        double dLinearized = ColorUtils.linearized((16711680 & i) >> 16);
        double dLinearized2 = ColorUtils.linearized((65280 & i) >> 8);
        double dLinearized3 = ColorUtils.linearized(i3);
        double d2 = (0.18051042d * dLinearized3) + (0.35762064d * dLinearized2) + (0.41233895d * dLinearized);
        double d3 = (0.0722d * dLinearized3) + (0.7152d * dLinearized2) + (0.2126d * dLinearized);
        double d4 = (dLinearized3 * 0.95034478d) + (dLinearized2 * 0.11916382d) + (dLinearized * 0.01932141d);
        double[][] dArr = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d5 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d6 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        double d7 = (d4 * dArr4[2]) + (d3 * dArr4[1]) + (d2 * dArr4[0]);
        double[] dArr5 = viewingConditions.rgbD;
        double d8 = viewingConditions.c;
        double d9 = viewingConditions.aw;
        double d10 = dArr5[0] * d5;
        double d11 = dArr5[1] * d6;
        double d12 = dArr5[2] * d7;
        double d13 = viewingConditions.fl;
        double dPow = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d10, d13, 100.0d), 0.42d);
        double dPow2 = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d11, d13, 100.0d), 0.42d);
        double dPow3 = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d12, d13, 100.0d), 0.42d);
        double dM$1 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d10, 400.0d, dPow) / (dPow + 27.13d);
        double dM$12 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d11, 400.0d, dPow2) / (dPow2 + 27.13d);
        double dM$13 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d12, 400.0d, dPow3) / (dPow3 + 27.13d);
        double d14 = ((((-12.0d) * dM$12) + (dM$1 * 11.0d)) + dM$13) / 11.0d;
        double dM$14 = CubicBezierEasing$$ExternalSyntheticOutline0.m$1(dM$13, 2.0d, dM$1 + dM$12, 9.0d);
        double d15 = dM$12 * 20.0d;
        double dM = CubicBezierEasing$$ExternalSyntheticOutline0.m(dM$13, 21.0d, (dM$1 * 20.0d) + d15, 20.0d);
        double d16 = (((dM$1 * 40.0d) + d15) + dM$13) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(dM$14, d14));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double radians = Math.toRadians(degrees);
        double dPow4 = (Math.pow((d16 * viewingConditions.nbb) / d9, viewingConditions.z * d8) * 100.0d) / 100.0d;
        Math.sqrt(dPow4);
        double dPow5 = Math.pow((Math.hypot(d14, dM$14) * (((((Math.cos(Math.toRadians(degrees < 20.14d ? degrees + 360.0d : degrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.nc) * viewingConditions.ncb)) / (dM + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
        double dSqrt = Math.sqrt(dPow4) * dPow5;
        double d17 = viewingConditions.flRoot * dSqrt;
        Math.sqrt((dPow5 * d8) / (d9 + 4.0d));
        Math.log1p(d17 * 0.0228d);
        Math.cos(radians);
        Math.sin(radians);
        ColorUtils.labF(MathUtils.matrixMultiply(new double[]{ColorUtils.linearized(ColorUtils.redFromArgb(i)), ColorUtils.linearized(ColorUtils.greenFromArgb(i)), ColorUtils.linearized(i3)}, ColorUtils.SRGB_TO_XYZ)[1] / 100.0d);
        int i4 = -14979341;
        if (i != 0 && (i2 == 6 || dSqrt >= 5.0d)) {
            i4 = i;
        }
        Hct hct = new Hct(i4);
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.PHONE;
        ColorSpec$SpecVersion colorSpec$SpecVersion = ColorSpec$SpecVersion.SPEC_2025;
        double d18 = hct.chroma;
        double d19 = hct.hue;
        switch (i2) {
            case 0:
                ColorSpec2021 colorSpec2021 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant = Variant.NEUTRAL;
                schemeNeutral = new SchemeNeutral(hct, variant, z, d, platform2, colorSpec$SpecVersion, colorSpec2021.getPrimaryPalette(variant, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant, hct, z, d));
                break;
            case 1:
                ColorSpec2021 colorSpec20212 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant2 = Variant.TONAL_SPOT;
                schemeNeutral = new SchemeTonalSpot(hct, variant2, z, d, platform2, colorSpec$SpecVersion, colorSpec20212.getPrimaryPalette(variant2, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant2, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant2, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant2, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant2, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant2, hct, z, d));
                break;
            case 2:
                ColorSpec2021 colorSpec20213 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant3 = Variant.VIBRANT;
                schemeNeutral = new SchemeVibrant(hct, variant3, z, d, platform2, colorSpec$SpecVersion, colorSpec20213.getPrimaryPalette(variant3, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant3, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant3, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant3, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant3, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant3, hct, z, d));
                break;
            case 3:
                ColorSpec2021 colorSpec20214 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant4 = Variant.EXPRESSIVE;
                schemeNeutral = new SchemeExpressive(hct, variant4, z, d, platform2, colorSpec$SpecVersion, colorSpec20214.getPrimaryPalette(variant4, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant4, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant4, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant4, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant4, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant4, hct, z, d));
                break;
            case 4:
                ColorSpec2021 colorSpec20215 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant5 = Variant.RAINBOW;
                schemeNeutral = new SchemeRainbow(hct, variant5, z, d, platform2, colorSpec$SpecVersion, colorSpec20215.getPrimaryPalette(variant5, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant5, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant5, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant5, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant5, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant5, hct, z, d));
                break;
            case 5:
                ColorSpec2021 colorSpec20216 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant6 = Variant.FRUIT_SALAD;
                schemeNeutral = new SchemeFruitSalad(hct, variant6, z, d, platform2, colorSpec$SpecVersion, colorSpec20216.getPrimaryPalette(variant6, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant6, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant6, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant6, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant6, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant6, hct, z, d));
                break;
            case 6:
                ColorSpec2021 colorSpec20217 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant7 = Variant.CONTENT;
                schemeNeutral = new SchemeContent(hct, variant7, z, d, platform2, colorSpec$SpecVersion, colorSpec20217.getPrimaryPalette(variant7, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant7, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant7, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant7, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant7, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant7, hct, z, d));
                break;
            case 7:
                ColorSpec2021 colorSpec20218 = ColorSpecs.get(colorSpec$SpecVersion);
                Variant variant8 = Variant.MONOCHROME;
                schemeNeutral = new SchemeMonochrome(hct, variant8, z, d, platform2, colorSpec$SpecVersion, colorSpec20218.getPrimaryPalette(variant8, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getSecondaryPalette(variant8, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getTertiaryPalette(variant8, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralPalette(variant8, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getNeutralVariantPalette(variant8, hct, z, d), ColorSpecs.get(colorSpec$SpecVersion).getErrorPalette(variant8, hct, z, d));
                break;
            case 8:
                schemeNeutral = new SchemeClock(hct, z, d, com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19, Double.max(d18, 20.0d)), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(10.0d + d19, MathUtils.clampDouble(17.0d, 40.0d, d18 * 0.85d)), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19 + 20.0d, Double.max(d18 + 20.0d, 50.0d)), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19, 0.0d), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19, 0.0d));
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                schemeNeutral = new SchemeClockVibrant(hct, z, d, com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19, Double.max(d18, 70.0d)), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19 + 20.0d, Double.max(d18, 70.0d)), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(60.0d + d19, Double.max(d18, 70.0d)), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19, 0.0d), com.google.ux.material.libmonet.palettes.TonalPalette.fromHueAndChroma(d19, 0.0d));
                break;
            default:
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "Unknown style: "));
        }
        this.mMaterialScheme = schemeNeutral;
        this.mAccent1 = new TonalPalette(schemeNeutral.primaryPalette);
        this.mAccent2 = new TonalPalette(schemeNeutral.secondaryPalette);
        this.mAccent3 = new TonalPalette(schemeNeutral.tertiaryPalette);
        this.mNeutral1 = new TonalPalette(schemeNeutral.neutralPalette);
        this.mNeutral2 = new TonalPalette(schemeNeutral.neutralVariantPalette);
        new TonalPalette(schemeNeutral.errorPalette);
    }

    public static int getSeedColor(WallpaperColors wallpaperColors, boolean z) {
        return ((Integer) getSeedColors(wallpaperColors, z).get(0)).intValue();
    }

    public static List getSeedColors(WallpaperColors wallpaperColors, boolean z) {
        Map map;
        double dSum = wallpaperColors.getAllColors().values().stream().mapToInt(new ColorScheme$$ExternalSyntheticLambda1()).sum();
        if (dSum == 0.0d) {
            Stream streamDistinct = wallpaperColors.getMainColors().stream().map(new ColorScheme$$ExternalSyntheticLambda0(3)).distinct();
            ColorScheme$$ExternalSyntheticLambda7 colorScheme$$ExternalSyntheticLambda7 = new ColorScheme$$ExternalSyntheticLambda7();
            colorScheme$$ExternalSyntheticLambda7.f$0 = z;
            VarHandle.storeStoreFence();
            List list = (List) streamDistinct.filter(colorScheme$$ExternalSyntheticLambda7).collect(Collectors.toList());
            return list.isEmpty() ? List.of(-14979341) : list;
        }
        Stream stream = wallpaperColors.getAllColors().entrySet().stream();
        int i = 1;
        ColorScheme$$ExternalSyntheticLambda0 colorScheme$$ExternalSyntheticLambda0 = new ColorScheme$$ExternalSyntheticLambda0(i);
        ColorScheme$$ExternalSyntheticLambda8 colorScheme$$ExternalSyntheticLambda8 = new ColorScheme$$ExternalSyntheticLambda8();
        colorScheme$$ExternalSyntheticLambda8.f$0 = dSum;
        VarHandle.storeStoreFence();
        Map map2 = (Map) stream.collect(Collectors.toMap(colorScheme$$ExternalSyntheticLambda0, colorScheme$$ExternalSyntheticLambda8));
        Map map3 = (Map) wallpaperColors.getAllColors().entrySet().stream().collect(Collectors.toMap(new ColorScheme$$ExternalSyntheticLambda0(i), new ColorScheme$$ExternalSyntheticLambda0(4)));
        ArrayList arrayList = new ArrayList(Collections.nCopies(360, Double.valueOf(0.0d)));
        for (Map.Entry entry : map2.entrySet()) {
            double dDoubleValue = ((Double) entry.getValue()).doubleValue();
            Hct hct = (Hct) map3.get(entry.getKey());
            int iRound = ((int) Math.round(hct.hue)) % 360;
            if (!z || hct.chroma > 5.0d) {
                arrayList.set(iRound, Double.valueOf(((Double) arrayList.get(iRound)).doubleValue() + dDoubleValue));
            }
        }
        Stream stream2 = wallpaperColors.getAllColors().entrySet().stream();
        ColorScheme$$ExternalSyntheticLambda0 colorScheme$$ExternalSyntheticLambda02 = new ColorScheme$$ExternalSyntheticLambda0(i);
        ColorScheme$$ExternalSyntheticLambda10 colorScheme$$ExternalSyntheticLambda10 = new ColorScheme$$ExternalSyntheticLambda10();
        colorScheme$$ExternalSyntheticLambda10.f$0 = map3;
        colorScheme$$ExternalSyntheticLambda10.f$1 = arrayList;
        VarHandle.storeStoreFence();
        Map map4 = (Map) stream2.collect(Collectors.toMap(colorScheme$$ExternalSyntheticLambda02, colorScheme$$ExternalSyntheticLambda10));
        if (z) {
            Stream stream3 = map3.entrySet().stream();
            ColorScheme$$ExternalSyntheticLambda11 colorScheme$$ExternalSyntheticLambda11 = new ColorScheme$$ExternalSyntheticLambda11();
            colorScheme$$ExternalSyntheticLambda11.f$0 = map4;
            VarHandle.storeStoreFence();
            map = (Map) stream3.filter(colorScheme$$ExternalSyntheticLambda11).collect(Collectors.toMap(new ColorScheme$$ExternalSyntheticLambda0(i), new ColorScheme$$ExternalSyntheticLambda0(2)));
        } else {
            map = map3;
        }
        Stream stream4 = map.entrySet().stream();
        ColorScheme$$ExternalSyntheticLambda4 colorScheme$$ExternalSyntheticLambda4 = new ColorScheme$$ExternalSyntheticLambda4();
        colorScheme$$ExternalSyntheticLambda4.f$0 = map4;
        VarHandle.storeStoreFence();
        List list2 = (List) stream4.map(colorScheme$$ExternalSyntheticLambda4).sorted(Map.Entry.comparingByValue().reversed()).collect(Collectors.toList());
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 90; i2 >= 15; i2--) {
            arrayList2.clear();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) ((Map.Entry) it.next()).getKey();
                int iIntValue = num.intValue();
                Stream stream5 = arrayList2.stream();
                ColorScheme$$ExternalSyntheticLambda5 colorScheme$$ExternalSyntheticLambda5 = new ColorScheme$$ExternalSyntheticLambda5();
                colorScheme$$ExternalSyntheticLambda5.f$0 = map3;
                colorScheme$$ExternalSyntheticLambda5.f$1 = iIntValue;
                colorScheme$$ExternalSyntheticLambda5.f$2 = i2;
                VarHandle.storeStoreFence();
                if (!stream5.anyMatch(colorScheme$$ExternalSyntheticLambda5)) {
                    arrayList2.add(num);
                    if (arrayList2.size() >= 4) {
                        break;
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(-14979341);
        }
        return arrayList2;
    }

    public static String humanReadable(String str, List list) {
        StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(str, "\n");
        sbM.append((String) list.stream().map(new ColorScheme$$ExternalSyntheticLambda0(0)).collect(Collectors.joining("\n")));
        return sbM.toString();
    }

    public static String stringForColor(int i) {
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        int i2 = i & 255;
        double dLinearized = ColorUtils.linearized((16711680 & i) >> 16);
        double dLinearized2 = ColorUtils.linearized((65280 & i) >> 8);
        double dLinearized3 = ColorUtils.linearized(i2);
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
        double d16 = degrees;
        double dPow5 = Math.pow((Math.hypot(d13, dM$14) * (((((Math.cos(Math.toRadians(degrees < 20.14d ? degrees + 360.0d : degrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.nc) * viewingConditions.ncb)) / (dM + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
        double dSqrt = Math.sqrt(dPow4) * dPow5;
        double d17 = viewingConditions.flRoot * dSqrt;
        Math.sqrt((dPow5 * d7) / (d8 + 4.0d));
        Math.log1p(d17 * 0.0228d);
        Math.cos(radians);
        Math.sin(radians);
        double dLabF = (ColorUtils.labF(MathUtils.matrixMultiply(new double[]{ColorUtils.linearized(ColorUtils.redFromArgb(i)), ColorUtils.linearized(ColorUtils.greenFromArgb(i)), ColorUtils.linearized(i2)}, ColorUtils.SRGB_TO_XYZ)[1] / 100.0d) * 116.0d) - 16.0d;
        return "H".concat(String.format("%4s", Long.valueOf(Math.round(d16)))) + "C".concat(String.format("%4s", Long.valueOf(Math.round(dSqrt)))) + "T".concat(String.format("%4s", Long.valueOf(Math.round(dLabF)))) + " = #" + Integer.toHexString(i & 16777215).toUpperCase();
    }

    public final String toString() {
        return "ColorScheme {\n  seed color: " + stringForColor(this.mSeed) + "\n  style: " + this.mStyle + "\n  palettes: \n  " + humanReadable("PRIMARY", this.mAccent1.allShades) + "\n  " + humanReadable("SECONDARY", this.mAccent2.allShades) + "\n  " + humanReadable("TERTIARY", this.mAccent3.allShades) + "\n  " + humanReadable("NEUTRAL", this.mNeutral1.allShades) + "\n  " + humanReadable("NEUTRAL VARIANT", this.mNeutral2.allShades) + "\n}";
    }

    public ColorScheme(WallpaperColors wallpaperColors, int i) {
        this(getSeedColor(wallpaperColors, i != 6), false, i, 0.0d);
    }
}
