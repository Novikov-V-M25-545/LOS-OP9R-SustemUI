package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        double d;
        double dLerp2;
        double dLerp3;
        switch (this.$r8$classId) {
            case 0:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 90.0d : 10.0d);
            case 1:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case 2:
                return ((DynamicScheme) obj).errorPalette;
            case 3:
                return Double.valueOf(((DynamicScheme) obj).errorPalette.keyColor.tone);
            case 4:
                return ((DynamicScheme) obj).errorPalette;
            case 5:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 20.0d : 100.0d);
            case 6:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 7:
                return ((DynamicScheme) obj).secondaryPalette;
            case 8:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 80.0d : 90.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ((DynamicScheme) obj).secondaryPalette;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return ((DynamicScheme) obj).neutralPalette;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 20.0d : 95.0d);
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 16:
                return ((DynamicScheme) obj).tertiaryPalette;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ((DynamicScheme) obj).secondaryPalette;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 11.0d);
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return ((DynamicScheme) obj).neutralPalette;
            case 20:
                return Double.valueOf(((DynamicScheme) obj).neutralPalette.keyColor.tone);
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean z = dynamicScheme.isDark;
                double d2 = dynamicScheme.contrastLevel;
                if (z) {
                    dLerp = 22.0d;
                    if (d2 > -1.0d) {
                        if (d2 < 0.0d) {
                            dLerp = MathUtils.lerp(22.0d, 22.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp = MathUtils.lerp(22.0d, 26.0d, (d2 - 0.0d) / 0.5d);
                        } else {
                            d = 30.0d;
                            dLerp = d2 < 1.0d ? MathUtils.lerp(26.0d, 30.0d, (d2 - 0.5d) / 0.5d) : d;
                        }
                    }
                } else {
                    dLerp = 90.0d;
                    if (d2 > -1.0d) {
                        if (d2 < 0.0d) {
                            dLerp2 = MathUtils.lerp(90.0d, 90.0d, (d2 - (-1.0d)) / 1.0d);
                        } else if (d2 < 0.5d) {
                            dLerp2 = MathUtils.lerp(90.0d, 84.0d, (d2 - 0.0d) / 0.5d);
                        } else {
                            d = 80.0d;
                            if (d2 < 1.0d) {
                                dLerp2 = MathUtils.lerp(84.0d, 80.0d, (d2 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp = dLerp2;
                    }
                }
                return Double.valueOf(dLerp);
            case 23:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 24:
                return ((DynamicScheme) obj).neutralVariantPalette;
            case 25:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 30.0d : 80.0d);
            case 26:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 27:
                return ((DynamicScheme) obj).neutralPalette;
            case 28:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                if (dynamicScheme2.isDark) {
                    double d3 = dynamicScheme2.contrastLevel;
                    dLerp3 = 24.0d;
                    if (d3 > -1.0d) {
                        dLerp3 = d3 < 0.0d ? MathUtils.lerp(24.0d, 24.0d, (d3 - (-1.0d)) / 1.0d) : d3 < 0.5d ? MathUtils.lerp(24.0d, 29.0d, (d3 - 0.0d) / 0.5d) : d3 < 1.0d ? MathUtils.lerp(29.0d, 34.0d, (d3 - 0.5d) / 0.5d) : 34.0d;
                    }
                } else {
                    dLerp3 = 98.0d;
                }
                return Double.valueOf(dLerp3);
            default:
                return ((DynamicScheme) obj).primaryPalette;
        }
    }
}
