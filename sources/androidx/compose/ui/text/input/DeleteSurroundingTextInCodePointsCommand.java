package androidx.compose.ui.text.input;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {
    public final int lengthAfterCursor;
    public final int lengthBeforeCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(EditingBuffer editingBuffer) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.lengthBeforeCursor) {
                int i4 = i3 + 1;
                int i5 = editingBuffer.selectionStart;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(editingBuffer.get$ui_text((i5 - i4) + (-1))) && Character.isLowSurrogate(editingBuffer.get$ui_text(editingBuffer.selectionStart - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int length = 0;
        while (true) {
            if (i >= this.lengthAfterCursor) {
                break;
            }
            int i6 = length + 1;
            int i7 = editingBuffer.selectionEnd;
            PartialGapBuffer partialGapBuffer = editingBuffer.gapBuffer;
            if (i7 + i6 >= partialGapBuffer.getLength()) {
                length = partialGapBuffer.getLength() - editingBuffer.selectionEnd;
                break;
            } else {
                length = (Character.isHighSurrogate(editingBuffer.get$ui_text((editingBuffer.selectionEnd + i6) + (-1))) && Character.isLowSurrogate(editingBuffer.get$ui_text(editingBuffer.selectionEnd + i6))) ? length + 2 : i6;
                i++;
            }
        }
        int i8 = editingBuffer.selectionEnd;
        editingBuffer.delete$ui_text(i8, length + i8);
        int i9 = editingBuffer.selectionStart;
        editingBuffer.delete$ui_text(i9 - i3, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.lengthAfterCursor, ')');
    }
}
