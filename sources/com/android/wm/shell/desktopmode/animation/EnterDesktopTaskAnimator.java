package com.android.wm.shell.desktopmode.animation;

import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EnterDesktopTaskAnimator {
    public final int animationDuration;
    public final DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl onTaskResizeAnimationListener;
    public final RectEvaluator rectEvaluator = new RectEvaluator();
    public final Function0 transactionSupplier;

    public EnterDesktopTaskAnimator(Context context, Function0 function0, DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl) {
        this.transactionSupplier = function0;
        this.onTaskResizeAnimationListener = exclusionRegionListenerImpl;
        this.animationDuration = context.getResources().getInteger(R.integer.to_desktop_animation_duration_ms);
    }

    public final void animate(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            throw new IllegalStateException("Expected non-null taskId");
        }
        int i = taskInfo.taskId;
        SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        Point endRelOffset = change.getEndRelOffset();
        transaction.setPosition(leash, startAbsBounds.left, startAbsBounds.top).setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height());
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl != null) {
            exclusionRegionListenerImpl.onAnimationStart(i, transaction, startAbsBounds);
        } else {
            transaction.apply();
        }
        SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.transactionSupplier.invoke();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, endAbsBounds);
        valueAnimatorOfObject.setDuration(this.animationDuration);
        EnterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1 enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1 = new EnterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1();
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$finishTransaction$inlined = transaction2;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$leash$inlined = leash;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$endOffset$inlined = endRelOffset;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$endBounds$inlined = endAbsBounds;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.this$0 = this;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$taskId$inlined = i;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$finishCallback$inlined = transitionFinishCallback;
        enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1.$onAnimationEnd$inlined = enterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addListener(enterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1);
        EnterDesktopTaskAnimator$animate$1$2 enterDesktopTaskAnimator$animate$1$2 = new EnterDesktopTaskAnimator$animate$1$2();
        enterDesktopTaskAnimator$animate$1$2.$updateTransaction = transaction3;
        enterDesktopTaskAnimator$animate$1$2.$leash = leash;
        enterDesktopTaskAnimator$animate$1$2.this$0 = this;
        enterDesktopTaskAnimator$animate$1$2.$taskId = i;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(enterDesktopTaskAnimator$animate$1$2);
        valueAnimatorOfObject.start();
    }
}
