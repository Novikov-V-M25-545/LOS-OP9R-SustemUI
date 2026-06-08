package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.text.TextRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HandwritingGestureApi34$$ExternalSyntheticLambda0 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ TextFieldSelectionManager f$0;

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        if (textFieldSelectionManager != null) {
            LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
            if (legacyTextFieldState != null) {
                legacyTextFieldState.deletionPreviewHighlightRange$delegate.setValue(TextRange.m672boximpl(TextRange.Zero));
            }
            LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
            if (legacyTextFieldState2 != null) {
                legacyTextFieldState2.selectionPreviewHighlightRange$delegate.setValue(TextRange.m672boximpl(TextRange.Zero));
            }
        }
    }
}
