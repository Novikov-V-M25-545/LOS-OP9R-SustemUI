package androidx.compose.ui.text.input;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SetComposingRegionCommand implements EditCommand {
    public final int end;
    public final int start;

    public SetComposingRegionCommand(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(EditingBuffer editingBuffer) {
        boolean z = editingBuffer.compositionStart != -1;
        PartialGapBuffer partialGapBuffer = editingBuffer.gapBuffer;
        if (z) {
            editingBuffer.compositionStart = -1;
            editingBuffer.compositionEnd = -1;
        }
        int iCoerceIn = RangesKt.coerceIn(this.start, 0, partialGapBuffer.getLength());
        int iCoerceIn2 = RangesKt.coerceIn(this.end, 0, partialGapBuffer.getLength());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                editingBuffer.setComposition$ui_text(iCoerceIn, iCoerceIn2);
            } else {
                editingBuffer.setComposition$ui_text(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetComposingRegionCommand)) {
            return false;
        }
        SetComposingRegionCommand setComposingRegionCommand = (SetComposingRegionCommand) obj;
        return this.start == setComposingRegionCommand.start && this.end == setComposingRegionCommand.end;
    }

    public final int hashCode() {
        return (this.start * 31) + this.end;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.start);
        sb.append(", end=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.end, ')');
    }
}
