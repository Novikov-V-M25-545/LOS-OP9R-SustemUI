package androidx.core.content.res;

import android.graphics.Color;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CamColor {
    public final float mAstar;
    public final float mBstar;
    public final float mChroma;
    public final float mHue;
    public final float mJ;
    public final float mJstar;

    public CamColor(float f, float f2, float f3, float f4, float f5, float f6) {
        this.mHue = f;
        this.mChroma = f2;
        this.mJ = f3;
        this.mJstar = f4;
        this.mAstar = f5;
        this.mBstar = f6;
    }

    public static CamColor fromColor(int i) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        fromColorInViewingConditions(i, ViewingConditions.DEFAULT, fArr, fArr2);
        return new CamColor(fArr2[0], fArr2[1], fArr[0], fArr[4], fArr[5], fArr[6]);
    }

    public static void fromColorInViewingConditions(int i, ViewingConditions viewingConditions, float[] fArr, float[] fArr2) {
        float fLinearized = CamUtils.linearized(Color.red(i));
        float fLinearized2 = CamUtils.linearized(Color.green(i));
        float fLinearized3 = CamUtils.linearized(Color.blue(i));
        float[][] fArr3 = CamUtils.SRGB_TO_XYZ;
        float[] fArr4 = fArr3[0];
        float f = (fArr4[2] * fLinearized3) + (fArr4[1] * fLinearized2) + (fArr4[0] * fLinearized);
        fArr2[0] = f;
        float[] fArr5 = fArr3[1];
        float f2 = (fArr5[2] * fLinearized3) + (fArr5[1] * fLinearized2) + (fArr5[0] * fLinearized);
        fArr2[1] = f2;
        float[] fArr6 = fArr3[2];
        float f3 = (fLinearized3 * fArr6[2]) + (fLinearized2 * fArr6[1]) + (fLinearized * fArr6[0]);
        fArr2[2] = f3;
        float[][] fArr7 = CamUtils.XYZ_TO_CAM16RGB;
        float[] fArr8 = fArr7[0];
        float f4 = (fArr8[2] * f3) + (fArr8[1] * f2) + (fArr8[0] * f);
        float[] fArr9 = fArr7[1];
        float f5 = (fArr9[2] * f3) + (fArr9[1] * f2) + (fArr9[0] * f);
        float[] fArr10 = fArr7[2];
        float f6 = (f3 * fArr10[2]) + (f2 * fArr10[1]) + (f * fArr10[0]);
        float[] fArr11 = viewingConditions.mRgbD;
        float f7 = viewingConditions.mFlRoot;
        float f8 = viewingConditions.mC;
        float f9 = viewingConditions.mAw;
        float f10 = fArr11[0] * f4;
        float f11 = fArr11[1] * f5;
        float f12 = fArr11[2] * f6;
        float f13 = viewingConditions.mFl;
        float fPow = (float) Math.pow(((double) (Math.abs(f10) * f13)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f11) * f13)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f12) * f13)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f14 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * viewingConditions.mNbb) / f9, viewingConditions.mZ * f8)) * 100.0f;
        float fSqrt = (4.0f / f8) * ((float) Math.sqrt(fPow4 / 100.0f)) * (f9 + 4.0f) * f7;
        float fSqrt2 = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, viewingConditions.mN), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? fAtan2 + 360.0f : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * viewingConditions.mNc) * viewingConditions.mNcb) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d));
        float f20 = fSqrt2 * f7;
        float fSqrt3 = ((float) Math.sqrt((r0 * f8) / r10)) * 50.0f;
        float f21 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * f20) + 1.0f)) * 43.85965f;
        double d2 = f19;
        float fCos = ((float) Math.cos(d2)) * fLog;
        float fSin = fLog * ((float) Math.sin(d2));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt2;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fSqrt;
            fArr[2] = f20;
            fArr[3] = fSqrt3;
            fArr[4] = f21;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    public static CamColor fromJch(float f, float f2, float f3) {
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        float f4 = viewingConditions.mC;
        Math.sqrt(((double) f) / 100.0d);
        float f5 = viewingConditions.mAw + 4.0f;
        float f6 = viewingConditions.mFlRoot * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(r1))) * viewingConditions.mC) / f5);
        float f7 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) f6) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new CamColor(f3, f2, f, f7, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    public static int toColor(float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        float f10 = f2;
        if (f10 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return CamUtils.intFromLStar(f3);
        }
        float f11 = 0.0f;
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float f12 = 0.0f;
        boolean z = true;
        CamColor camColor = null;
        float f13 = f10;
        while (Math.abs(f12 - f10) >= 0.4f) {
            float f14 = 100.0f;
            float f15 = 1000.0f;
            float f16 = f11;
            float f17 = 1000.0f;
            CamColor camColor2 = null;
            while (true) {
                if (Math.abs(f16 - f14) <= 0.01f) {
                    f4 = fMin;
                    f5 = f10;
                    f6 = f11;
                    f7 = f13;
                    f8 = 2.0f;
                    break;
                }
                float f18 = ((f14 - f16) / 2.0f) + f16;
                f6 = f11;
                int iViewed = fromJch(f18, f13, fMin).viewed(ViewingConditions.DEFAULT);
                float fLStarFromInt = CamUtils.lStarFromInt(iViewed);
                float fAbs = Math.abs(f3 - fLStarFromInt);
                if (fAbs < 0.2f) {
                    CamColor camColorFromColor = fromColor(iViewed);
                    f8 = 2.0f;
                    f5 = f10;
                    CamColor camColorFromJch = fromJch(camColorFromColor.mJ, camColorFromColor.mChroma, fMin);
                    f4 = fMin;
                    float f19 = camColorFromColor.mJstar - camColorFromJch.mJstar;
                    float f20 = camColorFromColor.mAstar - camColorFromJch.mAstar;
                    float f21 = camColorFromColor.mBstar - camColorFromJch.mBstar;
                    double dSqrt = Math.sqrt((f21 * f21) + (f20 * f20) + (f19 * f19));
                    f9 = fLStarFromInt;
                    f7 = f13;
                    float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                    if (fPow <= 1.0f) {
                        f17 = fPow;
                        camColor2 = camColorFromColor;
                        f15 = fAbs;
                    }
                } else {
                    f4 = fMin;
                    f5 = f10;
                    f9 = fLStarFromInt;
                    f7 = f13;
                    f8 = 2.0f;
                }
                if (f15 == f6 && f17 == f6) {
                    break;
                }
                if (f9 < f3) {
                    f16 = f18;
                } else {
                    f14 = f18;
                }
                f13 = f7;
                f11 = f6;
                f10 = f5;
                fMin = f4;
            }
            if (!z) {
                if (camColor2 == null) {
                    f10 = f7;
                } else {
                    f12 = f7;
                    camColor = camColor2;
                    f10 = f5;
                }
                f13 = ((f10 - f12) / f8) + f12;
                f11 = f6;
            } else {
                if (camColor2 != null) {
                    return camColor2.viewed(viewingConditions);
                }
                f13 = ((f5 - f12) / f8) + f12;
                z = false;
                f11 = f6;
                f10 = f5;
            }
            fMin = f4;
        }
        return camColor == null ? CamUtils.intFromLStar(f3) : camColor.viewed(viewingConditions);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int viewed(androidx.core.content.res.ViewingConditions r20) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamColor.viewed(androidx.core.content.res.ViewingConditions):int");
    }
}
