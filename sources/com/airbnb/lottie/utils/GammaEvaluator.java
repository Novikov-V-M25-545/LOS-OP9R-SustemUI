package com.airbnb.lottie.utils;

import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GammaEvaluator {
    public static float EOCF_sRGB(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float OECF_sRGB(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int evaluate(int i, float f, int i2) {
        if (i == i2 || f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float fEOCF_sRGB = EOCF_sRGB(((i >> 16) & 255) / 255.0f);
        float fEOCF_sRGB2 = EOCF_sRGB(((i >> 8) & 255) / 255.0f);
        float fEOCF_sRGB3 = EOCF_sRGB((i & 255) / 255.0f);
        float fEOCF_sRGB4 = EOCF_sRGB(((i2 >> 16) & 255) / 255.0f);
        float fEOCF_sRGB5 = EOCF_sRGB(((i2 >> 8) & 255) / 255.0f);
        float fEOCF_sRGB6 = EOCF_sRGB((i2 & 255) / 255.0f);
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f3, f2, f, f2);
        float fM2 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(fEOCF_sRGB4, fEOCF_sRGB, f, fEOCF_sRGB);
        float fM3 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(fEOCF_sRGB5, fEOCF_sRGB2, f, fEOCF_sRGB2);
        float fM4 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(fEOCF_sRGB6, fEOCF_sRGB3, f, fEOCF_sRGB3);
        float fOECF_sRGB = OECF_sRGB(fM2) * 255.0f;
        float fOECF_sRGB2 = OECF_sRGB(fM3) * 255.0f;
        return Math.round(OECF_sRGB(fM4) * 255.0f) | (Math.round(fOECF_sRGB) << 16) | (Math.round(fM * 255.0f) << 24) | (Math.round(fOECF_sRGB2) << 8);
    }
}
