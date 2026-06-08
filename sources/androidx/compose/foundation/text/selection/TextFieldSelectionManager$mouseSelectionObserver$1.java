package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager$mouseSelectionObserver$1 implements MouseSelectionObserver {
    public TextRange initialSelection;
    public boolean isDoubleOrTripleClickSelectionOnly;
    public /* synthetic */ TextFieldSelectionManager this$0;

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* JADX INFO: renamed from: onDrag-3MmeM6k */
    public final boolean mo228onDrag3MmeM6k(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    public final void onDragDone() {
        if (this.isDoubleOrTripleClickSelectionOnly) {
            TextFieldSelectionManager.m233access$maybeSuggestSelectionOEnZFl4(this.this$0, this.initialSelection);
        }
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* JADX INFO: renamed from: onStart-9KIMszo */
    public final boolean mo229onStart9KIMszo(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0, int i) {
        LegacyTextFieldState legacyTextFieldState;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
            return false;
        }
        FocusRequester focusRequester = textFieldSelectionManager.focusRequester;
        if (focusRequester != null) {
            FocusRequester.m362requestFocus3ESFkO8$default(focusRequester);
        }
        textFieldSelectionManager.dragBeginPosition = j;
        textFieldSelectionManager.previousRawDragOffset = -1;
        textFieldSelectionManager.enterSelectionMode$foundation(true);
        long jUpdateMouseSelection = updateMouseSelection(textFieldSelectionManager.getValue$foundation(), textFieldSelectionManager.dragBeginPosition, true, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
        if (i >= 2) {
            this.isDoubleOrTripleClickSelectionOnly = true;
            this.initialSelection = TextRange.m672boximpl(jUpdateMouseSelection);
        }
        return true;
    }

    public final long updateMouseSelection(TextFieldValue textFieldValue, long j, boolean z, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        long jM234access$updateSelection8UEBfa8 = TextFieldSelectionManager.m234access$updateSelection8UEBfa8(textFieldSelectionManager, textFieldValue, j, z, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0, false);
        if (!TextRange.m674equalsimpl(jM234access$updateSelection8UEBfa8, this.initialSelection)) {
            this.isDoubleOrTripleClickSelectionOnly = false;
        }
        textFieldSelectionManager.setHandleState(TextRange.m676getCollapsedimpl(jM234access$updateSelection8UEBfa8) ? HandleState.Cursor : HandleState.Selection);
        return jM234access$updateSelection8UEBfa8;
    }
}
