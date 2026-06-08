package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.HandwritingGesture;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.SetSelectionCommand;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HandwritingGestureApi34 {
    public static int fallbackOnLegacyTextField(HandwritingGesture handwritingGesture, RecordingInputConnection$$ExternalSyntheticLambda1 recordingInputConnection$$ExternalSyntheticLambda1) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        recordingInputConnection$$ExternalSyntheticLambda1.invoke(new CommitTextCommand(fallbackText, 1));
        return 5;
    }

    /* JADX INFO: renamed from: performDeletionOnLegacyTextField-vJH6DeI, reason: not valid java name */
    public static void m210performDeletionOnLegacyTextFieldvJH6DeI(long j, AnnotatedString annotatedString, boolean z, RecordingInputConnection$$ExternalSyntheticLambda1 recordingInputConnection$$ExternalSyntheticLambda1) {
        if (z) {
            int i = TextRange.$r8$clinit;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(annotatedString, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < annotatedString.length() ? Character.codePointAt(annotatedString, iCharCount2) : 10;
            if (HandwritingGesture_androidKt.isWhitespaceExceptNewline(iCodePointBefore) && (HandwritingGesture_androidKt.isWhitespace(iCodePointAt) || HandwritingGesture_androidKt.isPunctuation(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(annotatedString, iCharCount);
                    }
                } while (HandwritingGesture_androidKt.isWhitespaceExceptNewline(iCodePointBefore));
                j = TextRangeKt.TextRange(iCharCount, iCharCount2);
            } else if (HandwritingGesture_androidKt.isWhitespaceExceptNewline(iCodePointAt) && (HandwritingGesture_androidKt.isWhitespace(iCodePointBefore) || HandwritingGesture_androidKt.isPunctuation(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == annotatedString.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(annotatedString, iCharCount2);
                    }
                } while (HandwritingGesture_androidKt.isWhitespaceExceptNewline(iCodePointAt));
                j = TextRangeKt.TextRange(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        EditCommand[] editCommandArr = {new SetSelectionCommand(i2, i2), new DeleteSurroundingTextCommand(TextRange.m677getLengthimpl(j), 0)};
        HandwritingGesture_androidKt$compoundEditCommand$1 handwritingGesture_androidKt$compoundEditCommand$1 = new HandwritingGesture_androidKt$compoundEditCommand$1();
        handwritingGesture_androidKt$compoundEditCommand$1.$editCommands = editCommandArr;
        VarHandle.storeStoreFence();
        recordingInputConnection$$ExternalSyntheticLambda1.invoke(handwritingGesture_androidKt$compoundEditCommand$1);
    }
}
