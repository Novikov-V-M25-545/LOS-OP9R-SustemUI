package com.android.wm.shell.pip.phone;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.pip.phone.PipTouchHandler;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhonePipMenuController$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipTouchHandler.PipMenuListener pipMenuListener = (PipTouchHandler.PipMenuListener) obj;
        switch (this.$r8$classId) {
            case 0:
                PipTouchHandler pipTouchHandler = pipMenuListener.this$0;
                PipTouchState pipTouchState = pipTouchHandler.mTouchState;
                pipTouchState.mIsWaitingForDoubleTap = false;
                ((HandlerExecutor) pipTouchState.mMainExecutor).removeCallbacks(pipTouchState.mDoubleTapTimeoutCallback);
                pipTouchHandler.mMotionHelper.dismissPip();
                break;
            case 1:
                PipTouchHandler pipTouchHandler2 = pipMenuListener.this$0;
                pipTouchHandler2.mMenuController.showMenuInternal$1(1, pipTouchHandler2.mPipBoundsState.getBounds(), true, pipTouchHandler2.willResizeMenu(), false);
                break;
            default:
                pipMenuListener.this$0.mMotionHelper.expandLeavePip$1(false, false);
                break;
        }
    }
}
