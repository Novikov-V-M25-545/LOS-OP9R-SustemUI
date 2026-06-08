package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoreTextFieldSemanticsModifierNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = this.f$0;
        switch (i) {
            case 0:
                DelegatableNodeKt.requestAutofill(coreTextFieldSemanticsModifierNode);
                break;
            case 1:
                coreTextFieldSemanticsModifierNode.manager.enterSelectionMode$foundation(true);
                break;
            case 2:
                coreTextFieldSemanticsModifierNode.manager.copy$foundation(true);
                break;
            case 3:
                coreTextFieldSemanticsModifierNode.manager.cut$foundation();
                break;
            case 4:
                DelegatableNodeKt.requestAutofill(coreTextFieldSemanticsModifierNode);
                break;
            case 5:
                coreTextFieldSemanticsModifierNode.manager.paste$foundation();
                break;
            case 6:
                coreTextFieldSemanticsModifierNode.state.onImeActionPerformed.invoke(ImeAction.m695boximpl(coreTextFieldSemanticsModifierNode.imeOptions.imeAction));
                break;
            default:
                LegacyTextFieldState legacyTextFieldState = coreTextFieldSemanticsModifierNode.state;
                FocusRequester focusRequester = coreTextFieldSemanticsModifierNode.focusRequester;
                if (legacyTextFieldState.getHasFocus()) {
                    DelegatingSoftwareKeyboardController delegatingSoftwareKeyboardController = legacyTextFieldState.keyboardController;
                    if (delegatingSoftwareKeyboardController != null) {
                        delegatingSoftwareKeyboardController.show();
                    }
                } else {
                    FocusRequester.m362requestFocus3ESFkO8$default(focusRequester);
                }
                break;
        }
        return Boolean.TRUE;
    }
}
