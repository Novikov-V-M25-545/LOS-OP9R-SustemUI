package com.android.systemui.screenshot.scroll;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.android.systemui.screenshot.ScreenshotController$reloadAssets$1;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.scroll.LongScreenshotData;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$runLongScreenshotTransition$2;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1 implements LongScreenshotData.TransitionDestination {
    public /* synthetic */ ScrollCaptureController.LongScreenshot $it;
    public /* synthetic */ ScreenshotController$reloadAssets$1 $transition;

    @Override // com.android.systemui.screenshot.scroll.LongScreenshotData.TransitionDestination
    public final void setTransitionDestination(Rect rect, LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4) {
        ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = this.$transition;
        ScrollCaptureController.LongScreenshot longScreenshot = this.$it;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = screenshotController$reloadAssets$1.this$0.viewProxy;
        ScreenshotAnimationController screenshotAnimationController = screenshotShelfViewProxy.animationController;
        screenshotAnimationController.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$1 = new ScreenshotAnimationController$getActionsAnimator$1(7);
        screenshotAnimationController$getActionsAnimator$1.this$0 = screenshotAnimationController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(screenshotAnimationController$getActionsAnimator$1);
        screenshotAnimationController.scrollTransitionPreview.setVisibility(0);
        screenshotAnimationController.scrollTransitionPreview.setImageBitmap(longScreenshot.toBitmap());
        float x = screenshotAnimationController.scrollTransitionPreview.getX();
        float y = screenshotAnimationController.scrollTransitionPreview.getY();
        int[] locationOnScreen = screenshotAnimationController.scrollTransitionPreview.getLocationOnScreen();
        rect.offset(((int) x) - locationOnScreen[0], ((int) y) - locationOnScreen[1]);
        screenshotAnimationController.scrollTransitionPreview.setPivotX(0.0f);
        screenshotAnimationController.scrollTransitionPreview.setPivotY(0.0f);
        screenshotAnimationController.scrollTransitionPreview.setAlpha(1.0f);
        float width = screenshotAnimationController.scrollTransitionPreview.getWidth() / longScreenshot.getWidth();
        Matrix matrix = new Matrix();
        matrix.setScale(width, width);
        matrix.postTranslate(longScreenshot.getLeft() * width, longScreenshot.getTop() * width);
        screenshotAnimationController.scrollTransitionPreview.setImageMatrix(matrix);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ScreenshotAnimationController$runLongScreenshotTransition$2 screenshotAnimationController$runLongScreenshotTransition$2 = new ScreenshotAnimationController$runLongScreenshotTransition$2();
        screenshotAnimationController$runLongScreenshotTransition$2.$destinationScale = rect.width() / screenshotAnimationController.scrollTransitionPreview.getWidth();
        screenshotAnimationController$runLongScreenshotTransition$2.this$0 = screenshotAnimationController;
        screenshotAnimationController$runLongScreenshotTransition$2.$startX = x;
        screenshotAnimationController$runLongScreenshotTransition$2.$destRect = rect;
        screenshotAnimationController$runLongScreenshotTransition$2.$startY = y;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(screenshotAnimationController$runLongScreenshotTransition$2);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$12 = new ScreenshotAnimationController$getActionsAnimator$1(8);
        screenshotAnimationController$getActionsAnimator$12.this$0 = screenshotAnimationController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(screenshotAnimationController$getActionsAnimator$12);
        ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(0);
        screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1.$onTransitionEnd$inlined = longScreenshotActivity$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addListener(screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1);
        animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat).before(valueAnimatorOfFloat3);
        screenshotAnimationController.animator = animatorSet;
        ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(0);
        screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1.this$0 = screenshotShelfViewProxy;
        VarHandle.storeStoreFence();
        animatorSet.addListener(screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1);
        animatorSet.start();
    }
}
