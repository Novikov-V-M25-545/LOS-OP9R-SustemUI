package com.android.wm.shell.pip.phone;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pip.PipAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController f$0;

    public /* synthetic */ PipController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.updateMovementBounds(null, false, false, false, null);
                break;
            case 1:
                PipController pipController = this.f$0;
                PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = pipController.mMovePipInResponseToKeepClearAreasChangeCallback;
                ShellExecutor shellExecutor = pipController.mMainExecutor;
                if (!pipController.mIsKeyguardShowingOrAnimating && !pipController.mPipBoundsState.isStashed()) {
                    PipAnimationController.PipTransitionAnimator pipTransitionAnimator = pipController.mPipAnimationController.mCurrentAnimator;
                    if (pipTransitionAnimator != null && pipTransitionAnimator.isRunning()) {
                        HandlerExecutor handlerExecutor = (HandlerExecutor) shellExecutor;
                        handlerExecutor.removeCallbacks(pipController$$ExternalSyntheticLambda3);
                        handlerExecutor.executeDelayed(pipController$$ExternalSyntheticLambda3, PipController.PIP_KEEP_CLEAR_AREAS_DELAY);
                    } else {
                        pipController.updatePipPositionForKeepClearAreas();
                    }
                }
                break;
            case 2:
                PipTouchState pipTouchState = this.f$0.mTouchHandler.mTouchState;
                pipTouchState.mAllowTouches = true;
                if (pipTouchState.mIsUserInteracting) {
                    pipTouchState.reset();
                }
                break;
            default:
                this.f$0.onInit();
                break;
        }
    }
}
