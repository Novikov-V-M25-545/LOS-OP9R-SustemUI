package com.android.wm.shell.desktopmode.animation;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopToFullscreenTaskAnimator {
    public final Context context;
    public final DisplayController displayController;
    public final Function0 transactionSupplier;

    public DesktopToFullscreenTaskAnimator(Context context, Function0 function0, DisplayController displayController) {
        this.context = context;
        this.transactionSupplier = function0;
        this.displayController = displayController;
    }

    public final void animate(TransitionInfo.Change change, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, ExitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0, Point point) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            throw new IllegalStateException("Expected non-null task info");
        }
        Context displayContext = this.displayController.getDisplayContext(taskInfo.displayId);
        if (displayContext == null) {
            displayContext = this.context;
        }
        int i = displayContext.getResources().getDisplayMetrics().widthPixels;
        int i2 = displayContext.getResources().getDisplayMetrics().heightPixels;
        SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (point == null) {
            point = new Point(startAbsBounds.left, startAbsBounds.top);
        }
        float fWidth = startAbsBounds.width() / i;
        transaction.hide(leash).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).apply();
        SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) this.transactionSupplier.invoke();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(336L);
        DesktopToFullscreenTaskAnimator$animate$1$1 desktopToFullscreenTaskAnimator$animate$1$1 = new DesktopToFullscreenTaskAnimator$animate$1$1();
        desktopToFullscreenTaskAnimator$animate$1$1.$startPosition = point;
        desktopToFullscreenTaskAnimator$animate$1$1.$scaleX = fWidth;
        desktopToFullscreenTaskAnimator$animate$1$1.$scaleY = startAbsBounds.height() / i2;
        desktopToFullscreenTaskAnimator$animate$1$1.$updateTransaction = transaction2;
        desktopToFullscreenTaskAnimator$animate$1$1.$leash = leash;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(desktopToFullscreenTaskAnimator$animate$1$1);
        DesktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1 desktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1 = new DesktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1();
        desktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$onAnimationEnd$inlined = exitDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
        desktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$finishCallback$inlined = transitionFinishCallback;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(desktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1);
        valueAnimatorOfFloat.start();
    }
}
