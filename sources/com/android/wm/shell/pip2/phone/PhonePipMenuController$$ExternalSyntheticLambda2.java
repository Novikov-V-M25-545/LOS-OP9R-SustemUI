package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pip2.phone.PipTouchHandler;
import java.lang.invoke.VarHandle;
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
                PipMotionHelper pipMotionHelper = pipTouchHandler.mMotionHelper;
                pipMotionHelper.cancelPhysicsAnimation();
                pipMotionHelper.mMenuController.hideMenu(2);
                PipScheduler pipScheduler = pipMotionHelper.mPipScheduler;
                ShellExecutor shellExecutor = pipScheduler.mMainExecutor;
                PipScheduler$$ExternalSyntheticLambda2 pipScheduler$$ExternalSyntheticLambda2 = new PipScheduler$$ExternalSyntheticLambda2(0);
                pipScheduler$$ExternalSyntheticLambda2.f$0 = pipScheduler;
                pipScheduler$$ExternalSyntheticLambda2.f$1 = true;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(pipScheduler$$ExternalSyntheticLambda2);
                break;
            case 1:
                PipTouchHandler pipTouchHandler2 = pipMenuListener.this$0;
                pipTouchHandler2.mMenuController.showMenuInternal(1, pipTouchHandler2.mPipBoundsState.getBounds(), true, pipTouchHandler2.willResizeMenu(), false);
                break;
            default:
                pipMenuListener.this$0.mMotionHelper.expandLeavePip();
                break;
        }
    }
}
