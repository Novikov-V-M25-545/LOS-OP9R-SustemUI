package androidx.compose.foundation.text.input;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.foundation.text.input.internal.OffsetMappingCalculator;
import androidx.compose.foundation.text.input.internal.PartialGapBuffer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldBuffer implements Appendable {
    public ChangeTracker backingChangeTracker;
    public final PartialGapBuffer buffer;
    public final MutableVector composingAnnotations;
    public TextRange composition;
    public Pair highlight;
    public final OffsetMappingCalculator offsetMappingCalculator;
    public long selectionInChars;

    public TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, OffsetMappingCalculator offsetMappingCalculator, int i) {
        MutableVector mutableVector = null;
        changeTracker = (i & 2) != 0 ? null : changeTracker;
        this.offsetMappingCalculator = (i & 8) != 0 ? null : offsetMappingCalculator;
        PartialGapBuffer partialGapBuffer = new PartialGapBuffer();
        partialGapBuffer.text = textFieldCharSequence;
        partialGapBuffer.bufStart = -1;
        partialGapBuffer.bufEnd = -1;
        this.buffer = partialGapBuffer;
        this.backingChangeTracker = changeTracker != null ? new ChangeTracker(changeTracker) : null;
        this.selectionInChars = textFieldCharSequence.selection;
        this.composition = textFieldCharSequence.composition;
        List list = textFieldCharSequence.composingAnnotations;
        if (list != null && !list.isEmpty()) {
            int size = textFieldCharSequence.composingAnnotations.size();
            AnnotatedString.Range[] rangeArr = new AnnotatedString.Range[size];
            for (int i2 = 0; i2 < size; i2++) {
                rangeArr[i2] = (AnnotatedString.Range) textFieldCharSequence.composingAnnotations.get(i2);
            }
            mutableVector = new MutableVector(size, rangeArr);
        }
        this.composingAnnotations = mutableVector;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX INFO: renamed from: toTextFieldCharSequence-wFTz33Y$foundation$default, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.compose.foundation.text.input.TextFieldCharSequence m208toTextFieldCharSequencewFTz33Y$foundation$default(androidx.compose.foundation.text.input.TextFieldBuffer r9, long r10, androidx.compose.ui.text.TextRange r12, int r13) {
        /*
            r0 = r13 & 1
            if (r0 == 0) goto L6
            long r10 = r9.selectionInChars
        L6:
            r2 = r10
            r10 = r13 & 2
            if (r10 == 0) goto Ld
            androidx.compose.ui.text.TextRange r12 = r9.composition
        Ld:
            r4 = r12
            androidx.compose.runtime.collection.MutableVector r10 = r9.composingAnnotations
            r11 = 0
            if (r10 == 0) goto L22
            java.util.List r10 = r10.asMutableList()
            r12 = r10
            androidx.compose.runtime.collection.MutableVector$MutableVectorList r12 = (androidx.compose.runtime.collection.MutableVector.MutableVectorList) r12
            boolean r12 = r12.isEmpty()
            if (r12 != 0) goto L22
            r6 = r10
            goto L23
        L22:
            r6 = r11
        L23:
            r9.getClass()
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r9 = r9.buffer
            java.lang.String r1 = r9.toString()
            r5 = 0
            r8 = 8
            r7 = 0
            r0.<init>(r1, r2, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.TextFieldBuffer.m208toTextFieldCharSequencewFTz33Y$foundation$default(androidx.compose.foundation.text.input.TextFieldBuffer, long, androidx.compose.ui.text.TextRange, int):androidx.compose.foundation.text.input.TextFieldCharSequence");
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        onTextWillChange(this.buffer.length(), this.buffer.length(), 1);
        PartialGapBuffer partialGapBuffer = this.buffer;
        int length = partialGapBuffer.length();
        int length2 = this.buffer.length();
        String strValueOf = String.valueOf(c);
        partialGapBuffer.replace(length, length2, strValueOf.length(), strValueOf);
        return this;
    }

    public final ChangeTracker getChangeTracker$foundation() {
        ChangeTracker changeTracker = this.backingChangeTracker;
        if (changeTracker != null) {
            return changeTracker;
        }
        ChangeTracker changeTracker2 = new ChangeTracker(null);
        this.backingChangeTracker = changeTracker2;
        return changeTracker2;
    }

    public final void onTextWillChange(int i, int i2, int i3) {
        int i4;
        int i5;
        ChangeTracker changeTracker$foundation = getChangeTracker$foundation();
        if (i != i2 || i3 != 0) {
            int iMin = Math.min(i, i2);
            int iMax = Math.max(i, i2);
            int i6 = i3 - (iMax - iMin);
            int i7 = 0;
            ChangeTracker.Change change = null;
            boolean z = false;
            while (true) {
                MutableVector mutableVector = changeTracker$foundation._changes;
                if (i7 >= mutableVector.size) {
                    break;
                }
                ChangeTracker.Change change2 = (ChangeTracker.Change) mutableVector.content[i7];
                int i8 = change2.preStart;
                if ((iMin > i8 || i8 > iMax) && ((iMin > (i4 = change2.preEnd) || i4 > iMax) && ((iMin > i4 || i8 > iMin) && (iMax > i4 || i8 > iMax)))) {
                    if (i8 > iMax && !z) {
                        changeTracker$foundation.appendNewChange(change, iMin, iMax, i6);
                        z = true;
                    }
                    if (z) {
                        change2.preStart += i6;
                        change2.preEnd += i6;
                    }
                    changeTracker$foundation._changesTemp.add(change2);
                } else if (change == null) {
                    change = change2;
                } else {
                    change.preEnd = change2.preEnd;
                    change.originalEnd = change2.originalEnd;
                }
                i7++;
            }
            if (!z) {
                changeTracker$foundation.appendNewChange(change, iMin, iMax, i6);
            }
            MutableVector mutableVector2 = changeTracker$foundation._changes;
            changeTracker$foundation._changes = changeTracker$foundation._changesTemp;
            changeTracker$foundation._changesTemp = mutableVector2;
            mutableVector2.clear();
        }
        long jTextRange = this.selectionInChars;
        int iM679getMinimpl = TextRange.m679getMinimpl(jTextRange);
        int iM678getMaximpl = TextRange.m678getMaximpl(jTextRange);
        if (iM678getMaximpl >= i) {
            if (iM679getMinimpl > i || i2 > iM678getMaximpl) {
                if (iM679getMinimpl > i && iM678getMaximpl < i2) {
                    i += i3;
                    iM679getMinimpl = i;
                } else if (iM679getMinimpl >= i2) {
                    i5 = i3 - (i2 - i);
                } else if (i < iM679getMinimpl) {
                    iM679getMinimpl = i + i3;
                    i = (i3 - (i2 - i)) + iM678getMaximpl;
                }
                jTextRange = TextRangeKt.TextRange(iM679getMinimpl, i);
            } else {
                i5 = i3 - (i2 - i);
                if (iM679getMinimpl == iM678getMaximpl) {
                }
                i = iM678getMaximpl + i5;
                jTextRange = TextRangeKt.TextRange(iM679getMinimpl, i);
            }
            iM679getMinimpl += i5;
            i = iM678getMaximpl + i5;
            jTextRange = TextRangeKt.TextRange(iM679getMinimpl, i);
        }
        this.selectionInChars = jTextRange;
    }

    public final void replace(int i, int i2, CharSequence charSequence) {
        int length = charSequence.length();
        if (i > i2) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected start=" + i + " <= end=" + i2);
        }
        if (length < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected textStart=0 <= textEnd=" + length);
        }
        onTextWillChange(i, i2, length);
        this.buffer.replace(i, i2, length, charSequence);
        m209setCompositionOEnZFl4(null);
        this.highlight = null;
    }

    /* JADX INFO: renamed from: setComposition-OEnZFl4, reason: not valid java name */
    public final void m209setCompositionOEnZFl4(TextRange textRange) {
        if (textRange != null && !TextRange.m676getCollapsedimpl(textRange.packedValue)) {
            this.composition = textRange;
            return;
        }
        this.composition = null;
        MutableVector mutableVector = this.composingAnnotations;
        if (mutableVector != null) {
            mutableVector.clear();
        }
    }

    public final String toString() {
        return this.buffer.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            onTextWillChange(this.buffer.length(), this.buffer.length(), charSequence.length());
            PartialGapBuffer partialGapBuffer = this.buffer;
            partialGapBuffer.replace(partialGapBuffer.length(), this.buffer.length(), charSequence.length(), charSequence);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            onTextWillChange(this.buffer.length(), this.buffer.length(), i2 - i);
            PartialGapBuffer partialGapBuffer = this.buffer;
            int length = partialGapBuffer.length();
            int length2 = this.buffer.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            partialGapBuffer.replace(length, length2, charSequenceSubSequence.length(), charSequenceSubSequence);
        }
        return this;
    }
}
