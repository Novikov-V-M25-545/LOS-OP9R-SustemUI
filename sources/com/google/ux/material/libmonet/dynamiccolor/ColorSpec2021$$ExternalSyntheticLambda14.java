package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda14 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        double d;
        double dLerp2;
        switch (this.$r8$classId) {
            case 0:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 1:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 40.0d);
            case 2:
                return ((DynamicScheme) obj).errorPalette;
            case 3:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 90.0d);
            case 4:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 5:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 6:
                return Double.valueOf(((DynamicScheme) obj).neutralVariantPalette.keyColor.tone);
            case 7:
                return ((DynamicScheme) obj).secondaryPalette;
            case 8:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return ((DynamicScheme) obj).neutralPalette;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 10.0d : 90.0d);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ((DynamicScheme) obj).tertiaryPalette;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 30.0d : 80.0d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return ((DynamicScheme) obj).errorPalette;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 40.0d);
            case 16:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ((DynamicScheme) obj).primaryPalette;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 90.0d : 30.0d);
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 20:
                return ((DynamicScheme) obj).neutralPalette;
            case 21:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 6.0d : 98.0d);
            case 22:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 23:
                return ((DynamicScheme) obj).primaryPalette;
            case 24:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 25:
                return ((DynamicScheme) obj).neutralPalette;
            case 26:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean z = dynamicScheme.isDark;
                double d2 = dynamicScheme.contrastLevel;
                if (z) {
                    dLerp = 10.0d;
                    if (d2 > -1.0d) {
                        if (d2 < 0.0d) {
                            dLerp = MathUtils.lerp(10.0d, 10.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp = MathUtils.lerp(10.0d, 11.0d, (d2 - 0.0d) / 0.5d);
                        } else {
                            d = 12.0d;
                            dLerp = d2 < 1.0d ? MathUtils.lerp(11.0d, 12.0d, (d2 - 0.5d) / 0.5d) : d;
                        }
                    }
                } else {
                    dLerp = 96.0d;
                    if (d2 > -1.0d) {
                        if (d2 < 0.0d) {
                            dLerp2 = MathUtils.lerp(96.0d, 96.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp2 = MathUtils.lerp(96.0d, 96.0d, (d2 - 0.0d) / 0.5d);
                        } else {
                            d = 95.0d;
                            if (d2 < 1.0d) {
                                dLerp2 = MathUtils.lerp(96.0d, 95.0d, (d2 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp = dLerp2;
                    }
                }
                return Double.valueOf(dLerp);
            case 27:
                return ((DynamicScheme) obj).secondaryPalette;
            case 28:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 25.0d : 30.0d);
            default:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 30.0d);
        }
    }
}
