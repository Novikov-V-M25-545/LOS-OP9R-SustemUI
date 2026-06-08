package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Rgb extends ColorSpace {
    public static final Rgb$$ExternalSyntheticLambda2 DoubleIdentity = new Rgb$$ExternalSyntheticLambda2();
    public final Function1 eotf;
    public final Rgb$$ExternalSyntheticLambda0 eotfFunc;
    public final DoubleFunction eotfOrig;
    public final float[] inverseTransform;
    public final boolean isSrgb;
    public final float max;
    public final float min;
    public final Function1 oetf;
    public final Rgb$$ExternalSyntheticLambda0 oetfFunc;
    public final DoubleFunction oetfOrig;
    public final float[] primaries;
    public final TransferParameters transferParameters;
    public final float[] transform;
    public final WhitePoint whitePoint;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static float area(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
            return f7 < 0.0f ? -f7 : f7;
        }
    }

    public Rgb(String str, float[] fArr, WhitePoint whitePoint, TransferParameters transferParameters, int i) {
        double d;
        Rgb$Companion$$ExternalSyntheticLambda0 rgb$Companion$$ExternalSyntheticLambda0;
        Rgb$Companion$$ExternalSyntheticLambda0 rgb$Companion$$ExternalSyntheticLambda02;
        double d2 = transferParameters.gamma;
        int i2 = 0;
        int i3 = 1;
        boolean z = d2 == -3.0d;
        double d3 = transferParameters.f;
        double d4 = transferParameters.e;
        if (z) {
            d = -3.0d;
            rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(4);
            rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(5);
                rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
                VarHandle.storeStoreFence();
            } else if (d4 == 0.0d && d3 == 0.0d) {
                rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(6);
                rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
                VarHandle.storeStoreFence();
            } else {
                rgb$Companion$$ExternalSyntheticLambda0 = new Rgb$Companion$$ExternalSyntheticLambda0(7);
                rgb$Companion$$ExternalSyntheticLambda0.f$0 = transferParameters;
                VarHandle.storeStoreFence();
            }
        }
        if (d2 == d) {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(i2);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else if (d2 == -2.0d) {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(i3);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else if (d4 == 0.0d && d3 == 0.0d) {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(2);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        } else {
            rgb$Companion$$ExternalSyntheticLambda02 = new Rgb$Companion$$ExternalSyntheticLambda0(3);
            rgb$Companion$$ExternalSyntheticLambda02.f$0 = transferParameters;
            VarHandle.storeStoreFence();
        }
        this(str, fArr, whitePoint, null, rgb$Companion$$ExternalSyntheticLambda0, rgb$Companion$$ExternalSyntheticLambda02, 0.0f, 1.0f, transferParameters, i);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rgb.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Rgb rgb = (Rgb) obj;
        TransferParameters transferParameters = rgb.transferParameters;
        if (Float.compare(rgb.min, this.min) != 0 || Float.compare(rgb.max, this.max) != 0 || !Intrinsics.areEqual(this.whitePoint, rgb.whitePoint) || !Arrays.equals(this.primaries, rgb.primaries)) {
            return false;
        }
        TransferParameters transferParameters2 = this.transferParameters;
        if (transferParameters2 != null) {
            return Intrinsics.areEqual(transferParameters2, transferParameters);
        }
        if (transferParameters == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.oetfOrig, rgb.oetfOrig)) {
            return Intrinsics.areEqual(this.eotfOrig, rgb.eotfOrig);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return this.max;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return this.min;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.primaries) + ((this.whitePoint.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.min;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.max;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int iHashCode2 = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        if (transferParameters != null) {
            return iHashCode2;
        }
        return this.eotfOrig.hashCode() + ((this.oetfOrig.hashCode() + (iHashCode2 * 31)) * 31);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean isSrgb() {
        return this.isSrgb;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics_release(float f, float f2, float f3) {
        double d = f;
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.eotfFunc;
        float fInvoke = (float) rgb$$ExternalSyntheticLambda0.invoke(d);
        float fInvoke2 = (float) rgb$$ExternalSyntheticLambda0.invoke(f2);
        float fInvoke3 = (float) rgb$$ExternalSyntheticLambda0.invoke(f3);
        float[] fArr = this.transform;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fInvoke3) + ((fArr[3] * fInvoke2) + (fArr[0] * fInvoke)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fInvoke3) + (fArr[4] * fInvoke2) + (fArr[1] * fInvoke))));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics_release(float f, float f2, float f3) {
        double d = f;
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.eotfFunc;
        float fInvoke = (float) rgb$$ExternalSyntheticLambda0.invoke(d);
        float fInvoke2 = (float) rgb$$ExternalSyntheticLambda0.invoke(f2);
        float fInvoke3 = (float) rgb$$ExternalSyntheticLambda0.invoke(f3);
        float[] fArr = this.transform;
        return (fArr[8] * fInvoke3) + (fArr[5] * fInvoke2) + (fArr[2] * fInvoke);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public final long mo468xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = this.inverseTransform;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.oetfFunc;
        return ColorKt.Color((float) rgb$$ExternalSyntheticLambda0.invoke(f5), (float) rgb$$ExternalSyntheticLambda0.invoke(f6), (float) rgb$$ExternalSyntheticLambda0.invoke(f7), f4, colorSpace);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Rgb(java.lang.String r33, float[] r34, androidx.compose.ui.graphics.colorspace.WhitePoint r35, float[] r36, androidx.compose.ui.graphics.colorspace.DoubleFunction r37, androidx.compose.ui.graphics.colorspace.DoubleFunction r38, float r39, float r40, androidx.compose.ui.graphics.colorspace.TransferParameters r41, int r42) {
        /*
            Method dump skipped, instruction units count: 665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Rgb.<init>(java.lang.String, float[], androidx.compose.ui.graphics.colorspace.WhitePoint, float[], androidx.compose.ui.graphics.colorspace.DoubleFunction, androidx.compose.ui.graphics.colorspace.DoubleFunction, float, float, androidx.compose.ui.graphics.colorspace.TransferParameters, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.ui.graphics.colorspace.DoubleFunction] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.ui.graphics.colorspace.DoubleFunction] */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda3] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, double d, float f, float f2, int i) {
        ?? r11;
        ?? rgb$$ExternalSyntheticLambda3 = DoubleIdentity;
        if (d == 1.0d) {
            r11 = rgb$$ExternalSyntheticLambda3;
        } else {
            Rgb$$ExternalSyntheticLambda3 rgb$$ExternalSyntheticLambda32 = new Rgb$$ExternalSyntheticLambda3(0);
            rgb$$ExternalSyntheticLambda32.f$0 = d;
            VarHandle.storeStoreFence();
            r11 = rgb$$ExternalSyntheticLambda32;
        }
        if (d != 1.0d) {
            rgb$$ExternalSyntheticLambda3 = new Rgb$$ExternalSyntheticLambda3(1);
            rgb$$ExternalSyntheticLambda3.f$0 = d;
            VarHandle.storeStoreFence();
        }
        this(str, fArr, whitePoint, null, r11, rgb$$ExternalSyntheticLambda3, f, f2, new TransferParameters(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
