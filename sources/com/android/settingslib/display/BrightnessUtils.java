package com.android.settingslib.display;

import android.os.SystemProperties;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BrightnessUtils {
    public static final boolean sDisableGammaConversion = SystemProperties.getBoolean("sys.brightness.disable_gamma_conversion", false);

    public static final float convertGammaToLinearFloat(int i, float f, float f2) {
        float fNorm = MathUtils.norm(0.0f, 65535.0f, i);
        if (sDisableGammaConversion) {
            return MathUtils.lerp(f, f2, fNorm);
        }
        return MathUtils.lerp(f, f2, MathUtils.constrain(fNorm <= 0.5f ? MathUtils.sq(fNorm / 0.5f) : MathUtils.exp((fNorm - 0.5599107f) / 0.17883277f) + 0.28466892f, 0.0f, 12.0f) / 12.0f);
    }

    public static final int convertLinearToGammaFloat(float f, float f2, float f3) {
        if (sDisableGammaConversion) {
            return Math.round(MathUtils.lerp(0, 65535, MathUtils.norm(f2, f3, f)));
        }
        float fNorm = MathUtils.norm(f2, f3, f) * 12.0f;
        return Math.round(MathUtils.lerp(0, 65535, fNorm <= 1.0f ? MathUtils.sqrt(fNorm) * 0.5f : (MathUtils.log(fNorm - 0.28466892f) * 0.17883277f) + 0.5599107f));
    }
}
