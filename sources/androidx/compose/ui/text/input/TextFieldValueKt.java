package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldValueKt {
    public static final AnnotatedString getSelectedText(TextFieldValue textFieldValue) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        long j = textFieldValue.selection;
        annotatedString.getClass();
        return annotatedString.subSequence(TextRange.m679getMinimpl(j), TextRange.m678getMaximpl(j));
    }

    public static final AnnotatedString getTextAfterSelection(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        AnnotatedString annotatedString2 = textFieldValue.annotatedString;
        long j = textFieldValue.selection;
        int iM678getMaximpl = TextRange.m678getMaximpl(j);
        int iM678getMaximpl2 = TextRange.m678getMaximpl(j);
        int length = iM678getMaximpl2 + i;
        if (((i ^ length) & (iM678getMaximpl2 ^ length)) < 0) {
            length = annotatedString2.text.length();
        }
        return annotatedString.subSequence(iM678getMaximpl, Math.min(length, annotatedString2.text.length()));
    }

    public static final AnnotatedString getTextBeforeSelection(TextFieldValue textFieldValue, int i) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        long j = textFieldValue.selection;
        int iM679getMinimpl = TextRange.m679getMinimpl(j);
        int i2 = iM679getMinimpl - i;
        if (((iM679getMinimpl ^ i2) & (i ^ iM679getMinimpl)) < 0) {
            i2 = 0;
        }
        return annotatedString.subSequence(Math.max(0, i2), TextRange.m679getMinimpl(j));
    }
}
