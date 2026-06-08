package com.android.wm.shell.desktopmode;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeDragAndDropAnimatorHelper$createSpringAnimator$1 implements PhysicsAnimator.UpdateListener {
    public /* synthetic */ TransitionInfo.Change $change;
    public /* synthetic */ Rect $draggedTaskBounds;
    public /* synthetic */ Rect $endBounds;
    public /* synthetic */ Ref$BooleanRef $hasCalledStart;
    public /* synthetic */ DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 $onStart;
    public /* synthetic */ SurfaceControl.Transaction $transaction;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj) {
        Rect rect = (Rect) obj;
        Ref$BooleanRef ref$BooleanRef = this.$hasCalledStart;
        if (!ref$BooleanRef.element) {
            this.$onStart.invoke();
            ref$BooleanRef.element = true;
        }
        float f = SpringDragToDesktopTransitionHandler.FREEFORM_TASKS_INITIAL_SCALE;
        float animationFraction = SpringDragToDesktopTransitionHandler.Companion.getAnimationFraction(this.$draggedTaskBounds, this.$endBounds, rect);
        SurfaceControl.Transaction transaction = this.$transaction;
        TransitionInfo.Change change = this.$change;
        transaction.setAlpha(change.getLeash(), animationFraction);
        transaction.setScale(change.getLeash(), animationFraction, animationFraction);
        transaction.setPosition(change.getLeash(), rect.left, rect.top);
        transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
        transaction.apply();
    }
}
