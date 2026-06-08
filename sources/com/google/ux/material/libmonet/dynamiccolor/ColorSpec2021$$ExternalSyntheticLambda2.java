package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2021 f$0;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ColorSpec2021 colorSpec2021 = this.f$0;
                colorSpec2021.getClass();
                return ((DynamicScheme) obj).isDark ? colorSpec2021.surfaceBright() : colorSpec2021.surfaceDim();
            case 1:
                return this.f$0.tertiaryFixedDim();
            case 2:
                return this.f$0.tertiaryFixed();
            case 3:
                ColorSpec2021 colorSpec20212 = this.f$0;
                return new ToneDeltaPair(colorSpec20212.tertiaryContainer(), colorSpec20212.tertiary(), TonePolarity.NEARER, false);
            case 4:
                return this.f$0.tertiaryFixedDim();
            case 5:
                return this.f$0.tertiaryFixed();
            case 6:
                return this.f$0.tertiary();
            case 7:
                ColorSpec2021 colorSpec20213 = this.f$0;
                return new ToneDeltaPair(colorSpec20213.errorContainer(), colorSpec20213.error(), TonePolarity.NEARER, false);
            case 8:
                return this.f$0.primary();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return this.f$0.secondaryFixedDim();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return this.f$0.secondaryFixed();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                ColorSpec2021 colorSpec20214 = this.f$0;
                return new ToneDeltaPair(colorSpec20214.tertiaryFixed(), colorSpec20214.tertiaryFixedDim(), TonePolarity.LIGHTER, true);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                ColorSpec2021 colorSpec20215 = this.f$0;
                return new ToneDeltaPair(colorSpec20215.errorContainer(), colorSpec20215.error(), TonePolarity.NEARER, false);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return this.f$0.primaryFixedDim();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return this.f$0.primaryFixed();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                ColorSpec2021 colorSpec20216 = this.f$0;
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean zIsFidelity = ColorSpec2021.isFidelity(dynamicScheme);
                boolean z = dynamicScheme.isDark;
                if (zIsFidelity) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) colorSpec20216.primaryContainer().tone.apply(dynamicScheme)).doubleValue(), 4.5d));
                }
                if (dynamicScheme.variant == Variant.MONOCHROME) {
                    return Double.valueOf(z ? 0.0d : 100.0d);
                }
                return Double.valueOf(z ? 90.0d : 30.0d);
            case 16:
                return this.f$0.primaryContainer();
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return this.f$0.secondaryFixedDim();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return this.f$0.secondaryFixed();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return this.f$0.error();
            case 20:
                ColorSpec2021 colorSpec20217 = this.f$0;
                return new ToneDeltaPair(colorSpec20217.secondaryFixed(), colorSpec20217.secondaryFixedDim(), TonePolarity.LIGHTER, true);
            case 21:
                ColorSpec2021 colorSpec20218 = this.f$0;
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme2);
                boolean z2 = dynamicScheme2.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z2 ? 90.0d : 10.0d);
                }
                if (ColorSpec2021.isFidelity(dynamicScheme2)) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) colorSpec20218.secondaryContainer().tone.apply(dynamicScheme2)).doubleValue(), 4.5d));
                }
                return Double.valueOf(z2 ? 90.0d : 30.0d);
            case 22:
                return this.f$0.secondaryContainer();
            case 23:
                return this.f$0.inverseSurface();
            case 24:
                ColorSpec2021 colorSpec20219 = this.f$0;
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                boolean zIsMonochrome2 = ColorSpec2021.isMonochrome(dynamicScheme3);
                boolean z3 = dynamicScheme3.isDark;
                if (zIsMonochrome2) {
                    return Double.valueOf(z3 ? 0.0d : 100.0d);
                }
                if (ColorSpec2021.isFidelity(dynamicScheme3)) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) colorSpec20219.tertiaryContainer().tone.apply(dynamicScheme3)).doubleValue(), 4.5d));
                }
                return Double.valueOf(z3 ? 90.0d : 30.0d);
            case 25:
                return this.f$0.tertiaryContainer();
            case 26:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                boolean z4 = dynamicScheme4.isDark;
                double d = z4 ? 30.0d : 90.0d;
                if (dynamicScheme4.variant == Variant.MONOCHROME) {
                    return Double.valueOf(z4 ? 30.0d : 85.0d);
                }
                if (!ColorSpec2021.isFidelity(dynamicScheme4)) {
                    return Double.valueOf(d);
                }
                TonalPalette tonalPalette = dynamicScheme4.secondaryPalette;
                double d2 = tonalPalette.hue;
                double d3 = tonalPalette.chroma;
                boolean z5 = dynamicScheme4.isDark;
                Hct hctFrom = Hct.from(d2, d3, d);
                double d4 = hctFrom.chroma;
                if (d4 < d3) {
                    double dMax = d4;
                    while (hctFrom.chroma < d3) {
                        double d5 = (!z5 ? -1.0d : 1.0d) + d;
                        Hct hctFrom2 = Hct.from(d2, d3, d5);
                        double d6 = hctFrom2.chroma;
                        if (dMax <= d6 && Math.abs(d6 - d3) >= 0.4d) {
                            if (Math.abs(hctFrom2.chroma - d3) < Math.abs(hctFrom.chroma - d3)) {
                                hctFrom = hctFrom2;
                            }
                            dMax = Math.max(dMax, hctFrom2.chroma);
                            d = d5;
                        } else {
                            d = d5;
                        }
                    }
                }
                return Double.valueOf(d);
            case 27:
                ColorSpec2021 colorSpec202110 = this.f$0;
                return new ToneDeltaPair(colorSpec202110.secondaryContainer(), colorSpec202110.secondary(), TonePolarity.NEARER, false);
            case 28:
                ColorSpec2021 colorSpec202111 = this.f$0;
                return new ToneDeltaPair(colorSpec202111.primaryContainer(), colorSpec202111.primary(), TonePolarity.NEARER, false);
            default:
                ColorSpec2021 colorSpec202112 = this.f$0;
                return new ToneDeltaPair(colorSpec202112.primaryFixed(), colorSpec202112.primaryFixedDim(), TonePolarity.LIGHTER, true);
        }
    }
}
