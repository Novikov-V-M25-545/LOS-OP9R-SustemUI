package com.android.systemui.common.ui.compose;

import android.content.Context;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.common.shared.model.Text;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextExtKt {
    public static final AnnotatedString toAnnotatedString(Text text, Context context) {
        String string;
        if (text == null) {
            string = null;
        } else if (text instanceof Text.Loaded) {
            string = ((Text.Loaded) text).text;
        } else {
            if (!(text instanceof Text.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(((Text.Resource) text).res);
        }
        if (string != null) {
            return new AnnotatedString(string);
        }
        return null;
    }
}
