package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMotionHelper$$ExternalSyntheticLambda2 implements PhysicsAnimator.UpdateListener {
    public /* synthetic */ PipMotionHelper f$0;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj) {
        PipMotionHelper pipMotionHelper = this.f$0;
        PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
        if (pipBoundsState.mMotionBoundsState.isInMotion()) {
            PipScheduler pipScheduler = pipMotionHelper.mPipScheduler;
            pipScheduler.scheduleUserResizePip(pipBoundsState.mMotionBoundsState.mBoundsInMotion, 0.0f, pipScheduler.mPipDisplayLayoutState.mDisplayId);
        }
    }
}
