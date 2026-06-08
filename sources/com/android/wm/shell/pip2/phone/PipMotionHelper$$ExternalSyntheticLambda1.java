package com.android.wm.shell.pip2.phone;

import android.os.Bundle;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMotionHelper$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipMotionHelper f$0;

    public /* synthetic */ PipMotionHelper$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipMotionHelper pipMotionHelper = this.f$0;
        switch (i) {
            case 0:
                if (pipMotionHelper.mDismissalPending || pipMotionHelper.mSpringingToTouch || pipMotionHelper.mMagnetizedPip.getObjectStuckToTarget()) {
                    pipMotionHelper.settlePipBoundsAfterPhysicsAnimation(true);
                    PipPerfHintController.PipHighPerfSession pipHighPerfSession = pipMotionHelper.mPipHighPerfSession;
                    if (pipHighPerfSession != null) {
                        pipHighPerfSession.close();
                        pipMotionHelper.mPipHighPerfSession = null;
                    }
                } else {
                    pipMotionHelper.setAnimatingToBounds(pipMotionHelper.mPipBoundsState.mMotionBoundsState.mBoundsInMotion);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("fling_bounds_change", true);
                    pipMotionHelper.mPipTransitionState.setState(5, bundle);
                }
                break;
            case 1:
                PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
                int i2 = pipBoundsState.mMovementBounds.bottom - pipBoundsState.getBounds().top;
                if (i2 < 0) {
                    pipMotionHelper.animateToOffset(i2, pipBoundsState.getBounds());
                }
                break;
            default:
                pipMotionHelper.cancelPhysicsAnimation();
                pipMotionHelper.mMenuController.hideMenu(2);
                PipScheduler pipScheduler = pipMotionHelper.mPipScheduler;
                ShellExecutor shellExecutor = pipScheduler.mMainExecutor;
                PipScheduler$$ExternalSyntheticLambda2 pipScheduler$$ExternalSyntheticLambda2 = new PipScheduler$$ExternalSyntheticLambda2(0);
                pipScheduler$$ExternalSyntheticLambda2.f$0 = pipScheduler;
                pipScheduler$$ExternalSyntheticLambda2.f$1 = false;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(pipScheduler$$ExternalSyntheticLambda2);
                break;
        }
    }
}
