package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2025 f$0;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ColorSpec2025 colorSpec2025 = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                Variant variant = dynamicScheme.variant;
                boolean z = dynamicScheme.isDark;
                DynamicScheme.Platform platform2 = dynamicScheme.f69platform;
                if (variant == Variant.VIBRANT) {
                    return Double.valueOf(ColorSpec2025.tMaxC(dynamicScheme.neutralPalette, 0.0d, 100.0d, 1.1d));
                }
                DynamicScheme.Platform platform3 = DynamicScheme.Platform.PHONE;
                if (platform2 != platform3) {
                    colorSpec2025.surfaceContainerHigh();
                } else if (z) {
                    colorSpec2025.surfaceBright();
                } else {
                    colorSpec2025.surfaceDim();
                }
                return Double.valueOf((platform2 == platform3 ? z ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh()).getTone(dynamicScheme));
            case 1:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? colorSpec2025.tertiary() : colorSpec2025.tertiaryDim();
            case 2:
                return colorSpec2025.inverseSurface();
            case 3:
                return colorSpec2025.errorContainer();
            case 4:
                return colorSpec2025.inverseSurface();
            case 5:
                return Double.valueOf(colorSpec2025.secondaryFixed().getTone(dynamicScheme));
            case 6:
                return new ToneDeltaPair(colorSpec2025.secondaryFixedDim(), colorSpec2025.secondaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 7:
                return colorSpec2025.tertiaryFixedDim();
            case 8:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.WATCH) {
                    return new ToneDeltaPair(colorSpec2025.errorContainer(), colorSpec2025.errorDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return colorSpec2025.secondaryContainer();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return colorSpec2025.primaryFixedDim();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return colorSpec2025.secondaryFixedDim();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? colorSpec2025.primary() : colorSpec2025.primaryDim();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return colorSpec2025.secondaryFixedDim();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 16:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return new ToneDeltaPair(colorSpec2025.tertiaryContainer(), colorSpec2025.tertiary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? colorSpec2025.error() : colorSpec2025.errorDim();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return colorSpec2025.primaryContainer();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 20:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return new ToneDeltaPair(colorSpec2025.errorContainer(), colorSpec2025.error(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 21:
                DynamicScheme dynamicSchemeFrom = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom.specVersion).getTone(dynamicSchemeFrom, colorSpec2025.secondaryContainer()));
            case 22:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 23:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 24:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.WATCH) {
                    return new ToneDeltaPair(colorSpec2025.tertiaryContainer(), colorSpec2025.tertiaryDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 25:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 26:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return new ToneDeltaPair(colorSpec2025.primaryContainer(), colorSpec2025.primary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 27:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 28:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.WATCH) {
                    return new ToneDeltaPair(colorSpec2025.secondaryContainer(), colorSpec2025.secondaryDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            default:
                return colorSpec2025.primaryFixedDim();
        }
    }
}
