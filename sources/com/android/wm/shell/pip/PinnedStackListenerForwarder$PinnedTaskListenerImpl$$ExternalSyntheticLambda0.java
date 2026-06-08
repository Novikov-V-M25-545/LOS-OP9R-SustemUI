package com.android.wm.shell.pip;

import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip.PinnedStackListenerForwarder;
import com.android.wm.shell.pip.phone.PipController;
import com.android.wm.shell.pip.phone.PipTouchHandler;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PinnedStackListenerForwarder$PinnedTaskListenerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PinnedStackListenerForwarder.PinnedTaskListenerImpl f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PinnedStackListenerForwarder.PinnedTaskListenerImpl pinnedTaskListenerImpl = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        ArrayList arrayList = PinnedStackListenerForwarder.this.mListeners;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            PipController pipController = ((PipController.PipControllerPinnedTaskListener) obj).this$0;
            PipBoundsState pipBoundsState = pipController.mPipBoundsState;
            pipBoundsState.mIsImeShowing = z;
            pipBoundsState.mImeHeight = i;
            if (z) {
                pipBoundsState.mRestoreBounds.set(pipBoundsState.getBounds());
            }
            PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
            pipTouchHandler.mIsImeShowing = z;
            pipTouchHandler.mImeHeight = i;
            if (z) {
                pipController.updatePipPositionForKeepClearAreas();
            }
        }
    }
}
