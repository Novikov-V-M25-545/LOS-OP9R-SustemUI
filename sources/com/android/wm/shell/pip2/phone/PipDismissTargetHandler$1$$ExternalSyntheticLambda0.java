package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.phone.PipDismissTargetHandler;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipDismissTargetHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PipDismissTargetHandler.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        PipDismissTargetHandler pipDismissTargetHandler = this.f$0.this$0;
        PipMotionHelper pipMotionHelper = pipDismissTargetHandler.mMotionHelper;
        pipMotionHelper.mDismissalPending = true;
        PhysicsAnimator physicsAnimator = pipMotionHelper.mTemporaryBoundsPhysicsAnimator;
        PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
        physicsAnimator.spring(FloatProperties.RECT_Y, (pipBoundsState.getBounds().height() * 2) + pipBoundsState.mMovementBounds.bottom, 0.0f, pipMotionHelper.mSpringConfig);
        PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(2);
        pipMotionHelper$$ExternalSyntheticLambda1.f$0 = pipMotionHelper;
        VarHandle.storeStoreFence();
        physicsAnimator.withEndActions(pipMotionHelper$$ExternalSyntheticLambda1);
        pipMotionHelper.startBoundsAnimator(pipBoundsState.getBounds().left, pipBoundsState.getBounds().height() + pipBoundsState.getBounds().bottom, null);
        pipMotionHelper.mDismissalPending = false;
        if (pipDismissTargetHandler.mEnableDismissDragToEdge) {
            pipDismissTargetHandler.mTargetViewContainer.hide();
        }
        pipDismissTargetHandler.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_DRAG_TO_REMOVE);
    }
}
