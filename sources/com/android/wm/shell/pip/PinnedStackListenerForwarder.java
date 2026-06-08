package com.android.wm.shell.pip;

import android.view.IPinnedTaskListener;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PinnedStackListenerForwarder {
    public PinnedTaskListenerImpl mListenerImpl;
    public ArrayList mListeners;
    public ShellExecutor mMainExecutor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PinnedTaskListenerImpl extends IPinnedTaskListener.Stub {
        public PinnedTaskListenerImpl() {
        }

        public final void onImeVisibilityChanged(boolean z, int i) {
            ShellExecutor shellExecutor = PinnedStackListenerForwarder.this.mMainExecutor;
            PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0 pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0 = new PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0();
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0.f$0 = this;
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0.f$1 = z;
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0);
        }

        public final void onMovementBoundsChanged(boolean z) {
            ShellExecutor shellExecutor = PinnedStackListenerForwarder.this.mMainExecutor;
            PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1 pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1 = new PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1();
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1.f$0 = this;
            pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1.f$1 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1);
        }
    }
}
