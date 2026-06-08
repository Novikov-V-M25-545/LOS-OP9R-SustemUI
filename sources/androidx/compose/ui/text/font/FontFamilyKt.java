package androidx.compose.ui.text.font;

import androidx.compose.ui.text.internal.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FontFamilyKt {
    public static final FontListFontFamily FontFamily(DeviceFontFamilyNameFont... deviceFontFamilyNameFontArr) {
        List listAsList = Arrays.asList(deviceFontFamilyNameFontArr);
        FontListFontFamily fontListFontFamily = new FontListFontFamily();
        fontListFontFamily.fonts = listAsList;
        if (!listAsList.isEmpty()) {
            VarHandle.storeStoreFence();
            return fontListFontFamily;
        }
        InlineClassHelperKt.throwIllegalStateException("At least one font should be passed to FontFamily");
        VarHandle.storeStoreFence();
        return fontListFontFamily;
    }
}
