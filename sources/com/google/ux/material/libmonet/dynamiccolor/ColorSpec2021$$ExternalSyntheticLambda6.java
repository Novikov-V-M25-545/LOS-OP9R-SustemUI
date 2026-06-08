package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda6 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        switch (this.$r8$classId) {
            case 0:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 1:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 2:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 3:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 30.0d);
            case 4:
                return ((DynamicScheme) obj).primaryPalette;
            case 5:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 40.0d : 80.0d);
            case 6:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 7:
                return ((DynamicScheme) obj).neutralPalette;
            case 8:
                return ((DynamicScheme) obj).neutralPalette;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 100.0d : 0.0d);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 0.2d : 0.12d);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ((DynamicScheme) obj).errorPalette;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme);
                boolean z = dynamicScheme.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z ? 90.0d : 10.0d);
                }
                return Double.valueOf(z ? 90.0d : 30.0d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 60.0d : 50.0d);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 16:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 80.0d);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ((DynamicScheme) obj).neutralPalette;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 10.0d : 90.0d);
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return ((DynamicScheme) obj).neutralPalette;
            case 20:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                if (dynamicScheme2.isDark) {
                    double d = dynamicScheme2.contrastLevel;
                    dLerp = 4.0d;
                    if (d > -1.0d) {
                        dLerp = d < 0.0d ? MathUtils.lerp(4.0d, 4.0d, (d - (-1.0d)) / 1.0d) : d < 0.5d ? MathUtils.lerp(4.0d, 2.0d, (d - 0.0d) / 0.5d) : d < 1.0d ? MathUtils.lerp(2.0d, 0.0d, (d - 0.5d) / 0.5d) : 0.0d;
                    }
                } else {
                    dLerp = 100.0d;
                }
                return Double.valueOf(dLerp);
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 10.0d);
            case 23:
                return new ContrastCurve(1.5d, 3.0d, 4.5d, 7.0d);
            case 24:
                return new ContrastCurve(3.0d, 3.0d, 4.5d, 7.0d);
            case 25:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 26:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 40.0d : 90.0d);
            case 27:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 28:
                return ((DynamicScheme) obj).secondaryPalette;
            default:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                boolean zIsMonochrome2 = ColorSpec2021.isMonochrome(dynamicScheme3);
                boolean z2 = dynamicScheme3.isDark;
                if (zIsMonochrome2) {
                    return Double.valueOf(z2 ? 10.0d : 100.0d);
                }
                return Double.valueOf(z2 ? 20.0d : 100.0d);
        }
    }
}
