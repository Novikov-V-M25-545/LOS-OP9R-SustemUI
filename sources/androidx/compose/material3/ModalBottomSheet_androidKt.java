package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.InlineClassHelperKt;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ModalBottomSheet_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:86:0x026a  */
    /* JADX INFO: renamed from: ModalBottomSheetDialog-sW7UJKQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m276ModalBottomSheetDialogsW7UJKQ(kotlin.jvm.functions.Function0 r26, long r27, androidx.compose.material3.ModalBottomSheetProperties r29, androidx.compose.animation.core.Animatable r30, kotlin.jvm.functions.Function2 r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ModalBottomSheet_androidKt.m276ModalBottomSheetDialogsW7UJKQ(kotlin.jvm.functions.Function0, long, androidx.compose.material3.ModalBottomSheetProperties, androidx.compose.animation.core.Animatable, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: renamed from: isDark-8_81llA, reason: not valid java name */
    public static final boolean m277isDark8_81llA(long j) {
        if (ULong.m2651equalsimpl0(j, Color.Transparent)) {
            return false;
        }
        ColorSpace colorSpaceM439getColorSpaceimpl = Color.m439getColorSpaceimpl(j);
        if (!ColorModel.m466equalsimpl0(colorSpaceM439getColorSpaceimpl.model, ColorModel.Rgb)) {
            InlineClassHelperKt.throwIllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m467toStringimpl(colorSpaceM439getColorSpaceimpl.model)));
        }
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = ((Rgb) colorSpaceM439getColorSpaceimpl).eotfFunc;
        float fInvoke = (float) ((rgb$$ExternalSyntheticLambda0.invoke(Color.m438getBlueimpl(j)) * 0.0722d) + (rgb$$ExternalSyntheticLambda0.invoke(Color.m440getGreenimpl(j)) * 0.7152d) + (rgb$$ExternalSyntheticLambda0.invoke(Color.m441getRedimpl(j)) * 0.2126d));
        if (fInvoke < 0.0f) {
            fInvoke = 0.0f;
        }
        if (fInvoke > 1.0f) {
            fInvoke = 1.0f;
        }
        return ((double) fInvoke) <= 0.5d;
    }
}
