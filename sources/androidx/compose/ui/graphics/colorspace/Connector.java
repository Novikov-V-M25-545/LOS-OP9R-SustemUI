package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class Connector {
    public final ColorSpace destination;
    public final float[] transform;
    public final ColorSpace transformDestination;
    public final ColorSpace transformSource;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RgbConnector extends Connector {
        public Rgb mDestination;
        public Rgb mSource;
        public float[] mTransform;

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        /* JADX INFO: renamed from: transformToColor-l2rxGTc$ui_graphics_release */
        public final long mo470transformToColorl2rxGTc$ui_graphics_release(long j) {
            float fM441getRedimpl = Color.m441getRedimpl(j);
            float fM440getGreenimpl = Color.m440getGreenimpl(j);
            float fM438getBlueimpl = Color.m438getBlueimpl(j);
            float fM437getAlphaimpl = Color.m437getAlphaimpl(j);
            Rgb rgb = this.mSource;
            float fInvoke = (float) rgb.eotfFunc.invoke(fM441getRedimpl);
            Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = rgb.eotfFunc;
            float fInvoke2 = (float) rgb$$ExternalSyntheticLambda0.invoke(fM440getGreenimpl);
            float fInvoke3 = (float) rgb$$ExternalSyntheticLambda0.invoke(fM438getBlueimpl);
            float[] fArr = this.mTransform;
            float f = (fArr[6] * fInvoke3) + (fArr[3] * fInvoke2) + (fArr[0] * fInvoke);
            float f2 = (fArr[7] * fInvoke3) + (fArr[4] * fInvoke2) + (fArr[1] * fInvoke);
            float f3 = (fArr[8] * fInvoke3) + (fArr[5] * fInvoke2) + (fArr[2] * fInvoke);
            Rgb rgb2 = this.mDestination;
            float fInvoke4 = (float) rgb2.oetfFunc.invoke(f);
            Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda02 = rgb2.oetfFunc;
            return ColorKt.Color(fInvoke4, (float) rgb$$ExternalSyntheticLambda02.invoke(f2), (float) rgb$$ExternalSyntheticLambda02.invoke(f3), fM437getAlphaimpl, rgb2);
        }
    }

    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, float[] fArr) {
        this.destination = colorSpace;
        this.transformSource = colorSpace2;
        this.transformDestination = colorSpace3;
        this.transform = fArr;
    }

    /* JADX INFO: renamed from: transformToColor-l2rxGTc$ui_graphics_release, reason: not valid java name */
    public long mo470transformToColorl2rxGTc$ui_graphics_release(long j) {
        float fM441getRedimpl = Color.m441getRedimpl(j);
        float fM440getGreenimpl = Color.m440getGreenimpl(j);
        float fM438getBlueimpl = Color.m438getBlueimpl(j);
        float fM437getAlphaimpl = Color.m437getAlphaimpl(j);
        ColorSpace colorSpace = this.transformSource;
        long xy$ui_graphics_release = colorSpace.toXy$ui_graphics_release(fM441getRedimpl, fM440getGreenimpl, fM438getBlueimpl);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (xy$ui_graphics_release >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (xy$ui_graphics_release & 4294967295L));
        float z$ui_graphics_release = colorSpace.toZ$ui_graphics_release(fM441getRedimpl, fM440getGreenimpl, fM438getBlueimpl);
        float[] fArr = this.transform;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            z$ui_graphics_release *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.transformDestination.mo468xyzaToColorJlNiLsg$ui_graphics_release(f, f2, z$ui_graphics_release, fM437getAlphaimpl, this.destination);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r9, androidx.compose.ui.graphics.colorspace.ColorSpace r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.model
            long r2 = androidx.compose.ui.graphics.colorspace.ColorModel.Rgb
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m466equalsimpl0(r0, r2)
            if (r0 == 0) goto Lf
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.adapt$default(r9)
            goto L10
        Lf:
            r0 = r9
        L10:
            long r4 = r10.model
            boolean r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m466equalsimpl0(r4, r2)
            if (r1 == 0) goto L1d
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = androidx.compose.ui.graphics.colorspace.ColorSpaceKt.adapt$default(r10)
            goto L1e
        L1d:
            r1 = r10
        L1e:
            r4 = 3
            if (r11 != r4) goto L69
            long r5 = r9.model
            boolean r11 = androidx.compose.ui.graphics.colorspace.ColorModel.m466equalsimpl0(r5, r2)
            long r5 = r10.model
            boolean r2 = androidx.compose.ui.graphics.colorspace.ColorModel.m466equalsimpl0(r5, r2)
            if (r11 == 0) goto L32
            if (r2 == 0) goto L32
            goto L69
        L32:
            if (r11 != 0) goto L36
            if (r2 == 0) goto L69
        L36:
            if (r11 == 0) goto L39
            goto L3a
        L39:
            r9 = r10
        L3a:
            androidx.compose.ui.graphics.colorspace.Rgb r9 = (androidx.compose.ui.graphics.colorspace.Rgb) r9
            androidx.compose.ui.graphics.colorspace.WhitePoint r9 = r9.whitePoint
            float[] r3 = androidx.compose.ui.graphics.colorspace.Illuminant.D50Xyz
            if (r11 == 0) goto L47
            float[] r11 = r9.toXyz$ui_graphics_release()
            goto L48
        L47:
            r11 = r3
        L48:
            if (r2 == 0) goto L4e
            float[] r3 = r9.toXyz$ui_graphics_release()
        L4e:
            r9 = 0
            r2 = r11[r9]
            r5 = r3[r9]
            float r2 = r2 / r5
            r5 = 1
            r6 = r11[r5]
            r7 = r3[r5]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r3 = r3[r7]
            float r11 = r11 / r3
            float[] r3 = new float[r4]
            r3[r9] = r2
            r3[r5] = r6
            r3[r7] = r11
            goto L6a
        L69:
            r3 = 0
        L6a:
            r8.<init>(r10, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Connector.<init>(androidx.compose.ui.graphics.colorspace.ColorSpace, androidx.compose.ui.graphics.colorspace.ColorSpace, int):void");
    }
}
