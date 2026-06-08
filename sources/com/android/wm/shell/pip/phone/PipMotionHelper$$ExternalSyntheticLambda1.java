package com.android.wm.shell.pip.phone;

import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;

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
                PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
                if (!pipMotionHelper.mDismissalPending && !pipMotionHelper.mSpringingToTouch && !pipMotionHelper.mMagnetizedPip.getObjectStuckToTarget()) {
                    pipBoundsState.setBounds(pipBoundsState.mMotionBoundsState.mBoundsInMotion);
                    pipMotionHelper.mFloatingContentCoordinator.onContentMoved(pipMotionHelper);
                    pipBoundsState.mMotionBoundsState.mBoundsInMotion.setEmpty();
                    if (!pipMotionHelper.mDismissalPending) {
                        pipMotionHelper.mPipTaskOrganizer.scheduleFinishResizePip(pipBoundsState.getBounds(), 0, null);
                    }
                }
                pipBoundsState.mMotionBoundsState.mAnimatingToBounds.setEmpty();
                pipMotionHelper.mSpringingToTouch = false;
                pipMotionHelper.mDismissalPending = false;
                PipPerfHintController.PipHighPerfSession pipHighPerfSession = pipMotionHelper.mPipHighPerfSession;
                if (pipHighPerfSession != null) {
                    pipHighPerfSession.close();
                    pipMotionHelper.mPipHighPerfSession = null;
                }
                break;
            default:
                pipMotionHelper.dismissPip();
                break;
        }
    }
}
