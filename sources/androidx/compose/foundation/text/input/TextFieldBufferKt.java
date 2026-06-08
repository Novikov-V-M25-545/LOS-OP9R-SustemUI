package androidx.compose.foundation.text.input;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.text.TextRangeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldBufferKt {
    public static final void placeCursorAtEnd(TextFieldBuffer textFieldBuffer) {
        int length = textFieldBuffer.buffer.length();
        int length2 = textFieldBuffer.buffer.length() + 1;
        if (length < 0 || length >= length2) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected " + length + " to be in [0, " + length2 + ')');
        }
        textFieldBuffer.selectionInChars = TextRangeKt.TextRange(length, length);
    }
}
