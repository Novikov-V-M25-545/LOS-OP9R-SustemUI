package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EditProcessor {
    public EditingBuffer mBuffer;
    public TextFieldValue mBufferState;

    public final TextFieldValue apply(List list) {
        EditCommand editCommand;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            editCommand = null;
            while (i < size) {
                try {
                    EditCommand editCommand2 = (EditCommand) list.get(i);
                    try {
                        editCommand2.applyTo(this.mBuffer);
                        i++;
                        editCommand = editCommand2;
                    } catch (Exception e2) {
                        e = e2;
                        editCommand = editCommand2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(this.mBuffer.gapBuffer.getLength());
                        sb2.append(", composition=");
                        sb2.append(this.mBuffer.m693getCompositionMzsxiRA$ui_text());
                        sb2.append(", selection=");
                        EditingBuffer editingBuffer = this.mBuffer;
                        sb2.append((Object) TextRange.m681toStringimpl(TextRangeKt.TextRange(editingBuffer.selectionStart, editingBuffer.selectionEnd)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        EditProcessor$$ExternalSyntheticLambda0 editProcessor$$ExternalSyntheticLambda0 = new EditProcessor$$ExternalSyntheticLambda0();
                        editProcessor$$ExternalSyntheticLambda0.f$0 = editCommand;
                        editProcessor$$ExternalSyntheticLambda0.f$1 = this;
                        VarHandle.storeStoreFence();
                        CollectionsKt.joinTo$default(list, sb, "\n", editProcessor$$ExternalSyntheticLambda0, 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            EditingBuffer editingBuffer2 = this.mBuffer;
            editingBuffer2.getClass();
            AnnotatedString annotatedString = new AnnotatedString(editingBuffer2.gapBuffer.toString());
            EditingBuffer editingBuffer3 = this.mBuffer;
            long jTextRange = TextRangeKt.TextRange(editingBuffer3.selectionStart, editingBuffer3.selectionEnd);
            TextRange textRangeM672boximpl = TextRange.m680getReversedimpl(this.mBufferState.selection) ? null : TextRange.m672boximpl(jTextRange);
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString, textRangeM672boximpl != null ? textRangeM672boximpl.packedValue : TextRangeKt.TextRange(TextRange.m678getMaximpl(jTextRange), TextRange.m679getMinimpl(jTextRange)), this.mBuffer.m693getCompositionMzsxiRA$ui_text());
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e4) {
            editCommand = null;
            e = e4;
        }
    }
}
