package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ FocusRequester f$1;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextFieldSelectionManager f$4;
    public /* synthetic */ OffsetMapping f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        FocusRequester focusRequester = this.f$1;
        boolean z = this.f$3;
        TextFieldSelectionManager textFieldSelectionManager = this.f$4;
        OffsetMapping offsetMapping = this.f$5;
        Offset offset = (Offset) obj;
        if (legacyTextFieldState.getHasFocus()) {
            DelegatingSoftwareKeyboardController delegatingSoftwareKeyboardController = legacyTextFieldState.keyboardController;
            if (delegatingSoftwareKeyboardController != null) {
                delegatingSoftwareKeyboardController.show();
            }
        } else {
            FocusRequester.m362requestFocus3ESFkO8$default(focusRequester);
        }
        if (legacyTextFieldState.getHasFocus() && z) {
            if (legacyTextFieldState.getHandleState() != HandleState.Selection) {
                TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
                if (layoutResult != null) {
                    long j = offset.packedValue;
                    EditProcessor editProcessor = legacyTextFieldState.processor;
                    LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1 = legacyTextFieldState.onValueChange;
                    int iTransformedToOriginal = offsetMapping.transformedToOriginal(layoutResult.m199getOffsetForPosition3MmeM6k(j, true));
                    legacyTextFieldState$$ExternalSyntheticLambda1.invoke(TextFieldValue.m699copy3r_uNRQ$default(editProcessor.mBufferState, null, TextRangeKt.TextRange(iTransformedToOriginal, iTransformedToOriginal), 5));
                    if (legacyTextFieldState.textDelegate.text.text.length() > 0) {
                        legacyTextFieldState.handleState$delegate.setValue(HandleState.Cursor);
                    }
                }
            } else {
                textFieldSelectionManager.m236deselect_kEHs6E$foundation(offset);
            }
        }
        return Unit.INSTANCE;
    }
}
