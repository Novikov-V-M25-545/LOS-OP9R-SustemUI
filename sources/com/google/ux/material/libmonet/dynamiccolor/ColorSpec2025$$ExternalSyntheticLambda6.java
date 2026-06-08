package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda6 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dTMaxC;
        double dTMaxC2;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return dynamicScheme.neutralPalette;
            case 1:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 4.5d : 7.0d);
            case 2:
                return dynamicScheme.primaryPalette;
            case 3:
                DynamicScheme.Platform platform2 = dynamicScheme.f69platform;
                TonalPalette tonalPalette = dynamicScheme.primaryPalette;
                boolean z = dynamicScheme.isDark;
                if (platform2 == DynamicScheme.Platform.WATCH) {
                    return Double.valueOf(30.0d);
                }
                Variant variant = dynamicScheme.variant;
                if (variant == Variant.NEUTRAL) {
                    return Double.valueOf(z ? 30.0d : 90.0d);
                }
                if (variant == Variant.TONAL_SPOT) {
                    return Double.valueOf(z ? ColorSpec2025.tMinC(tonalPalette, 35.0d, 93.0d) : ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d));
                }
                if (variant == Variant.EXPRESSIVE) {
                    if (z) {
                        dTMaxC2 = ColorSpec2025.tMaxC(tonalPalette, 30.0d, 93.0d, 1.0d);
                    } else {
                        dTMaxC2 = ColorSpec2025.tMaxC(tonalPalette, 78.0d, Hct.isCyan(tonalPalette.hue) ? 88.0d : 90.0d, 1.0d);
                    }
                    return Double.valueOf(dTMaxC2);
                }
                if (z) {
                    dTMaxC = ColorSpec2025.tMinC(tonalPalette, 66.0d, 93.0d);
                } else {
                    dTMaxC = ColorSpec2025.tMaxC(tonalPalette, 66.0d, Hct.isCyan(tonalPalette.hue) ? 88.0d : 93.0d, 1.0d);
                }
                return Double.valueOf(dTMaxC);
            case 4:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 5:
                return dynamicScheme.tertiaryPalette;
            case 6:
                return dynamicScheme.errorPalette;
            case 7:
                return Double.valueOf(ColorSpec2025.tMinC(dynamicScheme.errorPalette, 0.0d, 100.0d));
            case 8:
                return ColorSpec2025.getContrastCurve(4.5d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return dynamicScheme.isDark ? Double.valueOf(4.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(90.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(85.0d) : Double.valueOf(87.0d);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return dynamicScheme.tertiaryPalette;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return dynamicScheme.tertiaryPalette;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return dynamicScheme.tertiaryPalette;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return dynamicScheme.variant == Variant.TONAL_SPOT ? Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.tertiaryPalette, 0.0d, 90.0d, 1.0d)) : Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.tertiaryPalette));
            case 16:
                if (!dynamicScheme.isDark) {
                    Variant variant2 = dynamicScheme.variant;
                    if (variant2 == Variant.NEUTRAL) {
                        return Double.valueOf(2.5d);
                    }
                    if (variant2 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant2 == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? 2.7d : 1.75d);
                    }
                    if (variant2 == Variant.VIBRANT) {
                        return Double.valueOf(1.36d);
                    }
                }
                return Double.valueOf(1.0d);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ColorSpec2025.getContrastCurve(4.5d);
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return dynamicScheme.secondaryPalette;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case 20:
                return dynamicScheme.tertiaryPalette;
            case 21:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 22:
                return dynamicScheme.tertiaryPalette;
            default:
                return dynamicScheme.neutralPalette;
        }
    }
}
