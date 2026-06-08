package com.android.wm.shell.onehanded;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import com.android.wm.shell.onehanded.OneHandedAnimationController;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ OneHandedDisplayAreaOrganizer f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = this.f$0;
        float f = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        WindowContainerToken windowContainerToken = (WindowContainerToken) obj;
        SurfaceControl surfaceControl = (SurfaceControl) obj2;
        float f2 = i;
        int i3 = oneHandedDisplayAreaOrganizer.mEnterExitAnimationDurationMs;
        OneHandedAnimationController oneHandedAnimationController = oneHandedDisplayAreaOrganizer.mAnimationController;
        Rect rect = oneHandedDisplayAreaOrganizer.mLastVisualDisplayBounds;
        HashMap map = oneHandedAnimationController.mAnimatorMap;
        OneHandedAnimationController.OneHandedInterpolator oneHandedInterpolator = oneHandedAnimationController.mInterpolator;
        OneHandedSurfaceTransactionHelper oneHandedSurfaceTransactionHelper = oneHandedAnimationController.mSurfaceTransactionHelper;
        OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator = (OneHandedAnimationController.OneHandedTransitionAnimator) map.get(windowContainerToken);
        if (oneHandedTransitionAnimator == null) {
            HashMap map2 = oneHandedAnimationController.mAnimatorMap;
            OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimatorOfYOffset = OneHandedAnimationController.OneHandedTransitionAnimator.ofYOffset(windowContainerToken, surfaceControl, f, f2, rect);
            oneHandedTransitionAnimatorOfYOffset.mSurfaceTransactionHelper = oneHandedSurfaceTransactionHelper;
            oneHandedTransitionAnimatorOfYOffset.setInterpolator(oneHandedInterpolator);
            oneHandedTransitionAnimatorOfYOffset.setFloatValues(0.0f, 1.0f);
            map2.put(windowContainerToken, oneHandedTransitionAnimatorOfYOffset);
        } else if (oneHandedTransitionAnimator.isRunning()) {
            oneHandedTransitionAnimator.mEndValue = f2;
        } else {
            oneHandedTransitionAnimator.cancel();
            HashMap map3 = oneHandedAnimationController.mAnimatorMap;
            OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimatorOfYOffset2 = OneHandedAnimationController.OneHandedTransitionAnimator.ofYOffset(windowContainerToken, surfaceControl, f, f2, rect);
            oneHandedTransitionAnimatorOfYOffset2.mSurfaceTransactionHelper = oneHandedSurfaceTransactionHelper;
            oneHandedTransitionAnimatorOfYOffset2.setInterpolator(oneHandedInterpolator);
            oneHandedTransitionAnimatorOfYOffset2.setFloatValues(0.0f, 1.0f);
            map3.put(windowContainerToken, oneHandedTransitionAnimatorOfYOffset2);
        }
        OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator2 = (OneHandedAnimationController.OneHandedTransitionAnimator) oneHandedAnimationController.mAnimatorMap.get(windowContainerToken);
        if (oneHandedTransitionAnimator2 != null) {
            oneHandedTransitionAnimator2.mTransitionDirection = i2;
            OneHandedAnimationCallback oneHandedAnimationCallback = oneHandedDisplayAreaOrganizer.mOneHandedAnimationCallback;
            if (oneHandedAnimationCallback != null) {
                oneHandedTransitionAnimator2.mOneHandedAnimationCallbacks.add(oneHandedAnimationCallback);
            }
            OneHandedTutorialHandler oneHandedTutorialHandler = oneHandedDisplayAreaOrganizer.mTutorialHandler;
            if (oneHandedTutorialHandler != null) {
                oneHandedTransitionAnimator2.mOneHandedAnimationCallbacks.add(oneHandedTutorialHandler);
            }
            oneHandedTransitionAnimator2.setDuration(i3).start();
        }
    }
}
