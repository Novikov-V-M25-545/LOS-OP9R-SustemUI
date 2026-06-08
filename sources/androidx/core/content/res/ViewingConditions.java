package androidx.core.content.res;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewingConditions {
    public static final ViewingConditions DEFAULT;
    public float mAw;
    public float mC;
    public float mFl;
    public float mFlRoot;
    public float mN;
    public float mNbb;
    public float mNc;
    public float mNcb;
    public float[] mRgbD;
    public float mZ;

    static {
        float fYFromLStar = (float) ((((double) CamUtils.yFromLStar()) * 63.66197723675813d) / 100.0d);
        float[] fArr = CamUtils.WHITE_POINT_D65;
        float f = fArr[0];
        float[][] fArr2 = CamUtils.XYZ_TO_CAM16RGB;
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = (fArr3[1] * f3) + f2;
        float f5 = fArr[2];
        float f6 = (fArr3[2] * f5) + f4;
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[2] * f5) + (fArr4[1] * f3) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f8 = (f5 * fArr5[2]) + (f3 * fArr5[1]) + (f * fArr5[0]);
        float f9 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fYFromLStar) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f6) * fExp) + 1.0f) - fExp, (((100.0f / f7) * fExp) + 1.0f) - fExp, (((100.0f / f8) * fExp) + 1.0f) - fExp};
        float f10 = 1.0f / ((5.0f * fYFromLStar) + 1.0f);
        float f11 = f10 * f10 * f10 * f10;
        float f12 = 1.0f - f11;
        float fCbrt = (0.1f * f12 * f12 * ((float) Math.cbrt(((double) fYFromLStar) * 5.0d))) + (f11 * fYFromLStar);
        float fYFromLStar2 = CamUtils.yFromLStar() / fArr[1];
        double d2 = fYFromLStar2;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float f13 = f9;
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f6)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f7)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f8)) / 100.0d, 0.42d)};
        float f14 = fArr7[0];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr7[1];
        float f17 = (f16 * 400.0f) / (f16 + 27.13f);
        float f18 = fArr7[2];
        float[] fArr8 = {f15, f17, (400.0f * f18) / (f18 + 27.13f)};
        float f19 = ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow;
        float fPow2 = (float) Math.pow(fCbrt, 0.25d);
        ViewingConditions viewingConditions = new ViewingConditions();
        viewingConditions.mN = fYFromLStar2;
        viewingConditions.mAw = f19;
        viewingConditions.mNbb = fPow;
        viewingConditions.mNcb = fPow;
        viewingConditions.mC = f13;
        viewingConditions.mNc = 1.0f;
        viewingConditions.mRgbD = fArr6;
        viewingConditions.mFl = fCbrt;
        viewingConditions.mFlRoot = fPow2;
        viewingConditions.mZ = fSqrt;
        VarHandle.storeStoreFence();
        DEFAULT = viewingConditions;
    }
}
