package androidx.compose.foundation.text;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ TextInputService f$3;
    public /* synthetic */ TextFieldValue f$4;
    public /* synthetic */ ImeOptions f$5;
    public /* synthetic */ OffsetMapping f$6;
    public /* synthetic */ TextFieldSelectionManager f$7;
    public /* synthetic */ CoroutineScope f$8;
    public /* synthetic */ BringIntoViewRequester f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLayoutResultProxy layoutResult;
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        boolean z = this.f$1;
        TextInputService textInputService = this.f$3;
        TextFieldValue textFieldValue = this.f$4;
        ImeOptions imeOptions = this.f$5;
        OffsetMapping offsetMapping = this.f$6;
        TextFieldSelectionManager textFieldSelectionManager = this.f$7;
        CoroutineScope coroutineScope = this.f$8;
        BringIntoViewRequester bringIntoViewRequester = this.f$9;
        FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
        if (legacyTextFieldState.getHasFocus() != focusStateImpl.isFocused()) {
            legacyTextFieldState.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
            if (legacyTextFieldState.getHasFocus() && z) {
                CoreTextFieldKt.startInputSession(textInputService, legacyTextFieldState, textFieldValue, imeOptions, offsetMapping);
            } else {
                CoreTextFieldKt.endInputSession(legacyTextFieldState);
            }
            if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                BuildersKt.launch$default(coroutineScope, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequester, textFieldValue, legacyTextFieldState, layoutResult, offsetMapping, null), 3);
            }
            if (!focusStateImpl.isFocused()) {
                textFieldSelectionManager.m236deselect_kEHs6E$foundation(null);
            }
        }
        return Unit.INSTANCE;
    }
}
