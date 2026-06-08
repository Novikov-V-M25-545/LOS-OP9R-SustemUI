package androidx.compose.foundation.text;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.StringAnnotation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class InlineTextContentKt {
    public static void appendInlineContent$default(AnnotatedString.Builder builder, String str) {
        if ("�".length() <= 0) {
            InlineClassHelperKt.throwIllegalArgumentException("alternateText can't be an empty string.");
        }
        StringAnnotation stringAnnotation = new StringAnnotation();
        stringAnnotation.value = str;
        VarHandle.storeStoreFence();
        AnnotatedString.Builder.MutableRange mutableRange = new AnnotatedString.Builder.MutableRange(stringAnnotation, builder.text.length(), 0, 4);
        builder.styleStack.add(mutableRange);
        builder.annotations.add(mutableRange);
        ((ArrayList) builder.styleStack).size();
        builder.append("�");
        builder.pop();
    }
}
