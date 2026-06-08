package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        switch (this.$r8$classId) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 10.0d : 90.0d);
            case 2:
                return ((DynamicScheme) obj).primaryPalette;
            case 3:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 90.0d);
            case 4:
                return ((DynamicScheme) obj).neutralPalette;
            case 5:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 20.0d);
            case 6:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 7:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 100.0d : 10.0d);
            case 8:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                if (dynamicScheme.isDark) {
                    dLerp = 6.0d;
                } else {
                    double d = dynamicScheme.contrastLevel;
                    dLerp = d <= -1.0d ? 87.0d : d < 0.0d ? MathUtils.lerp(87.0d, 87.0d, (d - (-1.0d)) / 1.0d) : d < 0.5d ? MathUtils.lerp(87.0d, 80.0d, (d - 0.0d) / 0.5d) : d < 1.0d ? MathUtils.lerp(80.0d, 75.0d, (d - 0.5d) / 0.5d) : 75.0d;
                }
                return Double.valueOf(dLerp);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return ((DynamicScheme) obj).tertiaryPalette;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme2);
                boolean z = dynamicScheme2.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z ? 90.0d : 25.0d);
                }
                return Double.valueOf(z ? 80.0d : 40.0d);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return ((DynamicScheme) obj).tertiaryPalette;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 90.0d : 30.0d);
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 16:
                return ((DynamicScheme) obj).primaryPalette;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ((DynamicScheme) obj).primaryPalette;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return Double.valueOf(((DynamicScheme) obj).primaryPalette.keyColor.tone);
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return ((DynamicScheme) obj).secondaryPalette;
            case 20:
                return Double.valueOf(((DynamicScheme) obj).secondaryPalette.keyColor.tone);
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 10.0d : 90.0d);
            case 23:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 24:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                boolean zIsMonochrome2 = ColorSpec2021.isMonochrome(dynamicScheme3);
                boolean z2 = dynamicScheme3.isDark;
                if (zIsMonochrome2) {
                    return Double.valueOf(z2 ? 10.0d : 90.0d);
                }
                return Double.valueOf(z2 ? 20.0d : 100.0d);
            case 25:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 26:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 27:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                boolean zIsMonochrome3 = ColorSpec2021.isMonochrome(dynamicScheme4);
                boolean z3 = dynamicScheme4.isDark;
                if (zIsMonochrome3) {
                    return Double.valueOf(z3 ? 10.0d : 90.0d);
                }
                return Double.valueOf(z3 ? 20.0d : 100.0d);
            case 28:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 90.0d);
            default:
                return ((DynamicScheme) obj).primaryPalette;
        }
    }
}
