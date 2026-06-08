package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyMappingKt$commonKeyMapping$1 implements KeyMapping {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $shortcutModifier;

    public /* synthetic */ KeyMappingKt$commonKeyMapping$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.text.KeyMapping
    /* JADX INFO: renamed from: map-ZmokQxo */
    public final KeyCommand mo190mapZmokQxo(KeyEvent keyEvent) {
        KeyCommand keyCommand = null;
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = (Function1) this.$shortcutModifier;
                if (((Boolean) function1.invoke(androidx.compose.ui.input.key.KeyEvent.m523boximpl(keyEvent))).booleanValue() && keyEvent.isShiftPressed()) {
                    long jKey = Key_androidKt.Key(keyEvent.getKeyCode());
                    int i = MappedKeys.$r8$clinit;
                    if (Key.m522equalsimpl0(jKey, MappedKeys.Z)) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (((Boolean) function1.invoke(androidx.compose.ui.input.key.KeyEvent.m523boximpl(keyEvent))).booleanValue()) {
                    long jM524getKeyZmokQxo = KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent);
                    int i2 = MappedKeys.$r8$clinit;
                    if (Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.C) || Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.Insert)) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.V)) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.X)) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.A)) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.Y)) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m522equalsimpl0(jM524getKeyZmokQxo, MappedKeys.Z)) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (keyEvent.isCtrlPressed()) {
                    return null;
                }
                if (keyEvent.isShiftPressed()) {
                    long jKey2 = Key_androidKt.Key(keyEvent.getKeyCode());
                    int i3 = MappedKeys.$r8$clinit;
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionLeft)) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionRight)) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionUp)) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.DirectionDown)) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.PageUp)) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.PageDown)) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.MoveHome)) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.MoveEnd)) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m522equalsimpl0(jKey2, MappedKeys.Insert)) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jKey3 = Key_androidKt.Key(keyEvent.getKeyCode());
                int i4 = MappedKeys.$r8$clinit;
                if (Key.m522equalsimpl0(jKey3, MappedKeys.DirectionLeft)) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.DirectionRight)) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.DirectionUp)) {
                    return KeyCommand.UP;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.DirectionDown)) {
                    return KeyCommand.DOWN;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.DirectionCenter)) {
                    return KeyCommand.CENTER;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.PageUp)) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.PageDown)) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.MoveHome)) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.MoveEnd)) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Enter) || Key.m522equalsimpl0(jKey3, MappedKeys.NumPadEnter)) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Backspace)) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Delete)) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Paste)) {
                    return KeyCommand.PASTE;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Cut)) {
                    return KeyCommand.CUT;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Copy)) {
                    return KeyCommand.COPY;
                }
                if (Key.m522equalsimpl0(jKey3, MappedKeys.Tab)) {
                    return KeyCommand.TAB;
                }
                return null;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                    long jKey4 = Key_androidKt.Key(keyEvent.getKeyCode());
                    if (Key.m522equalsimpl0(jKey4, MappedKeys.DirectionLeft)) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m522equalsimpl0(jKey4, MappedKeys.DirectionRight)) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m522equalsimpl0(jKey4, MappedKeys.DirectionUp)) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m522equalsimpl0(jKey4, MappedKeys.DirectionDown)) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    long jKey5 = Key_androidKt.Key(keyEvent.getKeyCode());
                    if (Key.m522equalsimpl0(jKey5, MappedKeys.DirectionLeft)) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.DirectionRight)) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.DirectionUp)) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.DirectionDown)) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.H)) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.Delete)) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.Backspace)) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m522equalsimpl0(jKey5, MappedKeys.Backslash)) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (keyEvent.isShiftPressed()) {
                    long jKey6 = Key_androidKt.Key(keyEvent.getKeyCode());
                    if (Key.m522equalsimpl0(jKey6, MappedKeys.MoveHome)) {
                        keyCommand = KeyCommand.SELECT_LINE_START;
                    } else if (Key.m522equalsimpl0(jKey6, MappedKeys.MoveEnd)) {
                        keyCommand = KeyCommand.SELECT_LINE_END;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long jKey7 = Key_androidKt.Key(keyEvent.getKeyCode());
                    if (Key.m522equalsimpl0(jKey7, MappedKeys.Backspace)) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else if (Key.m522equalsimpl0(jKey7, MappedKeys.Delete)) {
                        keyCommand = KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? ((KeyMappingKt$commonKeyMapping$1) this.$shortcutModifier).mo190mapZmokQxo(keyEvent) : keyCommand;
        }
    }
}
