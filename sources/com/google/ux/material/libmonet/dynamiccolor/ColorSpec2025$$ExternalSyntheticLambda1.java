package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double d;
        double d2;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return dynamicScheme.neutralPalette;
            case 1:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 2:
                return dynamicScheme.secondaryPalette;
            case 3:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 4:
                return dynamicScheme.tertiaryPalette;
            case 5:
                DynamicScheme.Platform platform2 = dynamicScheme.f69platform;
                boolean z = dynamicScheme.isDark;
                TonalPalette tonalPalette = dynamicScheme.tertiaryPalette;
                Variant variant = dynamicScheme.variant;
                if (platform2 == DynamicScheme.Platform.WATCH) {
                    return Double.valueOf(variant == Variant.TONAL_SPOT ? ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette));
                }
                if (variant != Variant.EXPRESSIVE && variant != Variant.VIBRANT) {
                    return Double.valueOf(z ? ColorSpec2025.tMaxC(tonalPalette, 0.0d, 98.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette));
                }
                if (Hct.isCyan(tonalPalette.hue)) {
                    d = 88.0d;
                } else {
                    d = z ? 98 : 100;
                }
                return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette, 0.0d, d, 1.0d));
            case 6:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 4.5d : 7.0d);
            case 7:
                return dynamicScheme.errorPalette;
            case 8:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return dynamicScheme.primaryPalette;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return dynamicScheme.errorPalette;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                DynamicScheme.Platform platform3 = dynamicScheme.f69platform;
                TonalPalette tonalPalette2 = dynamicScheme.errorPalette;
                if (platform3 == DynamicScheme.Platform.PHONE) {
                    return Double.valueOf(dynamicScheme.isDark ? ColorSpec2025.tMinC(tonalPalette2, 0.0d, 98.0d) : ColorSpec2025.tMaxC(tonalPalette2));
                }
                return Double.valueOf(ColorSpec2025.tMinC(tonalPalette2, 0.0d, 100.0d));
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 4.5d : 7.0d);
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return dynamicScheme.secondaryPalette;
            case 16:
                return dynamicScheme.primaryPalette;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return dynamicScheme.tertiaryPalette;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                DynamicScheme.Platform platform4 = dynamicScheme.f69platform;
                TonalPalette tonalPalette3 = dynamicScheme.tertiaryPalette;
                Variant variant2 = dynamicScheme.variant;
                boolean z2 = dynamicScheme.isDark;
                DynamicScheme.Platform platform5 = DynamicScheme.Platform.WATCH;
                Variant variant3 = Variant.TONAL_SPOT;
                if (platform4 == platform5) {
                    return Double.valueOf(variant2 == variant3 ? ColorSpec2025.tMaxC(tonalPalette3, 0.0d, 90.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette3));
                }
                if (variant2 == Variant.NEUTRAL) {
                    return Double.valueOf(z2 ? ColorSpec2025.tMaxC(tonalPalette3, 0.0d, 93.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette3, 0.0d, 96.0d, 1.0d));
                }
                if (variant2 == variant3) {
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette3, 0.0d, z2 ? 93.0d : 100.0d, 1.0d));
                }
                if (variant2 != Variant.EXPRESSIVE) {
                    return Double.valueOf(z2 ? ColorSpec2025.tMaxC(tonalPalette3, 0.0d, 93.0d, 1.0d) : ColorSpec2025.tMaxC(tonalPalette3, 72.0d, 100.0d, 1.0d));
                }
                if (Hct.isCyan(tonalPalette3.hue)) {
                    d2 = 88.0d;
                } else {
                    d2 = z2 ? 93 : 100;
                }
                return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette3, 75.0d, d2, 1.0d));
            case 20:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 21:
                return dynamicScheme.neutralPalette;
            case 22:
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? Double.valueOf(4.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(99.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(97.0d) : Double.valueOf(98.0d) : Double.valueOf(0.0d);
            case 23:
                Variant variant4 = dynamicScheme.variant;
                TonalPalette tonalPalette4 = dynamicScheme.primaryPalette;
                boolean z3 = dynamicScheme.isDark;
                DynamicScheme.Platform platform6 = dynamicScheme.f69platform;
                Variant variant5 = Variant.NEUTRAL;
                DynamicScheme.Platform platform7 = DynamicScheme.Platform.PHONE;
                if (variant4 == variant5) {
                    if (platform6 == platform7) {
                        return Double.valueOf(z3 ? 80.0d : 40.0d);
                    }
                    return Double.valueOf(90.0d);
                }
                if (variant4 == Variant.TONAL_SPOT) {
                    return platform6 == platform7 ? z3 ? Double.valueOf(80.0d) : Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4)) : Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4, 0.0d, 90.0d, 1.0d));
                }
                double d3 = 98.0d;
                if (variant4 != Variant.EXPRESSIVE) {
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4, 0.0d, Hct.isCyan(tonalPalette4.hue) ? 88.0d : 98.0d, 1.0d));
                }
                if (!Hct.isYellow(tonalPalette4.hue)) {
                    if (!Hct.isCyan(tonalPalette4.hue)) {
                    }
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4, 0.0d, d, 1.0d));
                }
                d3 = 25.0d;
                d = d3;
                return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette4, 0.0d, d, 1.0d));
            case 24:
                return dynamicScheme.neutralPalette;
            case 25:
                return Double.valueOf(dynamicScheme.isDark ? 98.0d : 4.0d);
            case 26:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 4.5d : 7.0d);
            case 27:
                return dynamicScheme.secondaryPalette;
            case 28:
                DynamicScheme.Platform platform8 = dynamicScheme.f69platform;
                boolean z4 = dynamicScheme.isDark;
                if (platform8 == DynamicScheme.Platform.WATCH) {
                    return Double.valueOf(30.0d);
                }
                Variant variant6 = dynamicScheme.variant;
                if (variant6 == Variant.VIBRANT) {
                    return Double.valueOf(z4 ? ColorSpec2025.tMinC(dynamicScheme.secondaryPalette, 30.0d, 40.0d) : ColorSpec2025.tMaxC(dynamicScheme.secondaryPalette, 84.0d, 90.0d, 1.0d));
                }
                if (variant6 == Variant.EXPRESSIVE) {
                    return Double.valueOf(z4 ? 15.0d : ColorSpec2025.tMaxC(dynamicScheme.secondaryPalette, 90.0d, 95.0d, 1.0d));
                }
                return Double.valueOf(z4 ? 25.0d : 90.0d);
            default:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
        }
    }
}
