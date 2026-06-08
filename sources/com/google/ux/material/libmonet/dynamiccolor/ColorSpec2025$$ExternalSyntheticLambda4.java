package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda4 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2025 f$0;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ColorSpec2025 colorSpec2025 = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 1:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 2:
                DynamicScheme dynamicSchemeFrom = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom.specVersion).getTone(dynamicSchemeFrom, colorSpec2025.primaryContainer()));
            case 3:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 4:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 5:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case 6:
                return Double.valueOf(colorSpec2025.primaryFixed().getTone(dynamicScheme));
            case 7:
                return new ToneDeltaPair(colorSpec2025.primaryFixedDim(), colorSpec2025.primaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case 8:
                return colorSpec2025.surfaceContainerHigh();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return new ToneDeltaPair(colorSpec2025.secondaryDim(), colorSpec2025.secondary(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return colorSpec2025.surfaceContainerHigh();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return new ToneDeltaPair(colorSpec2025.primaryDim(), colorSpec2025.primary(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim() : colorSpec2025.surfaceContainerHigh();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return new ToneDeltaPair(colorSpec2025.secondaryContainer(), colorSpec2025.secondary(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.WATCH) {
                    return new ToneDeltaPair(colorSpec2025.primaryContainer(), colorSpec2025.primaryDim(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
                }
                return null;
            case 16:
                return Double.valueOf(colorSpec2025.tertiaryFixed().getTone(dynamicScheme));
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return new ToneDeltaPair(colorSpec2025.tertiaryFixedDim(), colorSpec2025.tertiaryFixed(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.EXACT);
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return colorSpec2025.surfaceContainerHigh();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return new ToneDeltaPair(colorSpec2025.errorDim(), colorSpec2025.error(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 20:
                DynamicScheme dynamicSchemeFrom2 = DynamicScheme.from(dynamicScheme);
                return Double.valueOf(ColorSpecs.get(dynamicSchemeFrom2.specVersion).getTone(dynamicSchemeFrom2, colorSpec2025.tertiaryContainer()));
            case 21:
                colorSpec2025.getClass();
                if (dynamicScheme.f69platform == DynamicScheme.Platform.PHONE) {
                    return dynamicScheme.isDark ? colorSpec2025.surfaceBright() : colorSpec2025.surfaceDim();
                }
                return null;
            case 22:
                return colorSpec2025.tertiaryContainer();
            case 23:
                return colorSpec2025.surfaceContainerHigh();
            case 24:
                return new ToneDeltaPair(colorSpec2025.tertiaryDim(), colorSpec2025.tertiary(), 5.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 25:
                colorSpec2025.getClass();
                return dynamicScheme.f69platform == DynamicScheme.Platform.PHONE ? colorSpec2025.secondary() : colorSpec2025.secondaryDim();
            default:
                return colorSpec2025.tertiaryFixedDim();
        }
    }
}
