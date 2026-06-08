package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda3 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant = dynamicScheme.variant;
                    if (variant == Variant.NEUTRAL) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? dynamicScheme.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case 1:
                return dynamicScheme.primaryPalette;
            case 2:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 3:
                return dynamicScheme.neutralPalette;
            case 4:
                return dynamicScheme.isDark ? Double.valueOf(18.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(99.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(97.0d) : Double.valueOf(98.0d);
            case 5:
                if (dynamicScheme.isDark) {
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
            case 6:
                return dynamicScheme.neutralPalette;
            case 7:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant3 = dynamicScheme.variant;
                    if (variant3 == Variant.NEUTRAL) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant3 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant3 == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? dynamicScheme.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case 8:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 1.5d : 3.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return dynamicScheme.primaryPalette;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return dynamicScheme.neutralPalette;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant4 = dynamicScheme.variant;
                    if (variant4 == Variant.NEUTRAL) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant4 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant4 == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? dynamicScheme.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 3.0d : 4.5d);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return dynamicScheme.neutralPalette;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant5 = dynamicScheme.variant;
                    if (variant5 == Variant.NEUTRAL) {
                        return Double.valueOf(2.2d);
                    }
                    if (variant5 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.7d);
                    }
                    if (variant5 == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? dynamicScheme.isDark ? 3.0d : 2.3d : 1.6d);
                    }
                }
                return Double.valueOf(1.0d);
            case 16:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return ColorSpec2025.getContrastCurve(dynamicScheme.isDark ? 6.0d : 4.5d);
                }
                return ColorSpec2025.getContrastCurve(7.0d);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return dynamicScheme.neutralPalette;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? Double.valueOf(12.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(94.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(90.0d) : Double.valueOf(92.0d) : Double.valueOf(25.0d);
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant6 = dynamicScheme.variant;
                    if (variant6 == Variant.NEUTRAL) {
                        return Double.valueOf(1.9d);
                    }
                    if (variant6 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.5d);
                    }
                    if (variant6 == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? 1.95d : 1.45d);
                    }
                    if (variant6 == Variant.VIBRANT) {
                        return Double.valueOf(1.22d);
                    }
                }
                return Double.valueOf(1.0d);
            case 20:
                return dynamicScheme.primaryPalette;
            case 21:
                return dynamicScheme.secondaryPalette;
            case 22:
                return dynamicScheme.variant == Variant.NEUTRAL ? Double.valueOf(85.0d) : Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.secondaryPalette, 0.0d, 90.0d, 1.0d));
            case 23:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 24:
                return dynamicScheme.primaryPalette;
            case 25:
                Variant variant7 = dynamicScheme.variant;
                return variant7 == Variant.NEUTRAL ? Double.valueOf(85.0d) : variant7 == Variant.TONAL_SPOT ? Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.primaryPalette, 0.0d, 90.0d, 1.0d)) : Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.primaryPalette));
            case 26:
                return ColorSpec2025.getContrastCurve(dynamicScheme.isDark ? 11.0d : 9.0d);
            case 27:
                return ColorSpec2025.getContrastCurve(4.5d);
            case 28:
                return dynamicScheme.secondaryPalette;
            default:
                DynamicScheme.Platform platform2 = dynamicScheme.f69platform;
                Variant variant8 = dynamicScheme.variant;
                TonalPalette tonalPalette = dynamicScheme.secondaryPalette;
                boolean z = dynamicScheme.isDark;
                DynamicScheme.Platform platform3 = DynamicScheme.Platform.WATCH;
                Variant variant9 = Variant.NEUTRAL;
                if (platform2 == platform3) {
                    return Double.valueOf(variant8 != variant9 ? ColorSpec2025.tMaxC(tonalPalette, 0.0d, 90.0d, 1.0d) : 90.0d);
                }
                if (variant8 == variant9) {
                    return Double.valueOf(z ? ColorSpec2025.tMinC(tonalPalette, 0.0d, 98.0d) : ColorSpec2025.tMaxC(tonalPalette));
                }
                if (variant8 == Variant.VIBRANT) {
                    return Double.valueOf(ColorSpec2025.tMaxC(tonalPalette, 0.0d, z ? 90.0d : 98.0d, 1.0d));
                }
                return Double.valueOf(z ? 80.0d : ColorSpec2025.tMaxC(tonalPalette));
        }
    }
}
