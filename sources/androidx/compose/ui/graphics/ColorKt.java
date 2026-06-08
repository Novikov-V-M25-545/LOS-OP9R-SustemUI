package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Oklab;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.systemui.plugins.DarkIconDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorKt {
    /* JADX WARN: Removed duplicated region for block: B:106:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long Color(float r21, float r22, float r23, float r24, androidx.compose.ui.graphics.colorspace.ColorSpace r25) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.Color(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long UncheckedColor(float r17, float r18, float r19, float r20, androidx.compose.ui.graphics.colorspace.ColorSpace r21) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.UncheckedColor(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    /* JADX INFO: renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m443compositeOverOWjLjI(long j, long j2) {
        float f;
        float f2;
        long jM435convertvNxB06k = Color.m435convertvNxB06k(j, Color.m439getColorSpaceimpl(j2));
        float fM437getAlphaimpl = Color.m437getAlphaimpl(j2);
        float fM437getAlphaimpl2 = Color.m437getAlphaimpl(jM435convertvNxB06k);
        float f3 = 1.0f - fM437getAlphaimpl2;
        float f4 = (fM437getAlphaimpl * f3) + fM437getAlphaimpl2;
        float fM441getRedimpl = Color.m441getRedimpl(jM435convertvNxB06k);
        float fM441getRedimpl2 = Color.m441getRedimpl(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fM441getRedimpl2 * fM437getAlphaimpl) * f3) + (fM441getRedimpl * fM437getAlphaimpl2)) / f4;
        }
        float fM440getGreenimpl = Color.m440getGreenimpl(jM435convertvNxB06k);
        float fM440getGreenimpl2 = Color.m440getGreenimpl(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fM440getGreenimpl2 * fM437getAlphaimpl) * f3) + (fM440getGreenimpl * fM437getAlphaimpl2)) / f4;
        }
        float fM438getBlueimpl = Color.m438getBlueimpl(jM435convertvNxB06k);
        float fM438getBlueimpl2 = Color.m438getBlueimpl(j2);
        if (f4 != 0.0f) {
            f5 = (((fM438getBlueimpl2 * fM437getAlphaimpl) * f3) + (fM438getBlueimpl * fM437getAlphaimpl2)) / f4;
        }
        return UncheckedColor(f, f2, f5, f4, Color.m439getColorSpaceimpl(j2));
    }

    /* JADX INFO: renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m444lerpjxsXWHM(float f, long j, long j2) {
        Oklab oklab = ColorSpaces.Oklab;
        long jM435convertvNxB06k = Color.m435convertvNxB06k(j, oklab);
        long jM435convertvNxB06k2 = Color.m435convertvNxB06k(j2, oklab);
        float fM437getAlphaimpl = Color.m437getAlphaimpl(jM435convertvNxB06k);
        float fM441getRedimpl = Color.m441getRedimpl(jM435convertvNxB06k);
        float fM440getGreenimpl = Color.m440getGreenimpl(jM435convertvNxB06k);
        float fM438getBlueimpl = Color.m438getBlueimpl(jM435convertvNxB06k);
        float fM437getAlphaimpl2 = Color.m437getAlphaimpl(jM435convertvNxB06k2);
        float fM441getRedimpl2 = Color.m441getRedimpl(jM435convertvNxB06k2);
        float fM440getGreenimpl2 = Color.m440getGreenimpl(jM435convertvNxB06k2);
        float fM438getBlueimpl2 = Color.m438getBlueimpl(jM435convertvNxB06k2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return Color.m435convertvNxB06k(UncheckedColor(MathHelpersKt.lerp(fM441getRedimpl, fM441getRedimpl2, f), MathHelpersKt.lerp(fM440getGreenimpl, fM440getGreenimpl2, f), MathHelpersKt.lerp(fM438getBlueimpl, fM438getBlueimpl2, f), MathHelpersKt.lerp(fM437getAlphaimpl, fM437getAlphaimpl2, f), oklab), Color.m439getColorSpaceimpl(j2));
    }

    /* JADX INFO: renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m445toArgb8_81llA(long j) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        return (int) (Color.m435convertvNxB06k(j, ColorSpaces.Srgb) >>> 32);
    }

    public static long Color$default(int i, int i2, int i3) {
        return Color(((i & 255) << 16) | DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static final long Color(int i) {
        long j = ((long) i) << 32;
        int i2 = Color.$r8$clinit;
        return j;
    }

    public static final long Color(long j) {
        long j2 = j << 32;
        int i = Color.$r8$clinit;
        return j2;
    }
}
