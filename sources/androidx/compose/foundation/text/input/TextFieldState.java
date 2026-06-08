package androidx.compose.foundation.text.input;

import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.input.internal.ComposeInputMethodManagerImpl;
import androidx.compose.foundation.text.input.internal.undo.UndoManager;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldState {
    public ParcelableSnapshotMutableState isEditing$delegate;
    public TextFieldBuffer mainBuffer;
    public MutableVector notifyImeListeners;
    public TextUndoManager textUndoManager;
    public UndoState undoState;
    public ParcelableSnapshotMutableState value$delegate;

    public final void commitEdit(TextFieldBuffer textFieldBuffer) {
        boolean z = textFieldBuffer.getChangeTracker$foundation()._changes.size > 0;
        boolean zM675equalsimpl0 = TextRange.m675equalsimpl0(textFieldBuffer.selectionInChars, this.mainBuffer.selectionInChars);
        ComposeInputMethodManagerImpl composeInputMethodManagerImpl = null;
        if (z) {
            TextUndoManager textUndoManager = this.textUndoManager;
            textUndoManager.stagingUndo$delegate.setValue(null);
            UndoManager undoManager = textUndoManager.undoManager;
            undoManager.undoStack.clear();
            undoManager.redoStack.clear();
        }
        TextFieldCharSequence textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default = TextFieldBuffer.m208toTextFieldCharSequencewFTz33Y$foundation$default(this.mainBuffer, 0L, null, 15);
        if (z) {
            this.mainBuffer = new TextFieldBuffer(new TextFieldCharSequence(textFieldBuffer.buffer.toString(), textFieldBuffer.selectionInChars, null, null, null, null, 60), null, null, 14);
        } else if (!zM675equalsimpl0) {
            TextFieldBuffer textFieldBuffer2 = this.mainBuffer;
            long j = textFieldBuffer.selectionInChars;
            int i = TextRange.$r8$clinit;
            long jTextRange = TextRangeKt.TextRange((int) (j >> 32), (int) (j & 4294967295L));
            long jTextRange2 = TextRangeKt.TextRange(0, textFieldBuffer2.buffer.length());
            if (!TextRange.m673contains5zctL8(jTextRange2, jTextRange)) {
                InlineClassHelperKt.throwIllegalArgumentException("Expected " + ((Object) TextRange.m681toStringimpl(jTextRange)) + " to be in " + ((Object) TextRange.m681toStringimpl(jTextRange2)));
            }
            textFieldBuffer2.selectionInChars = jTextRange;
            textFieldBuffer2.getClass();
        }
        if (z || !zM675equalsimpl0 || !Intrinsics.areEqual(textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default.composition, textFieldBuffer.composition)) {
            this.mainBuffer.m209setCompositionOEnZFl4(null);
        }
        TextFieldCharSequence textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default2 = TextFieldBuffer.m208toTextFieldCharSequencewFTz33Y$foundation$default(this.mainBuffer, 0L, null, 15);
        this.value$delegate.setValue(textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default2);
        setEditing(false);
        MutableVector mutableVector = this.notifyImeListeners;
        Object[] objArr = mutableVector.content;
        int i2 = mutableVector.size;
        for (int i3 = 0; i3 < i2; i3++) {
            AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0 androidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0 = (AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0) objArr[i3];
            boolean z2 = (StringsKt__StringsJVMKt.contentEquals(textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default.text, textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default2) || textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default.composition == null) ? false : true;
            androidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0.getClass();
            long j2 = textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default.selection;
            TextRange textRange = textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default.composition;
            long j3 = textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default2.selection;
            TextRange textRange2 = textFieldCharSequenceM208toTextFieldCharSequencewFTz33Y$foundation$default2.composition;
            if (z2) {
                InputMethodManager inputMethodManagerRequireImm = composeInputMethodManagerImpl.requireImm();
                composeInputMethodManagerImpl.getClass();
                inputMethodManagerRequireImm.restartInput(null);
            } else if (!TextRange.m675equalsimpl0(j2, j3) || !Intrinsics.areEqual(textRange, textRange2)) {
                int iM679getMinimpl = TextRange.m679getMinimpl(j3);
                int iM678getMaximpl = TextRange.m678getMaximpl(j3);
                int iM679getMinimpl2 = textRange2 != null ? TextRange.m679getMinimpl(textRange2.packedValue) : -1;
                int iM678getMaximpl2 = textRange2 != null ? TextRange.m678getMaximpl(textRange2.packedValue) : -1;
                InputMethodManager inputMethodManagerRequireImm2 = composeInputMethodManagerImpl.requireImm();
                composeInputMethodManagerImpl.getClass();
                inputMethodManagerRequireImm2.updateSelection(null, iM679getMinimpl, iM678getMaximpl, iM679getMinimpl2, iM678getMaximpl2);
            }
        }
    }

    public final TextFieldCharSequence getValue$foundation() {
        return (TextFieldCharSequence) this.value$delegate.getValue();
    }

    public final void setEditing(boolean z) {
        this.isEditing$delegate.setValue(Boolean.valueOf(z));
    }

    public final String toString() {
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            return "TextFieldState(selection=" + ((Object) TextRange.m681toStringimpl(getValue$foundation().selection)) + ", text=\"" + ((Object) getValue$foundation().text) + "\")";
        } finally {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }
}
