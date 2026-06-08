package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipDisplayTransferHandler$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ PipDisplayTransferHandler f$0;
    public /* synthetic */ Rect f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipDisplayTransferHandler pipDisplayTransferHandler = this.f$0;
        Rect rect = this.f$1;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5267307907399404687L, 4, "PipDisplayTransferHandler", Long.valueOf(pipDisplayTransferHandler.mTargetDisplayId));
        }
        pipDisplayTransferHandler.mPipScheduler.scheduleFinishPipBoundsChange(rect);
        pipDisplayTransferHandler.mPipTransitionState.setState(4, null);
        pipDisplayTransferHandler.mPipBoundsState.setHasUserResizedPip();
        pipDisplayTransferHandler.mWaitingForDisplayTransfer = false;
    }
}
