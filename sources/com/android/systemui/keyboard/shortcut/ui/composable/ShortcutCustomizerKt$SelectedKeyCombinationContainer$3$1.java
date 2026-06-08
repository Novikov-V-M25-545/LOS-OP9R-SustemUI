package com.android.systemui.keyboard.shortcut.ui.composable;

import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizerKt$SelectedKeyCombinationContainer$3$1 implements Function1 {
    public /* synthetic */ FocusManager $focusManager;
    public /* synthetic */ Function0 $onClearSelectedKeyCombination;
    public /* synthetic */ Function0 $onConfirmSetShortcut;
    public /* synthetic */ Function1 $onShortcutKeyCombinationSelected;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        boolean z = true;
        if (!((Boolean) this.$onShortcutKeyCombinationSelected.invoke(androidx.compose.ui.input.key.KeyEvent.m523boximpl(keyEvent))).booleanValue()) {
            if (KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) == 1) {
                long jKey = Key_androidKt.Key(keyEvent.getKeyCode());
                if (Key.m522equalsimpl0(jKey, Key.Enter)) {
                    this.$onConfirmSetShortcut.invoke();
                    return Boolean.TRUE;
                }
                if (Key.m522equalsimpl0(jKey, Key.Backspace)) {
                    this.$onClearSelectedKeyCombination.invoke();
                    return Boolean.TRUE;
                }
                if (!Key.m522equalsimpl0(jKey, Key.DirectionDown)) {
                    return Boolean.FALSE;
                }
                ((FocusOwnerImpl) this.$focusManager).m361moveFocus3ESFkO8(6);
                return Boolean.TRUE;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
