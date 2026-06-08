package com.android.wm.shell.bubbles;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesNavBarGestureTracker$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BubblesNavBarGestureTracker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BubblesNavBarGestureTracker bubblesNavBarGestureTracker = this.f$0;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -4230696345096735024L, 0, null);
        }
        BubblesNavBarInputEventReceiver bubblesNavBarInputEventReceiver = bubblesNavBarGestureTracker.mInputEventReceiver;
        if (bubblesNavBarInputEventReceiver != null) {
            bubblesNavBarGestureTracker.mInputManager.pilferPointers(bubblesNavBarInputEventReceiver.getToken());
        }
    }
}
