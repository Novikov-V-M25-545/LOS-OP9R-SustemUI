package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldPreparedSelection {
    public AnnotatedString annotatedString;
    public TextFieldValue currentValue;
    public TextLayoutResult layoutResult;
    public TextLayoutResultProxy layoutResultProxy;
    public OffsetMapping offsetMapping;
    public long originalSelection;
    public AnnotatedString originalText;
    public long selection;
    public TextPreparedSelectionState state;

    public final List deleteIfSelectedOr(Function1 function1) {
        if (!TextRange.m676getCollapsedimpl(this.selection)) {
            return Arrays.asList(new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.m679getMinimpl(this.selection), TextRange.m679getMinimpl(this.selection)));
        }
        EditCommand editCommand = (EditCommand) function1.invoke(this);
        if (editCommand != null) {
            return Collections.singletonList(editCommand);
        }
        return null;
    }

    public final Integer getLineEndByOffset() {
        OffsetMapping offsetMapping = this.offsetMapping;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        return Integer.valueOf(offsetMapping.transformedToOriginal(multiParagraph.getLineEnd(multiParagraph.getLineForOffset(offsetMapping.originalToTransformed(TextRange.m678getMaximpl(this.selection))), true)));
    }

    public final Integer getLineStartByOffset() {
        OffsetMapping offsetMapping = this.offsetMapping;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        return Integer.valueOf(offsetMapping.transformedToOriginal(textLayoutResult.getLineStart(textLayoutResult.multiParagraph.getLineForOffset(offsetMapping.originalToTransformed(TextRange.m679getMinimpl(this.selection))))));
    }

    public final Integer getNextWordOffset() {
        int length;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iTransformedEndOffset = transformedEndOffset();
        AnnotatedString annotatedString = this.originalText;
        while (true) {
            if (iTransformedEndOffset < annotatedString.text.length()) {
                int length2 = this.annotatedString.text.length() - 1;
                if (iTransformedEndOffset <= length2) {
                    length2 = iTransformedEndOffset;
                }
                long jM670getWordBoundaryjx7JFs = textLayoutResult.m670getWordBoundaryjx7JFs(length2);
                int i = TextRange.$r8$clinit;
                int i2 = (int) (jM670getWordBoundaryjx7JFs & 4294967295L);
                if (i2 > iTransformedEndOffset) {
                    length = this.offsetMapping.transformedToOriginal(i2);
                    break;
                }
                iTransformedEndOffset++;
            } else {
                length = annotatedString.text.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer getPreviousWordOffset() {
        int iTransformedToOriginal;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iTransformedEndOffset = transformedEndOffset();
        while (true) {
            if (iTransformedEndOffset <= 0) {
                iTransformedToOriginal = 0;
                break;
            }
            int length = this.annotatedString.text.length() - 1;
            if (iTransformedEndOffset <= length) {
                length = iTransformedEndOffset;
            }
            long jM670getWordBoundaryjx7JFs = textLayoutResult.m670getWordBoundaryjx7JFs(length);
            int i = TextRange.$r8$clinit;
            int i2 = (int) (jM670getWordBoundaryjx7JFs >> 32);
            if (i2 < iTransformedEndOffset) {
                iTransformedToOriginal = this.offsetMapping.transformedToOriginal(i2);
                break;
            }
            iTransformedEndOffset--;
        }
        return Integer.valueOf(iTransformedToOriginal);
    }

    public final boolean isLtr() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.getParagraphDirection(transformedEndOffset()) : null) != ResolvedTextDirection.Rtl;
    }

    public final int jumpByLinesOffset(TextLayoutResult textLayoutResult, int i) {
        int iTransformedEndOffset = transformedEndOffset();
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        if (textPreparedSelectionState.cachedX == null) {
            textPreparedSelectionState.cachedX = Float.valueOf(textLayoutResult.getCursorRect(iTransformedEndOffset).left);
        }
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        int lineForOffset = multiParagraph.getLineForOffset(iTransformedEndOffset) + i;
        if (lineForOffset < 0) {
            return 0;
        }
        if (lineForOffset >= multiParagraph.lineCount) {
            return this.annotatedString.text.length();
        }
        float lineBottom = multiParagraph.getLineBottom(lineForOffset) - 1;
        Float f = textPreparedSelectionState.cachedX;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((isLtr() && fFloatValue >= textLayoutResult.getLineRight(lineForOffset)) || (!isLtr() && fFloatValue <= textLayoutResult.getLineLeft(lineForOffset))) {
            return multiParagraph.getLineEnd(lineForOffset, true);
        }
        return this.offsetMapping.transformedToOriginal(multiParagraph.m660getOffsetForPositionk4lQ0M((((long) Float.floatToRawIntBits(lineBottom)) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy r8, int r9) {
        /*
            r7 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r7.offsetMapping
            androidx.compose.ui.layout.LayoutCoordinates r1 = r8.innerTextFieldCoordinates
            androidx.compose.ui.text.TextLayoutResult r2 = r8.value
            if (r1 == 0) goto L15
            androidx.compose.ui.layout.LayoutCoordinates r8 = r8.decorationBoxCoordinates
            if (r8 == 0) goto L12
            r3 = 1
            androidx.compose.ui.geometry.Rect r8 = r8.localBoundingBoxOf(r1, r3)
            goto L13
        L12:
            r8 = 0
        L13:
            if (r8 != 0) goto L17
        L15:
            androidx.compose.ui.geometry.Rect r8 = androidx.compose.ui.geometry.Rect.Zero
        L17:
            androidx.compose.ui.text.input.TextFieldValue r7 = r7.currentValue
            long r3 = r7.selection
            int r7 = androidx.compose.ui.text.TextRange.$r8$clinit
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r7 = (int) r3
            int r7 = r0.originalToTransformed(r7)
            androidx.compose.ui.geometry.Rect r7 = r2.getCursorRect(r7)
            float r1 = r7.left
            float r7 = r7.top
            long r3 = r8.m392getSizeNHjbRc()
            long r3 = r3 & r5
            int r8 = (int) r3
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r9 = (float) r9
            float r8 = r8 * r9
            float r8 = r8 + r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r3 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            r9 = 32
            long r3 = r3 << r9
            long r7 = r7 & r5
            long r7 = r7 | r3
            androidx.compose.ui.text.MultiParagraph r9 = r2.multiParagraph
            int r7 = r9.m660getOffsetForPositionk4lQ0M(r7)
            int r7 = r0.transformedToOriginal(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldPreparedSelection.jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy, int):int");
    }

    public final void moveCursorLeft() {
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        textPreparedSelectionState.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorPrev();
                return;
            }
            textPreparedSelectionState.cachedX = null;
            if (annotatedString.text.length() > 0) {
                String str = annotatedString.text;
                long j = this.selection;
                int i = TextRange.$r8$clinit;
                int iFindFollowingBreak = StringHelpers_androidKt.findFollowingBreak((int) (j & 4294967295L), str);
                if (iFindFollowingBreak != -1) {
                    setSelection(iFindFollowingBreak, iFindFollowingBreak);
                }
            }
        }
    }

    public final void moveCursorNextByParagraph() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            int iFindParagraphEnd = StringHelpersKt.findParagraphEnd(TextRange.m678getMaximpl(this.selection), annotatedString.text);
            if (iFindParagraphEnd == TextRange.m678getMaximpl(this.selection) && iFindParagraphEnd != annotatedString.text.length()) {
                iFindParagraphEnd = StringHelpersKt.findParagraphEnd(iFindParagraphEnd + 1, annotatedString.text);
            }
            setSelection(iFindParagraphEnd, iFindParagraphEnd);
        }
    }

    public final void moveCursorPrev() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            String str = annotatedString.text;
            long j = this.selection;
            int i = TextRange.$r8$clinit;
            int iFindPrecedingBreak = StringHelpers_androidKt.findPrecedingBreak((int) (j & 4294967295L), str);
            if (iFindPrecedingBreak != -1) {
                setSelection(iFindPrecedingBreak, iFindPrecedingBreak);
            }
        }
    }

    public final void moveCursorPrevByParagraph() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            int iFindParagraphStart = StringHelpersKt.findParagraphStart(TextRange.m679getMinimpl(this.selection), annotatedString.text);
            if (iFindParagraphStart == TextRange.m679getMinimpl(this.selection) && iFindParagraphStart != 0) {
                iFindParagraphStart = StringHelpersKt.findParagraphStart(iFindParagraphStart - 1, annotatedString.text);
            }
            setSelection(iFindParagraphStart, iFindParagraphStart);
        }
    }

    public final void moveCursorRight() {
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        textPreparedSelectionState.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            if (!isLtr()) {
                moveCursorPrev();
                return;
            }
            textPreparedSelectionState.cachedX = null;
            if (annotatedString.text.length() > 0) {
                String str = annotatedString.text;
                long j = this.selection;
                int i = TextRange.$r8$clinit;
                int iFindFollowingBreak = StringHelpers_androidKt.findFollowingBreak((int) (j & 4294967295L), str);
                if (iFindFollowingBreak != -1) {
                    setSelection(iFindFollowingBreak, iFindFollowingBreak);
                }
            }
        }
    }

    public final void moveCursorToLineEnd() {
        Integer lineEndByOffset;
        this.state.cachedX = null;
        if (this.annotatedString.text.length() <= 0 || (lineEndByOffset = getLineEndByOffset()) == null) {
            return;
        }
        int iIntValue = lineEndByOffset.intValue();
        setSelection(iIntValue, iIntValue);
    }

    public final void moveCursorToLineStart() {
        Integer lineStartByOffset;
        this.state.cachedX = null;
        if (this.annotatedString.text.length() <= 0 || (lineStartByOffset = getLineStartByOffset()) == null) {
            return;
        }
        int iIntValue = lineStartByOffset.intValue();
        setSelection(iIntValue, iIntValue);
    }

    public final void selectMovement() {
        if (this.annotatedString.text.length() > 0) {
            long j = this.originalSelection;
            int i = TextRange.$r8$clinit;
            this.selection = TextRangeKt.TextRange((int) (j >> 32), (int) (this.selection & 4294967295L));
        }
    }

    public final void setSelection(int i, int i2) {
        this.selection = TextRangeKt.TextRange(i, i2);
    }

    public final int transformedEndOffset() {
        OffsetMapping offsetMapping = this.offsetMapping;
        long j = this.selection;
        int i = TextRange.$r8$clinit;
        return offsetMapping.originalToTransformed((int) (j & 4294967295L));
    }
}
