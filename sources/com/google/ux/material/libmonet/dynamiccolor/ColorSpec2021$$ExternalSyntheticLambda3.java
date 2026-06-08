package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSpec2021$$ExternalSyntheticLambda3 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSpec2021$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        double dLerp;
        double d;
        double dLerp2;
        double dLerp3;
        double d2;
        double dLerp4;
        switch (this.$r8$classId) {
            case 0:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case 1:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                boolean zIsMonochrome = ColorSpec2021.isMonochrome(dynamicScheme);
                boolean z = dynamicScheme.isDark;
                if (zIsMonochrome) {
                    return Double.valueOf(z ? 100.0d : 0.0d);
                }
                return Double.valueOf(z ? 80.0d : 40.0d);
            case 2:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case 3:
                return ((DynamicScheme) obj).primaryPalette;
            case 4:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 40.0d : 90.0d);
            case 5:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 6:
                return ((DynamicScheme) obj).primaryPalette;
            case 7:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 100.0d : 10.0d);
            case 8:
                return new ContrastCurve(4.5d, 7.0d, 11.0d, 21.0d);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return ((DynamicScheme) obj).neutralPalette;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                boolean z2 = dynamicScheme2.isDark;
                double d3 = dynamicScheme2.contrastLevel;
                if (z2) {
                    dLerp = 12.0d;
                    if (d3 > -1.0d) {
                        if (d3 < 0.0d) {
                            dLerp = MathUtils.lerp(12.0d, 12.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp = MathUtils.lerp(12.0d, 16.0d, (d3 - 0.0d) / 0.5d);
                        } else {
                            d = 20.0d;
                            dLerp = d3 < 1.0d ? MathUtils.lerp(16.0d, 20.0d, (d3 - 0.5d) / 0.5d) : d;
                        }
                    }
                } else {
                    dLerp = 94.0d;
                    if (d3 > -1.0d) {
                        if (d3 < 0.0d) {
                            dLerp2 = MathUtils.lerp(94.0d, 94.0d, (d3 - (-1.0d)) / 1.0d);
                        } else if (d3 < 0.5d) {
                            dLerp2 = MathUtils.lerp(94.0d, 92.0d, (d3 - 0.0d) / 0.5d);
                        } else {
                            d = 90.0d;
                            if (d3 < 1.0d) {
                                dLerp2 = MathUtils.lerp(92.0d, 90.0d, (d3 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp = dLerp2;
                    }
                }
                return Double.valueOf(dLerp);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ((DynamicScheme) obj).secondaryPalette;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 80.0d : 40.0d);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return new ContrastCurve(3.0d, 4.5d, 7.0d, 7.0d);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return ((DynamicScheme) obj).primaryPalette;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 30.0d : 80.0d);
            case 16:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ((DynamicScheme) obj).neutralPalette;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return ((DynamicScheme) obj).primaryPalette;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 20:
                return ((DynamicScheme) obj).neutralPalette;
            case 21:
                return ((DynamicScheme) obj).neutralPalette;
            case 22:
                return Double.valueOf(((DynamicScheme) obj).isDark ? 6.0d : 98.0d);
            case 23:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 24:
                return Double.valueOf(((DynamicScheme) obj).tertiaryPalette.keyColor.tone);
            case 25:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 26:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                boolean z3 = dynamicScheme3.isDark;
                double d4 = dynamicScheme3.contrastLevel;
                if (z3) {
                    dLerp3 = 17.0d;
                    if (d4 > -1.0d) {
                        if (d4 < 0.0d) {
                            dLerp3 = MathUtils.lerp(17.0d, 17.0d, (d4 - (-1.0d)) / 1.0d);
                        } else if (d4 < 0.5d) {
                            dLerp3 = MathUtils.lerp(17.0d, 21.0d, (d4 - 0.0d) / 0.5d);
                        } else {
                            d2 = 25.0d;
                            dLerp3 = d4 < 1.0d ? MathUtils.lerp(21.0d, 25.0d, (d4 - 0.5d) / 0.5d) : d2;
                        }
                    }
                } else {
                    dLerp3 = 92.0d;
                    if (d4 > -1.0d) {
                        if (d4 < 0.0d) {
                            dLerp4 = MathUtils.lerp(92.0d, 92.0d, (d4 - (-1.0d)) / 1.0d);
                        } else if (d4 < 0.5d) {
                            dLerp4 = MathUtils.lerp(92.0d, 88.0d, (d4 - 0.0d) / 0.5d);
                        } else {
                            d2 = 85.0d;
                            if (d4 < 1.0d) {
                                dLerp4 = MathUtils.lerp(88.0d, 85.0d, (d4 - 0.5d) / 0.5d);
                            }
                        }
                        dLerp3 = dLerp4;
                    }
                }
                return Double.valueOf(dLerp3);
            case 27:
                return new ContrastCurve(1.0d, 1.0d, 3.0d, 4.5d);
            case 28:
                return ((DynamicScheme) obj).secondaryPalette;
            default:
                return Double.valueOf(ColorSpec2021.isMonochrome((DynamicScheme) obj) ? 70.0d : 80.0d);
        }
    }
}
