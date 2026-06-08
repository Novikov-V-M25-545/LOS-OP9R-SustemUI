package com.android.systemui.inputdevice.tutorial.ui.composable;

import android.view.KeyEvent;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionKeyTutorialScreenKt$ActionKeyTutorialScreen$1$1 implements Function1 {
    public /* synthetic */ MutableState $actionState$delegate;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj).nativeKeyEvent;
        if (Key.m522equalsimpl0(KeyEvent_androidKt.m524getKeyZmokQxo(keyEvent), Key.MetaLeft) && KeyEvent_androidKt.m525getTypeZmokQxo(keyEvent) == 1) {
            this.$actionState$delegate.setValue(new TutorialActionState.Finished(R.raw.action_key_success));
        }
        return Boolean.TRUE;
    }
}
