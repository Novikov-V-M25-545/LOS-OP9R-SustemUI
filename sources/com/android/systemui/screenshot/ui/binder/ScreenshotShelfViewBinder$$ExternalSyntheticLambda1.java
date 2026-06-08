package com.android.systemui.screenshot.ui.binder;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotShelfViewBinder$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ScreenshotAnimationController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenshotAnimationController screenshotAnimationController = this.f$0;
        Animator animator = screenshotAnimationController.animator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(screenshotAnimationController.view.getTranslationX(), 0.0f);
        ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$1 = new ScreenshotAnimationController$getActionsAnimator$1(6);
        screenshotAnimationController$getActionsAnimator$1.this$0 = screenshotAnimationController;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(screenshotAnimationController$getActionsAnimator$1);
        screenshotAnimationController.animator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }
}
