package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.Key_androidKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyMapping_androidKt$platformDefaultKeyMapping$1 implements KeyMapping {
    @Override // androidx.compose.foundation.text.KeyMapping
    /* JADX INFO: renamed from: map-ZmokQxo */
    public final KeyCommand mo190mapZmokQxo(KeyEvent keyEvent) {
        KeyCommand keyCommand = null;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long jKey = Key_androidKt.Key(keyEvent.getKeyCode());
            if (Key.m522equalsimpl0(jKey, MappedKeys.DirectionLeft)) {
                keyCommand = KeyCommand.SELECT_LINE_LEFT;
            } else if (Key.m522equalsimpl0(jKey, MappedKeys.DirectionRight)) {
                keyCommand = KeyCommand.SELECT_LINE_RIGHT;
            } else if (Key.m522equalsimpl0(jKey, MappedKeys.DirectionUp)) {
                keyCommand = KeyCommand.SELECT_HOME;
            } else if (Key.m522equalsimpl0(jKey, MappedKeys.DirectionDown)) {
                keyCommand = KeyCommand.SELECT_END;
            }
        } else if (keyEvent.isAltPressed()) {
            long jKey2 = Key_androidKt.Key(keyEvent.getKeyCode());
            if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionLeft)) {
                keyCommand = KeyCommand.LINE_LEFT;
            } else if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionRight)) {
                keyCommand = KeyCommand.LINE_RIGHT;
            } else if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionUp)) {
                keyCommand = KeyCommand.HOME;
            } else if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionDown)) {
                keyCommand = KeyCommand.END;
            }
        }
        return keyCommand == null ? KeyMappingKt.defaultKeyMapping.mo190mapZmokQxo(keyEvent) : keyCommand;
    }
}
