package com.android.systemui.keyboard.shortcut.data.source;

import android.view.WindowManager;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CurrentAppShortcutsSource implements KeyboardShortcutGroupsSource {
    public WindowManager windowManager;

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public final Object shortcutGroups(int i, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        CurrentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1 currentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1 = new CurrentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1();
        currentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        this.windowManager.requestAppKeyboardShortcuts(currentAppShortcutsSource$shortcutGroups$2$shortcutsReceiver$1, i);
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return result;
    }
}
