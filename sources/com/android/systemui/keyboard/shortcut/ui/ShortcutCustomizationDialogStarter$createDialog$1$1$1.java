package com.android.systemui.keyboard.shortcut.ui;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import com.android.systemui.keyboard.shortcut.shared.model.KeyCombination;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizationDialogStarter$createDialog$1$1$1 implements Function1 {
    public /* synthetic */ ShortcutCustomizationDialogStarter this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        ShortcutCustomizationViewModel shortcutCustomizationViewModel = this.this$0.viewModel;
        shortcutCustomizationViewModel.getClass();
        List list = ShortcutCustomizationViewModel.SUPPORTED_MODIFIERS;
        boolean z = false;
        if (!list.contains(Key.m521boximpl(KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent)))) {
            if (keyEvent.isMetaPressed() && KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) == 2) {
                shortcutCustomizationViewModel.keyDownEventCache = keyEvent;
            } else if (KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) == 1) {
                long jKey = Key_androidKt.Key(keyEvent.getKeyCode());
                KeyEvent keyEvent2 = shortcutCustomizationViewModel.keyDownEventCache;
                Key keyM521boximpl = keyEvent2 != null ? Key.m521boximpl(Key_androidKt.Key(keyEvent2.getKeyCode())) : null;
                if (keyM521boximpl != null && jKey == keyM521boximpl.keyCode) {
                    KeyEvent keyEvent3 = shortcutCustomizationViewModel.keyDownEventCache;
                    keyEvent3.getClass();
                    int modifiers = keyEvent3.getModifiers();
                    Integer numValueOf = !list.contains(Key.m521boximpl(KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent3))) ? Integer.valueOf((int) (Key_androidKt.Key(keyEvent3.getKeyCode()) >> 32)) : null;
                    KeyCombination keyCombination = new KeyCombination();
                    keyCombination.modifiers = modifiers;
                    keyCombination.keyCode = numValueOf;
                    VarHandle.storeStoreFence();
                    shortcutCustomizationViewModel.shortcutCustomizationInteractor.customShortcutRepository._selectedKeyCombination.setValue(keyCombination);
                    shortcutCustomizationViewModel.keyDownEventCache = null;
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
