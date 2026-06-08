package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperSharedComponentsKt$ShortcutsSearchBar$2$1 implements Function1 {
    public /* synthetic */ FocusManager $focusManager;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (!Key.m522equalsimpl0(KeyEvent_androidKt.m524getKeyZmokQxo(((KeyEvent) obj).nativeKeyEvent), Key.DirectionDown)) {
            return Boolean.FALSE;
        }
        ((FocusOwnerImpl) this.$focusManager).m361moveFocus3ESFkO8(6);
        return Boolean.TRUE;
    }
}
