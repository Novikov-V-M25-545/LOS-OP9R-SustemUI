package com.android.systemui.screenshot;

import android.animation.Animator;
import com.android.systemui.screenshot.ui.viewmodel.AnimationState;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    public /* synthetic */ ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = this.this$0.callbacks;
                if (screenshotController$reloadAssets$1 != null) {
                    screenshotController$reloadAssets$1.this$0.finishDismiss();
                }
                break;
            case 1:
                ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$12 = this.this$0.callbacks;
                if (screenshotController$reloadAssets$12 != null) {
                    screenshotController$reloadAssets$12.this$0.screenshotHandler.resetTimeout();
                }
                ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0;
                ThumbnailObserver thumbnailObserver = screenshotShelfViewProxy.thumbnailObserver;
                ScreenshotViewModel screenshotViewModel = screenshotShelfViewProxy.viewModel;
                AnimationState animationState = AnimationState.ENTRANCE_COMPLETE;
                StateFlowImpl stateFlowImpl = screenshotViewModel._animationState;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, animationState);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
            case 1:
                break;
            default:
                ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0;
                ThumbnailObserver thumbnailObserver = screenshotShelfViewProxy.thumbnailObserver;
                ScreenshotViewModel screenshotViewModel = screenshotShelfViewProxy.viewModel;
                AnimationState animationState = AnimationState.ENTRANCE_STARTED;
                StateFlowImpl stateFlowImpl = screenshotViewModel._animationState;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, animationState);
                break;
        }
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$screenshot$ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }
}
