package androidx.compose.ui.text.input;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EditingBuffer {
    public int compositionEnd;
    public int compositionStart;
    public final PartialGapBuffer gapBuffer;
    public int selectionEnd;
    public int selectionStart;

    public EditingBuffer(AnnotatedString annotatedString, long j) {
        String str = annotatedString.text;
        PartialGapBuffer partialGapBuffer = new PartialGapBuffer();
        partialGapBuffer.text = str;
        partialGapBuffer.bufStart = -1;
        partialGapBuffer.bufEnd = -1;
        this.gapBuffer = partialGapBuffer;
        this.selectionStart = TextRange.m679getMinimpl(j);
        this.selectionEnd = TextRange.m678getMaximpl(j);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        int iM679getMinimpl = TextRange.m679getMinimpl(j);
        int iM678getMaximpl = TextRange.m678getMaximpl(j);
        if (iM679getMinimpl < 0 || iM679getMinimpl > annotatedString.text.length()) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(iM679getMinimpl, "start (", ") offset is outside of text region ");
            sbM.append(annotatedString.text.length());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (iM678getMaximpl < 0 || iM678getMaximpl > annotatedString.text.length()) {
            StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(iM678getMaximpl, "end (", ") offset is outside of text region ");
            sbM2.append(annotatedString.text.length());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (iM679getMinimpl > iM678getMaximpl) {
            throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Do not set reversed range: ", iM679getMinimpl, iM678getMaximpl, " > "));
        }
    }

    public final void delete$ui_text(int i, int i2) {
        long jTextRange = TextRangeKt.TextRange(i, i2);
        this.gapBuffer.replace(i, "", i2);
        long jM694updateRangeAfterDeletepWDy79M = EditingBufferKt.m694updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.selectionStart, this.selectionEnd), jTextRange);
        setSelectionStart(TextRange.m679getMinimpl(jM694updateRangeAfterDeletepWDy79M));
        setSelectionEnd(TextRange.m678getMaximpl(jM694updateRangeAfterDeletepWDy79M));
        int i3 = this.compositionStart;
        if (i3 != -1) {
            long jM694updateRangeAfterDeletepWDy79M2 = EditingBufferKt.m694updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(i3, this.compositionEnd), jTextRange);
            if (TextRange.m676getCollapsedimpl(jM694updateRangeAfterDeletepWDy79M2)) {
                this.compositionStart = -1;
                this.compositionEnd = -1;
            } else {
                this.compositionStart = TextRange.m679getMinimpl(jM694updateRangeAfterDeletepWDy79M2);
                this.compositionEnd = TextRange.m678getMaximpl(jM694updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text(int i) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        GapBuffer gapBuffer = partialGapBuffer.buffer;
        if (gapBuffer == null) {
            return partialGapBuffer.text.charAt(i);
        }
        if (i < partialGapBuffer.bufStart) {
            return partialGapBuffer.text.charAt(i);
        }
        int iGapLength = gapBuffer.capacity - gapBuffer.gapLength();
        int i2 = partialGapBuffer.bufStart;
        if (i >= iGapLength + i2) {
            return partialGapBuffer.text.charAt(i - ((iGapLength - partialGapBuffer.bufEnd) + i2));
        }
        int i3 = i - i2;
        int i4 = gapBuffer.gapStart;
        return i3 < i4 ? gapBuffer.buffer[i3] : gapBuffer.buffer[(i3 - i4) + gapBuffer.gapEnd];
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA$ui_text, reason: not valid java name */
    public final TextRange m693getCompositionMzsxiRA$ui_text() {
        int i = this.compositionStart;
        if (i != -1) {
            return TextRange.m672boximpl(TextRangeKt.TextRange(i, this.compositionEnd));
        }
        return null;
    }

    public final void replace$ui_text(int i, String str, int i2) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        if (i < 0 || i > partialGapBuffer.getLength()) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region ");
            sbM.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 > partialGapBuffer.getLength()) {
            StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region ");
            sbM2.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Do not set reversed range: ", i, i2, " > "));
        }
        partialGapBuffer.replace(i, str, i2);
        setSelectionStart(str.length() + i);
        setSelectionEnd(str.length() + i);
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void setComposition$ui_text(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        if (i < 0 || i > partialGapBuffer.getLength()) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region ");
            sbM.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 > partialGapBuffer.getLength()) {
            StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region ");
            sbM2.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (i >= i2) {
            throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Do not set reversed or empty range: ", i, i2, " > "));
        }
        this.compositionStart = i;
        this.compositionEnd = i2;
    }

    public final void setSelection$ui_text(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        if (i < 0 || i > partialGapBuffer.getLength()) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "start (", ") offset is outside of text region ");
            sbM.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i2 < 0 || i2 > partialGapBuffer.getLength()) {
            StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(i2, "end (", ") offset is outside of text region ");
            sbM2.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Do not set reversed range: ", i, i2, " > "));
        }
        setSelectionStart(i);
        setSelectionEnd(i2);
    }

    public final void setSelectionEnd(int i) {
        if (!(i >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionEnd to a negative value: " + i);
        }
        this.selectionEnd = i;
    }

    public final void setSelectionStart(int i) {
        if (!(i >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionStart to a negative value: " + i);
        }
        this.selectionStart = i;
    }

    public final String toString() {
        return this.gapBuffer.toString();
    }
}
