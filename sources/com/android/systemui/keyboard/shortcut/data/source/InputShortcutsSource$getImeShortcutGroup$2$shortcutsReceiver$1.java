package com.android.systemui.keyboard.shortcut.data.source;

import android.view.WindowManager;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputShortcutsSource$getImeShortcutGroup$2$shortcutsReceiver$1 implements WindowManager.KeyboardShortcutsReceiver {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    public final void onKeyboardShortcutsReceived(List list) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        cancellableContinuationImpl.resumeWith(list);
    }
}
