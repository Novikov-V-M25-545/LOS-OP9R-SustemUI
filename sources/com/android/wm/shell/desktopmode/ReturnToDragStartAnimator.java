package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReturnToDragStartAnimator {
    public Animator boundsAnimator;
    public InteractionJankMonitor interactionJankMonitor;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl taskRepositionAnimationListener;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.ReturnToDragStartAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = null;

        @Override // java.util.function.Supplier
        public final Object get() {
            return new SurfaceControl.Transaction();
        }
    }

    public final void start(int i, SurfaceControl surfaceControl, Rect rect, Rect rect2, Function0 function0) {
        if (Intrinsics.areEqual(rect, rect2)) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: reposition animation request with equal start/end bounds=%s, ignoring", new Object[]{"ReturnToDragStartAnimator", rect});
            return;
        }
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        Animator animator = this.boundsAnimator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofObject(new RectEvaluator(), rect, rect2).setDuration(300L);
        duration.getClass();
        ReturnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1 returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1 = new ReturnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1();
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.this$0 = this;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$taskSurface$inlined = surfaceControl;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$taskId$inlined = i;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$doOnEnd$inlined = function0;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$endBounds$inlined = rect2;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$taskSurface$inlined$1 = surfaceControl;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$startBounds$inlined = rect;
        returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1.$taskId$inlined$1 = i;
        VarHandle.storeStoreFence();
        duration.addListener(returnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1);
        ReturnToDragStartAnimator$start$1$3 returnToDragStartAnimator$start$1$3 = new ReturnToDragStartAnimator$start$1$3();
        returnToDragStartAnimator$start$1$3.this$0 = this;
        returnToDragStartAnimator$start$1$3.$taskSurface = surfaceControl;
        returnToDragStartAnimator$start$1$3.$tx = transaction;
        VarHandle.storeStoreFence();
        duration.addUpdateListener(returnToDragStartAnimator$start$1$3);
        duration.start();
        this.boundsAnimator = duration;
    }
}
