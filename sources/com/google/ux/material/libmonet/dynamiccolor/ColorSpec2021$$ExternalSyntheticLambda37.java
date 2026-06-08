package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dislike.DislikeAnalyzer;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda37 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2021 f$0;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda37(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.primaryFixedDim();
            case 1:
                return this.f$0.primaryFixed();
            case 2:
                ColorSpec2021 colorSpec2021 = this.f$0;
                return new ToneDeltaPair(colorSpec2021.secondaryContainer(), colorSpec2021.secondary(), TonePolarity.NEARER, false);
            case 3:
                ColorSpec2021 colorSpec20212 = this.f$0;
                return new ToneDeltaPair(colorSpec20212.primaryFixed(), colorSpec20212.primaryFixedDim(), TonePolarity.LIGHTER, true);
            case 4:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean zIsFidelity = ColorSpec2021.isFidelity(dynamicScheme);
                boolean z = dynamicScheme.isDark;
                if (zIsFidelity) {
                    return Double.valueOf(dynamicScheme.sourceColorHct.tone);
                }
                if (dynamicScheme.variant == Variant.MONOCHROME) {
                    return Double.valueOf(z ? 85.0d : 25.0d);
                }
                return Double.valueOf(z ? 30.0d : 90.0d);
            case 5:
                ColorSpec2021 colorSpec20213 = this.f$0;
                return new ToneDeltaPair(colorSpec20213.primaryContainer(), colorSpec20213.primary(), TonePolarity.NEARER, false);
            case 6:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme2);
                boolean z2 = dynamicScheme2.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z2 ? 60.0d : 49.0d);
                }
                if (!ColorSpec2021.isFidelity(dynamicScheme2)) {
                    return Double.valueOf(z2 ? 30.0d : 90.0d);
                }
                TonalPalette tonalPalette = dynamicScheme2.tertiaryPalette;
                return Double.valueOf(DislikeAnalyzer.fixIfDisliked(Hct.from(tonalPalette.hue, tonalPalette.chroma, dynamicScheme2.sourceColorHct.tone)).tone);
            case 7:
                ColorSpec2021 colorSpec20214 = this.f$0;
                return new ToneDeltaPair(colorSpec20214.tertiaryContainer(), colorSpec20214.tertiary(), TonePolarity.NEARER, false);
            case 8:
                ColorSpec2021 colorSpec20215 = this.f$0;
                return new ToneDeltaPair(colorSpec20215.secondaryFixed(), colorSpec20215.secondaryFixedDim(), TonePolarity.LIGHTER, true);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return this.f$0.inverseSurface();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return this.f$0.errorContainer();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return this.f$0.background();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                ColorSpec2021 colorSpec20216 = this.f$0;
                return new ToneDeltaPair(colorSpec20216.tertiaryFixed(), colorSpec20216.tertiaryFixedDim(), TonePolarity.LIGHTER, true);
            default:
                return this.f$0.secondary();
        }
    }
}
