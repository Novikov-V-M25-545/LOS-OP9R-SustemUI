package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.hct.Hct;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda10 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? Double.valueOf(9.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(96.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(92.0d) : Double.valueOf(94.0d) : Double.valueOf(20.0d);
            case 1:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case 2:
                return dynamicScheme.neutralPalette;
            case 3:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 4:
                return dynamicScheme.neutralPalette;
            case 5:
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? Double.valueOf(6.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(98.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(95.0d) : Double.valueOf(96.0d) : Double.valueOf(15.0d);
            case 6:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant = dynamicScheme.variant;
                    if (variant == Variant.NEUTRAL) {
                        return Double.valueOf(1.3d);
                    }
                    if (variant == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.25d);
                    }
                    if (variant == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? 1.3d : 1.15d);
                    }
                    if (variant == Variant.VIBRANT) {
                        return Double.valueOf(1.08d);
                    }
                }
                return Double.valueOf(1.0d);
            case 7:
                return dynamicScheme.errorPalette;
            case 8:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 4.5d : 7.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return dynamicScheme.primaryPalette;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.primaryPalette));
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return dynamicScheme.neutralPalette;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return Double.valueOf(dynamicScheme.isDark ? 0.0d : 100.0d);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return dynamicScheme.neutralPalette;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return dynamicScheme.isDark ? Double.valueOf(15.0d) : Hct.isYellow(dynamicScheme.neutralPalette.hue) ? Double.valueOf(92.0d) : dynamicScheme.variant == Variant.VIBRANT ? Double.valueOf(88.0d) : Double.valueOf(90.0d);
            case 16:
                Variant variant2 = dynamicScheme.variant;
                if (variant2 == Variant.NEUTRAL) {
                    return Double.valueOf(2.2d);
                }
                if (variant2 == Variant.TONAL_SPOT) {
                    return Double.valueOf(1.7d);
                }
                if (variant2 == Variant.EXPRESSIVE) {
                    return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? 2.3d : 1.6d);
                }
                return variant2 == Variant.VIBRANT ? Double.valueOf(1.29d) : Double.valueOf(1.0d);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    Variant variant3 = dynamicScheme.variant;
                    if (variant3 == Variant.NEUTRAL) {
                        return Double.valueOf(1.6d);
                    }
                    if (variant3 == Variant.TONAL_SPOT) {
                        return Double.valueOf(1.4d);
                    }
                    if (variant3 == Variant.EXPRESSIVE) {
                        return Double.valueOf(Hct.isYellow(dynamicScheme.neutralPalette.hue) ? 1.6d : 1.3d);
                    }
                    if (variant3 == Variant.VIBRANT) {
                        return Double.valueOf(1.15d);
                    }
                }
                return Double.valueOf(1.0d);
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return dynamicScheme.secondaryPalette;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return dynamicScheme.tertiaryPalette;
            case 20:
                return ColorSpec2025.getContrastCurve(7.0d);
            case 21:
                return dynamicScheme.errorPalette;
            case 22:
                if (dynamicScheme.f69platform == DynamicScheme.Platform.WATCH) {
                    return Double.valueOf(30.0d);
                }
                return Double.valueOf(dynamicScheme.isDark ? ColorSpec2025.tMinC(dynamicScheme.errorPalette, 30.0d, 93.0d) : ColorSpec2025.tMaxC(dynamicScheme.errorPalette, 0.0d, 90.0d, 1.0d));
            case 23:
                return dynamicScheme.primaryPalette;
            case 24:
                if (dynamicScheme.f69platform != DynamicScheme.Platform.PHONE || dynamicScheme.contrastLevel <= 0.0d) {
                    return null;
                }
                return ColorSpec2025.getContrastCurve(1.5d);
            case 25:
                return dynamicScheme.secondaryPalette;
            case 26:
                return ColorSpec2025.getContrastCurve(dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? 6.0d : 7.0d);
            case 27:
                return dynamicScheme.primaryPalette;
            case 28:
                return ColorSpec2025.getContrastCurve(4.5d);
            default:
                return dynamicScheme.secondaryPalette;
        }
    }
}
