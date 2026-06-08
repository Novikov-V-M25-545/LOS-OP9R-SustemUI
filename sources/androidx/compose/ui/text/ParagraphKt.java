package androidx.compose.ui.text;

import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ParagraphKt {
    /* JADX INFO: renamed from: Paragraph-Ul8oQg4$default, reason: not valid java name */
    public static AndroidParagraph m666ParagraphUl8oQg4$default(String str, TextStyle textStyle, long j, Density density, FontFamilyResolverImpl fontFamilyResolverImpl, List list, int i, int i2) {
        if ((i2 & 32) != 0) {
            list = EmptyList.INSTANCE;
        }
        return new AndroidParagraph(new AndroidParagraphIntrinsics(str, textStyle, list, EmptyList.INSTANCE, fontFamilyResolverImpl, density), i, 1, j);
    }
}
