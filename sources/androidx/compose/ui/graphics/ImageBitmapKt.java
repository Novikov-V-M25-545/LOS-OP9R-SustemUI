package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ImageBitmapKt {
    /* JADX INFO: renamed from: ImageBitmap-x__-hDU$default, reason: not valid java name */
    public static AndroidImageBitmap m449ImageBitmapx__hDU$default(int i, int i2, int i3) {
        ColorSpace colorSpace;
        ColorSpace rgb;
        Rgb rgb2 = ColorSpaces.Srgb;
        AndroidImageBitmap_androidKt.m415toBitmapConfig1JJdX4A(i3);
        Bitmap.Config configM415toBitmapConfig1JJdX4A = AndroidImageBitmap_androidKt.m415toBitmapConfig1JJdX4A(i3);
        if (Intrinsics.areEqual(rgb2, rgb2)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.Aces)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.Acescg)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.AdobeRgb)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.Bt2020)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.Bt709)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.CieLab)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.CieXyz)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.DciP3)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.DisplayP3)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.ExtendedSrgb)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.LinearExtendedSrgb)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.LinearSrgb)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.Ntsc1953)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (Intrinsics.areEqual(rgb2, ColorSpaces.ProPhotoRgb)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!Intrinsics.areEqual(rgb2, ColorSpaces.SmpteC)) {
                ColorSpace rgb3 = Intrinsics.areEqual(rgb2, ColorSpaces.Bt2020Hlg) ? ColorSpace.get(ColorSpace.Named.BT2020_HLG) : Intrinsics.areEqual(rgb2, ColorSpaces.Bt2020Pq) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                if (rgb3 != null) {
                    rgb = rgb3;
                } else if (rgb2 != null) {
                    String str = rgb2.name;
                    float[] xyz$ui_graphics_release = rgb2.whitePoint.toXyz$ui_graphics_release();
                    TransferParameters transferParameters = rgb2.transferParameters;
                    ColorSpace.Rgb.TransferParameters transferParameters2 = transferParameters != null ? new ColorSpace.Rgb.TransferParameters(transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f, transferParameters.gamma) : null;
                    if (transferParameters2 != null) {
                        rgb3 = new ColorSpace.Rgb(str, rgb2.primaries, xyz$ui_graphics_release, transferParameters2);
                        rgb = rgb3;
                    } else {
                        float[] fArr = rgb2.primaries;
                        Function1 function1 = rgb2.oetf;
                        ColorSpaceVerificationHelper$$ExternalSyntheticLambda0 colorSpaceVerificationHelper$$ExternalSyntheticLambda0 = new ColorSpaceVerificationHelper$$ExternalSyntheticLambda0(0);
                        colorSpaceVerificationHelper$$ExternalSyntheticLambda0.f$0 = function1;
                        VarHandle.storeStoreFence();
                        Function1 function12 = rgb2.eotf;
                        ColorSpaceVerificationHelper$$ExternalSyntheticLambda0 colorSpaceVerificationHelper$$ExternalSyntheticLambda02 = new ColorSpaceVerificationHelper$$ExternalSyntheticLambda0(1);
                        colorSpaceVerificationHelper$$ExternalSyntheticLambda02.f$0 = function12;
                        VarHandle.storeStoreFence();
                        rgb = new ColorSpace.Rgb(str, fArr, xyz$ui_graphics_release, colorSpaceVerificationHelper$$ExternalSyntheticLambda0, colorSpaceVerificationHelper$$ExternalSyntheticLambda02, rgb2.min, rgb2.max);
                    }
                } else {
                    colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new AndroidImageBitmap(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM415toBitmapConfig1JJdX4A, true, rgb));
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb = colorSpace;
        return new AndroidImageBitmap(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM415toBitmapConfig1JJdX4A, true, rgb));
    }
}
