package androidx.core.graphics;

import android.graphics.Color;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorUtils {
    public static final ThreadLocal TEMP_ARRAY = new ThreadLocal();

    public static void RGBToXYZ(int i, int i2, int i3, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d = ((double) i) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) i2) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) i3) / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        dArr[1] = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
    }

    public static int XYZToColor(double d, double d2, double d3) {
        double dM = CubicBezierEasing$$ExternalSyntheticOutline0.m(d3, -0.4986d, ((-1.5372d) * d2) + (3.2406d * d), 100.0d);
        double dM2 = CubicBezierEasing$$ExternalSyntheticOutline0.m(d3, 0.0415d, (1.8758d * d2) + ((-0.9689d) * d), 100.0d);
        double dM3 = CubicBezierEasing$$ExternalSyntheticOutline0.m(d3, 1.057d, ((-0.204d) * d2) + (0.0557d * d), 100.0d);
        return Color.rgb(constrain((int) Math.round((dM > 0.0031308d ? (Math.pow(dM, 0.4166666666666667d) * 1.055d) - 0.055d : dM * 12.92d) * 255.0d)), constrain((int) Math.round((dM2 > 0.0031308d ? (Math.pow(dM2, 0.4166666666666667d) * 1.055d) - 0.055d : dM2 * 12.92d) * 255.0d)), constrain((int) Math.round((dM3 > 0.0031308d ? (Math.pow(dM3, 0.4166666666666667d) * 1.055d) - 0.055d : dM3 * 12.92d) * 255.0d)));
    }

    public static int blendARGB(int i, float f, int i2) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static double calculateContrast(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
        }
        if (Color.alpha(i) < 255) {
            i = compositeColors(i, i2);
        }
        double dCalculateLuminance = calculateLuminance(i) + 0.05d;
        double dCalculateLuminance2 = calculateLuminance(i2) + 0.05d;
        return Math.max(dCalculateLuminance, dCalculateLuminance2) / Math.min(dCalculateLuminance, dCalculateLuminance2);
    }

    public static double calculateLuminance(int i) {
        ThreadLocal threadLocal = TEMP_ARRAY;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        RGBToXYZ(Color.red(i), Color.green(i), Color.blue(i), dArr);
        return dArr[1] / 100.0d;
    }

    public static void colorToHSL(int i, float[] fArr) {
        float f;
        float fAbs;
        float fRed = Color.red(i) / 255.0f;
        float fGreen = Color.green(i) / 255.0f;
        float fBlue = Color.blue(i) / 255.0f;
        float fMax = Math.max(fRed, Math.max(fGreen, fBlue));
        float fMin = Math.min(fRed, Math.min(fGreen, fBlue));
        float f2 = fMax - fMin;
        float f3 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f = 0.0f;
            fAbs = 0.0f;
        } else {
            f = fMax == fRed ? ((fGreen - fBlue) / f2) % 6.0f : fMax == fGreen ? ((fBlue - fRed) / f2) + 2.0f : ((fRed - fGreen) / f2) + 4.0f;
            fAbs = f2 / (1.0f - Math.abs((2.0f * f3) - 1.0f));
        }
        float f4 = (f * 60.0f) % 360.0f;
        if (f4 < 0.0f) {
            f4 += 360.0f;
        }
        fArr[0] = f4 < 0.0f ? 0.0f : Math.min(f4, 360.0f);
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        fArr[2] = f3 >= 0.0f ? Math.min(f3, 1.0f) : 0.0f;
    }

    public static int compositeColors(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int i3 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i3, compositeComponent(Color.red(i), iAlpha2, Color.red(i2), iAlpha, i3), compositeComponent(Color.green(i), iAlpha2, Color.green(i2), iAlpha, i3), compositeComponent(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, i3));
    }

    public static int compositeComponent(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((255 - i2) * (i3 * i4)) + ((i * 255) * i2)) / (i5 * 255);
    }

    public static int constrain(int i) {
        if (i < 0) {
            return 0;
        }
        return Math.min(i, 255);
    }

    public static double pivotXyzComponent(double d) {
        return d > 0.008856d ? Math.pow(d, 0.3333333333333333d) : CubicBezierEasing$$ExternalSyntheticOutline0.m(d, 903.3d, 16.0d, 116.0d);
    }

    public static int setAlphaComponent(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & 16777215) | (i2 << 24);
    }
}
