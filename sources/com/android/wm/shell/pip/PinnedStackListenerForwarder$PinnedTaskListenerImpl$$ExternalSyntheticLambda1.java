package com.android.wm.shell.pip;

import com.android.wm.shell.pip.PinnedStackListenerForwarder;
import com.android.wm.shell.pip.phone.PipController;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ PinnedStackListenerForwarder.PinnedTaskListenerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PinnedStackListenerForwarder.PinnedTaskListenerImpl pinnedTaskListenerImpl = this.f$0;
        boolean z = this.f$1;
        ArrayList arrayList = PinnedStackListenerForwarder.this.mListeners;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((PipController.PipControllerPinnedTaskListener) arrayList.get(i)).this$0.updateMovementBounds(null, false, z, false, null);
        }
    }
}
