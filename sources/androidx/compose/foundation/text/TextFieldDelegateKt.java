package androidx.compose.foundation.text;

import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.ParagraphKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldDelegateKt {
    public static final String EmptyTextReplacement = StringsKt__StringsJVMKt.repeat(10, "H");

    public static final long computeSizeForDefaultText(TextStyle textStyle, Density density, FontFamilyResolverImpl fontFamilyResolverImpl, String str, int i) {
        AndroidParagraph androidParagraphM666ParagraphUl8oQg4$default = ParagraphKt.m666ParagraphUl8oQg4$default(str, textStyle, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), density, fontFamilyResolverImpl, EmptyList.INSTANCE, i, 64);
        return (((long) TextDelegateKt.ceilToIntPx(androidParagraphM666ParagraphUl8oQg4$default.paragraphIntrinsics.getMinIntrinsicWidth())) << 32) | (((long) TextDelegateKt.ceilToIntPx(androidParagraphM666ParagraphUl8oQg4$default.getHeight())) & 4294967295L);
    }
}
