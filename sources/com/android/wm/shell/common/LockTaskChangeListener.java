package com.android.wm.shell.common;

import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda4;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockTaskChangeListener implements TaskStackListenerCallback {
    public LinkedHashSet listeners;
    public int lockTaskMode;
    public TaskStackListenerImpl taskStackListenerImpl;

    /* JADX INFO: renamed from: com.android.wm.shell.common.LockTaskChangeListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ LockTaskChangeListener $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            LockTaskChangeListener lockTaskChangeListener = this.$tmp0;
            lockTaskChangeListener.taskStackListenerImpl.addListener(lockTaskChangeListener);
        }
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onLockTaskModeChanged(int i) {
        this.lockTaskMode = i;
        for (DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel : this.listeners) {
            desktopModeWindowDecorViewModel.getClass();
            desktopModeWindowDecorViewModel.forAllWindowDecorations(new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda4(), false);
        }
    }
}
