package androidx.compose.foundation.text;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1 implements Function1 {
    public /* synthetic */ FocusManager $focusManager;
    public /* synthetic */ LegacyTextFieldState $state;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        FocusManager focusManager = this.$focusManager;
        InputDevice device = keyEvent.getDevice();
        boolean zM361moveFocus3ESFkO8 = false;
        if (device != null && device.supportsSource(513) && !device.isVirtual() && KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) == 2 && keyEvent.getSource() != 257) {
            if (TextFieldFocusModifier_androidKt.m197access$isKeyCodeYhN2O0w(19, keyEvent)) {
                zM361moveFocus3ESFkO8 = ((FocusOwnerImpl) focusManager).m361moveFocus3ESFkO8(5);
            } else if (TextFieldFocusModifier_androidKt.m197access$isKeyCodeYhN2O0w(20, keyEvent)) {
                zM361moveFocus3ESFkO8 = ((FocusOwnerImpl) focusManager).m361moveFocus3ESFkO8(6);
            } else if (TextFieldFocusModifier_androidKt.m197access$isKeyCodeYhN2O0w(21, keyEvent)) {
                zM361moveFocus3ESFkO8 = ((FocusOwnerImpl) focusManager).m361moveFocus3ESFkO8(3);
            } else if (TextFieldFocusModifier_androidKt.m197access$isKeyCodeYhN2O0w(22, keyEvent)) {
                zM361moveFocus3ESFkO8 = ((FocusOwnerImpl) focusManager).m361moveFocus3ESFkO8(4);
            } else if (TextFieldFocusModifier_androidKt.m197access$isKeyCodeYhN2O0w(23, keyEvent)) {
                DelegatingSoftwareKeyboardController delegatingSoftwareKeyboardController = this.$state.keyboardController;
                if (delegatingSoftwareKeyboardController != null) {
                    delegatingSoftwareKeyboardController.show();
                }
                zM361moveFocus3ESFkO8 = true;
            }
        }
        return Boolean.valueOf(zM361moveFocus3ESFkO8);
    }
}
