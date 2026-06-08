package com.google.ux.material.libmonet.hct;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.google.ux.material.libmonet.utils.ColorUtils;
import com.google.ux.material.libmonet.utils.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Hct {
    public final int argb;
    public final double chroma;
    public final double hue;
    public final double tone;

    public Hct(int i) {
        this.argb = i;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        int i2 = i & 255;
        double dLinearized = ColorUtils.linearized((16711680 & i) >> 16);
        double dLinearized2 = ColorUtils.linearized((65280 & i) >> 8);
        double dLinearized3 = ColorUtils.linearized(i2);
        double d = (0.18051042d * dLinearized3) + (0.35762064d * dLinearized2) + (0.41233895d * dLinearized);
        double d2 = (0.0722d * dLinearized3) + (0.7152d * dLinearized2) + (0.2126d * dLinearized);
        double d3 = (dLinearized3 * 0.95034478d) + (dLinearized2 * 0.11916382d) + (dLinearized * 0.01932141d);
        double[][] dArr = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[2] * d3) + (dArr2[1] * d2) + (dArr2[0] * d);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[2] * d3) + (dArr3[1] * d2) + (dArr3[0] * d);
        double[] dArr4 = dArr[2];
        double d6 = (d3 * dArr4[2]) + (d2 * dArr4[1]) + (d * dArr4[0]);
        double[] dArr5 = viewingConditions.rgbD;
        double d7 = viewingConditions.c;
        double d8 = viewingConditions.aw;
        double d9 = dArr5[0] * d4;
        double d10 = dArr5[1] * d5;
        double d11 = dArr5[2] * d6;
        double d12 = viewingConditions.fl;
        double dPow = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d9, d12, 100.0d), 0.42d);
        double dPow2 = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d10, d12, 100.0d), 0.42d);
        double dPow3 = Math.pow(KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m(d11, d12, 100.0d), 0.42d);
        double dM$1 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d9, 400.0d, dPow) / (dPow + 27.13d);
        double dM$12 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d10, 400.0d, dPow2) / (dPow2 + 27.13d);
        double dM$13 = KeyguardPreviewRenderer$$ExternalSyntheticOutline0.m$1(d11, 400.0d, dPow3) / (dPow3 + 27.13d);
        double d13 = ((((-12.0d) * dM$12) + (dM$1 * 11.0d)) + dM$13) / 11.0d;
        double dM$14 = CubicBezierEasing$$ExternalSyntheticOutline0.m$1(dM$13, 2.0d, dM$1 + dM$12, 9.0d);
        double d14 = dM$12 * 20.0d;
        double dM = CubicBezierEasing$$ExternalSyntheticOutline0.m(dM$13, 21.0d, (dM$1 * 20.0d) + d14, 20.0d);
        double d15 = (((dM$1 * 40.0d) + d14) + dM$13) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(dM$14, d13));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double radians = Math.toRadians(degrees);
        double dPow4 = (Math.pow((viewingConditions.nbb * d15) / d8, viewingConditions.z * d7) * 100.0d) / 100.0d;
        Math.sqrt(dPow4);
        double dPow5 = Math.pow((Math.hypot(d13, dM$14) * (((((Math.cos(Math.toRadians(degrees < 20.14d ? degrees + 360.0d : degrees) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.nc) * viewingConditions.ncb)) / (dM + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
        double dSqrt = Math.sqrt(dPow4) * dPow5;
        double d16 = viewingConditions.flRoot * dSqrt;
        Math.sqrt((dPow5 * d7) / (d8 + 4.0d));
        Math.log1p(d16 * 0.0228d);
        Math.cos(radians);
        Math.sin(radians);
        this.hue = degrees;
        this.chroma = dSqrt;
        this.tone = (ColorUtils.labF(MathUtils.matrixMultiply(new double[]{ColorUtils.linearized(ColorUtils.redFromArgb(i)), ColorUtils.linearized(ColorUtils.greenFromArgb(i)), ColorUtils.linearized(i2)}, ColorUtils.SRGB_TO_XYZ)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public static Hct from(double d, double d2, double d3) {
        int iDelinearized;
        int i;
        int iDelinearized2;
        double[] dArr;
        double d4;
        double d5;
        char c;
        int i2;
        int i3;
        int iCeil;
        double dFloor;
        double[] dArr2;
        double d6;
        double d7;
        double d8;
        double d9;
        double[] dArrMatrixMultiply;
        if (d2 >= 1.0E-4d && d3 >= 1.0E-4d && d3 <= 99.9999d) {
            double dSanitizeDegreesDouble = (MathUtils.sanitizeDegreesDouble(d) / 180.0d) * 3.141592653589793d;
            double dYFromLstar = ColorUtils.yFromLstar(d3);
            double dSqrt = Math.sqrt(dYFromLstar) * 11.0d;
            ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
            double d10 = 1.0d;
            double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
            double d11 = 2.0d;
            double dCos = (Math.cos(dSanitizeDegreesDouble + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * viewingConditions.nc * viewingConditions.ncb;
            double dSin = Math.sin(dSanitizeDegreesDouble);
            double dCos2 = Math.cos(dSanitizeDegreesDouble);
            int i4 = 0;
            while (true) {
                double d12 = d10;
                dArr = HctSolver.Y_FROM_LINRGB;
                d4 = d11;
                if (i4 >= 5) {
                    d5 = dSanitizeDegreesDouble;
                    c = 2;
                    i2 = 1;
                    i3 = 8;
                    break;
                }
                c = 2;
                double d13 = dSqrt / 100.0d;
                i3 = 8;
                i2 = 1;
                double dPow2 = Math.pow(((d2 == 0.0d || dSqrt == 0.0d) ? 0.0d : d2 / Math.sqrt(d13)) * dPow, 1.1111111111111112d);
                d5 = dSanitizeDegreesDouble;
                double dPow3 = (Math.pow(d13, (d12 / viewingConditions.c) / viewingConditions.z) * viewingConditions.aw) / viewingConditions.nbb;
                double d14 = (((0.305d + dPow3) * 23.0d) * dPow2) / (((dPow2 * 108.0d) * dSin) + (((dPow2 * 11.0d) * dCos2) + (23.0d * dCos)));
                double d15 = d14 * dCos2;
                double d16 = d14 * dSin;
                double d17 = dPow3 * 460.0d;
                dArrMatrixMultiply = MathUtils.matrixMultiply(new double[]{HctSolver.inverseChromaticAdaptation(CubicBezierEasing$$ExternalSyntheticOutline0.m(d16, 288.0d, (451.0d * d15) + d17, 1403.0d)), HctSolver.inverseChromaticAdaptation(CubicBezierEasing$$ExternalSyntheticOutline0.m$1(d16, 261.0d, d17 - (891.0d * d15), 1403.0d)), HctSolver.inverseChromaticAdaptation(CubicBezierEasing$$ExternalSyntheticOutline0.m$1(d16, 6300.0d, d17 - (d15 * 220.0d), 1403.0d))}, HctSolver.LINRGB_FROM_SCALED_DISCOUNT);
                double d18 = dArrMatrixMultiply[0];
                if (d18 < 0.0d) {
                    break;
                }
                double d19 = dArrMatrixMultiply[1];
                if (d19 < 0.0d) {
                    break;
                }
                double d20 = dArrMatrixMultiply[2];
                if (d20 < 0.0d) {
                    break;
                }
                double d21 = (dArr[2] * d20) + (dArr[1] * d19) + (dArr[0] * d18);
                if (d21 <= 0.0d) {
                    break;
                }
                if (i4 == 4) {
                    break;
                }
                double d22 = d21 - dYFromLstar;
                if (Math.abs(d22) < 0.002d) {
                    break;
                }
                dSqrt -= (d22 * dSqrt) / (d21 * d4);
                i4++;
                d10 = d12;
                d11 = d4;
                dSanitizeDegreesDouble = d5;
            }
            double d23 = dArrMatrixMultiply[0];
            iDelinearized2 = (d23 > 100.01d || dArrMatrixMultiply[1] > 100.01d || dArrMatrixMultiply[2] > 100.01d) ? 0 : (ColorUtils.delinearized(dArrMatrixMultiply[2]) & 255) | ((ColorUtils.delinearized(d23) & 255) << 16) | DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT | ((ColorUtils.delinearized(dArrMatrixMultiply[1]) & 255) << 8);
            if (iDelinearized2 == 0) {
                double[] dArr3 = new double[3];
                dArr3[0] = -1.0d;
                dArr3[i2] = -1.0d;
                dArr3[c] = -1.0d;
                double[] dArr4 = dArr3;
                boolean z = false;
                int i5 = 0;
                double d24 = 0.0d;
                double d25 = 0.0d;
                int i6 = i2;
                while (i5 < 12) {
                    double d26 = dArr[0];
                    double d27 = dArr[i2];
                    double d28 = dArr[c];
                    double d29 = i5 % 4 <= i2 ? 0.0d : 100.0d;
                    double d30 = i5 % 2 == 0 ? 0.0d : 100.0d;
                    if (i5 < 4) {
                        double dM$1 = CubicBezierEasing$$ExternalSyntheticOutline0.m$1(d30, d28, dYFromLstar - (d27 * d29), d26);
                        if (HctSolver.isBounded(dM$1)) {
                            dArr2 = new double[3];
                            dArr2[0] = dM$1;
                            dArr2[1] = d29;
                            dArr2[c] = d30;
                        } else {
                            dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                        }
                    } else if (i5 < i3) {
                        double dM$12 = CubicBezierEasing$$ExternalSyntheticOutline0.m$1(d29, d28, dYFromLstar - (d30 * d26), d27);
                        double d31 = d29;
                        if (HctSolver.isBounded(dM$12)) {
                            dArr2 = new double[3];
                            dArr2[0] = d30;
                            dArr2[1] = dM$12;
                            dArr2[c] = d31;
                        } else {
                            dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                        }
                    } else {
                        double d32 = d29;
                        double dM$13 = CubicBezierEasing$$ExternalSyntheticOutline0.m$1(d30, d27, dYFromLstar - (d32 * d26), d28);
                        if (HctSolver.isBounded(dM$13)) {
                            dArr2 = new double[3];
                            dArr2[0] = d32;
                            dArr2[1] = d30;
                            dArr2[c] = dM$13;
                        } else {
                            dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                        }
                    }
                    if (dArr2[0] < 0.0d) {
                        d7 = d25;
                        d9 = d24;
                    } else {
                        double dHueOf = HctSolver.hueOf(dArr2);
                        if (z) {
                            if (i6 == 0) {
                                double d33 = d24;
                                double d34 = d25;
                                boolean zAreInCyclicOrder = HctSolver.areInCyclicOrder(d33, dHueOf, d34);
                                d9 = d33;
                                d6 = dHueOf;
                                d7 = d34;
                                if (zAreInCyclicOrder) {
                                    d8 = d9;
                                }
                            } else {
                                d6 = dHueOf;
                                d7 = d25;
                                d8 = d24;
                            }
                            double d35 = d6;
                            double d36 = d5;
                            double d37 = d8;
                            d5 = d36;
                            if (HctSolver.areInCyclicOrder(d8, d36, d35)) {
                                d24 = d37;
                                dArr4 = dArr2;
                                d25 = d35;
                            } else {
                                d25 = d7;
                                dArr3 = dArr2;
                                d24 = d35;
                            }
                            i6 = 0;
                        } else {
                            d24 = dHueOf;
                            d25 = d24;
                            dArr3 = dArr2;
                            dArr4 = dArr3;
                            z = true;
                        }
                        i5++;
                        i2 = 1;
                        i3 = 8;
                    }
                    d24 = d9;
                    d25 = d7;
                    i5++;
                    i2 = 1;
                    i3 = 8;
                }
                double[][] dArr5 = {dArr3, dArr4};
                double[] dArr6 = dArr5[0];
                double dHueOf2 = HctSolver.hueOf(dArr6);
                double[] dArr7 = dArr5[1];
                for (int i7 = 0; i7 < 3; i7++) {
                    double d38 = dArr6[i7];
                    double d39 = dArr7[i7];
                    if (d38 != d39) {
                        if (d38 < d39) {
                            iCeil = (int) Math.floor(HctSolver.trueDelinearized(d38) - 0.5d);
                            dFloor = Math.ceil(HctSolver.trueDelinearized(dArr7[i7]) - 0.5d);
                        } else {
                            iCeil = (int) Math.ceil(HctSolver.trueDelinearized(d38) - 0.5d);
                            dFloor = Math.floor(HctSolver.trueDelinearized(dArr7[i7]) - 0.5d);
                        }
                        int i8 = (int) dFloor;
                        for (int i9 = 0; i9 < 8 && Math.abs(i8 - iCeil) > 1; i9++) {
                            int iFloor = (int) Math.floor(((double) (iCeil + i8)) / d4);
                            double d40 = HctSolver.CRITICAL_PLANES[iFloor];
                            double d41 = dArr6[i7];
                            double d42 = (d40 - d41) / (dArr7[i7] - d41);
                            double d43 = dArr6[0];
                            double d44 = ((dArr7[0] - d43) * d42) + d43;
                            double d45 = dArr6[1];
                            double d46 = ((dArr7[1] - d45) * d42) + d45;
                            double d47 = dArr6[c];
                            double d48 = ((dArr7[c] - d47) * d42) + d47;
                            double[] dArr8 = new double[3];
                            dArr8[0] = d44;
                            dArr8[1] = d46;
                            dArr8[c] = d48;
                            double dHueOf3 = HctSolver.hueOf(dArr8);
                            double d49 = dHueOf2;
                            if (HctSolver.areInCyclicOrder(d49, d5, dHueOf3)) {
                                i8 = iFloor;
                                dArr7 = dArr8;
                                dHueOf2 = d49;
                            } else {
                                iCeil = iFloor;
                                dArr6 = dArr8;
                                dHueOf2 = dHueOf3;
                            }
                        }
                        dHueOf2 = dHueOf2;
                    }
                }
                double d50 = (dArr6[0] + dArr7[0]) / d4;
                double d51 = (dArr6[1] + dArr7[1]) / d4;
                double d52 = (dArr6[c] + dArr7[c]) / d4;
                double[] dArr9 = new double[3];
                dArr9[0] = d50;
                dArr9[1] = d51;
                dArr9[c] = d52;
                int iDelinearized3 = ColorUtils.delinearized(dArr9[0]);
                int iDelinearized4 = ColorUtils.delinearized(dArr9[1]);
                int iDelinearized5 = ColorUtils.delinearized(dArr9[c]);
                i = ((iDelinearized3 & 255) << 16) | DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT | ((iDelinearized4 & 255) << 8);
                iDelinearized = iDelinearized5 & 255;
            }
            return new Hct(iDelinearized2);
        }
        iDelinearized = ColorUtils.delinearized(ColorUtils.yFromLstar(d3)) & 255;
        i = (iDelinearized << 16) | DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT | (iDelinearized << 8);
        iDelinearized2 = iDelinearized | i;
        return new Hct(iDelinearized2);
    }

    public static boolean isBlue(double d) {
        return d >= 250.0d && d < 270.0d;
    }

    public static boolean isCyan(double d) {
        return d >= 170.0d && d < 207.0d;
    }

    public static boolean isYellow(double d) {
        return d >= 105.0d && d < 125.0d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HCT(");
        sb.append((int) Math.round(this.hue));
        sb.append(", ");
        sb.append((int) Math.round(this.chroma));
        sb.append(", ");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, (int) Math.round(this.tone), ")");
    }
}
