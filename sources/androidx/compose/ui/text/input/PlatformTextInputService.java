package androidx.compose.ui.text.input;

import androidx.compose.foundation.text.LegacyTextFieldState$$ExternalSyntheticLambda1;
import androidx.compose.foundation.text.TextFieldDelegate$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PlatformTextInputService {
    void hideSoftwareKeyboard();

    void notifyFocusedRect(Rect rect);

    void showSoftwareKeyboard();

    void startInput();

    void startInput(TextFieldValue textFieldValue, ImeOptions imeOptions, TextFieldDelegate$Companion$$ExternalSyntheticLambda0 textFieldDelegate$Companion$$ExternalSyntheticLambda0, LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1);

    void stopInput();

    void updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2);

    void updateTextLayoutResult(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 textFieldDelegate$Companion$updateTextLayoutResult$1$1$1, Rect rect, Rect rect2);
}
