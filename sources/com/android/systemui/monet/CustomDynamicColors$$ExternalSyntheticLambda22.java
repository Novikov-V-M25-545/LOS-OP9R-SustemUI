package com.android.systemui.monet;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.ContrastCurve;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.Variant;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda22 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CustomDynamicColors$$ExternalSyntheticLambda22(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return dynamicScheme.isDark ? dynamicScheme.primaryPalette : dynamicScheme.secondaryPalette;
            case 1:
                return new ContrastCurve(5.0d, 5.0d, 70.0d, 11.0d);
            case 2:
                return dynamicScheme.primaryPalette;
            case 3:
                return Double.valueOf(10.0d);
            case 4:
                return new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d);
            case 5:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
            case 6:
                return new ContrastCurve(4.0d, 4.0d, 5.0d, 15.0d);
            case 7:
                return dynamicScheme.tertiaryPalette;
            case 8:
                com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette = dynamicScheme.tertiaryPalette;
                return Double.valueOf(MathUtils.clampDouble(80.0d, 93.0d, CustomDynamicColors.findBestToneForChroma(tonalPalette.hue, tonalPalette.chroma, 0.0d, false)));
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return new ContrastCurve(1.0d, 1.0d, 1.0d, 1.0d);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return dynamicScheme.primaryPalette;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                Variant variant = dynamicScheme.variant;
                com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette2 = dynamicScheme.primaryPalette;
                int iOrdinal = variant.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return Double.valueOf(CustomDynamicColors.tMaxC(tonalPalette2, 0.0d, 100.0d));
                    }
                    if (iOrdinal != 4) {
                        return Double.valueOf(70.0d);
                    }
                }
                return Double.valueOf(CustomDynamicColors.tMaxC(tonalPalette2, 0.0d, 70.0d));
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return new ContrastCurve(1.8d, 1.8d, 3.0d, 4.5d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return dynamicScheme.primaryPalette;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return Double.valueOf(dynamicScheme.isDark ? 60.0d : 50.0d);
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return dynamicScheme.isDark ? new ContrastCurve(6.0d, 6.0d, 9.0d, 11.0d) : new ContrastCurve(4.0d, 4.0d, 7.0d, 8.0d);
            case 16:
                return dynamicScheme.primaryPalette;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return Double.valueOf(dynamicScheme.isDark ? 90.0d : 40.0d);
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return new ContrastCurve(6.5d, 6.5d, 10.0d, 15.0d);
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return dynamicScheme.tertiaryPalette;
            case 20:
                return Double.valueOf(dynamicScheme.isDark ? 90.0d : 59.0d);
            case 21:
                return dynamicScheme.isDark ? new ContrastCurve(13.0d, 13.0d, 14.0d, 15.0d) : new ContrastCurve(3.0d, 3.0d, 4.5d, 6.0d);
            case 22:
                return dynamicScheme.primaryPalette;
            case 23:
                return Double.valueOf(90.0d);
            case 24:
                return new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d);
            case 25:
                return dynamicScheme.primaryPalette;
            case 26:
                return Double.valueOf(30.0d);
            case 27:
                return new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d);
            default:
                return dynamicScheme.secondaryPalette;
        }
    }
}
