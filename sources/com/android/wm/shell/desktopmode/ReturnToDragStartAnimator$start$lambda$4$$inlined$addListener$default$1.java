package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReturnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Function0 $doOnEnd$inlined;
    public /* synthetic */ Rect $endBounds$inlined;
    public /* synthetic */ Rect $startBounds$inlined;
    public /* synthetic */ int $taskId$inlined;
    public /* synthetic */ int $taskId$inlined$1;
    public /* synthetic */ SurfaceControl $taskSurface$inlined;
    public /* synthetic */ SurfaceControl $taskSurface$inlined$1;
    public /* synthetic */ ReturnToDragStartAnimator this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        SurfaceControl surfaceControl = this.$taskSurface$inlined;
        if (!surfaceControl.isValid()) {
            surfaceControl = null;
        }
        if (surfaceControl != null) {
            ReturnToDragStartAnimator.AnonymousClass1 anonymousClass1 = ReturnToDragStartAnimator.AnonymousClass1.INSTANCE;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Rect rect = this.$endBounds$inlined;
            transaction.setPosition(surfaceControl, rect.left, rect.top).show(surfaceControl).apply();
        }
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.taskRepositionAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) exclusionRegionListenerImpl.this$0.mWindowDecorByTaskId.get(this.$taskId$inlined);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.setAnimatingTaskResizeOrReposition(false);
        }
        this.this$0.boundsAnimator = null;
        Function0 function0 = this.$doOnEnd$inlined;
        if (function0 != null) {
            function0.invoke();
        }
        this.this$0.interactionJankMonitor.end(118);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ReturnToDragStartAnimator returnToDragStartAnimator = this.this$0;
        SurfaceControl surfaceControl = this.$taskSurface$inlined$1;
        if (!surfaceControl.isValid()) {
            Animator animator2 = returnToDragStartAnimator.boundsAnimator;
            if (animator2 != null) {
                animator2.cancel();
            }
            surfaceControl = null;
        }
        if (surfaceControl != null) {
            ReturnToDragStartAnimator.AnonymousClass1 anonymousClass1 = ReturnToDragStartAnimator.AnonymousClass1.INSTANCE;
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Rect rect = this.$startBounds$inlined;
            transaction.setPosition(surfaceControl, rect.left, rect.top).show(surfaceControl).apply();
            DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.taskRepositionAnimationListener;
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) (exclusionRegionListenerImpl != null ? exclusionRegionListenerImpl : null).this$0.mWindowDecorByTaskId.get(this.$taskId$inlined$1);
            if (windowDecorationWrapper != null) {
                windowDecorationWrapper.setAnimatingTaskResizeOrReposition(true);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
