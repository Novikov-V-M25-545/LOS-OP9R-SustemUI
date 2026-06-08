package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToggleResizeDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    public Animator boundsAnimator;
    public Function0 callback;
    public Rect initialBounds;
    public InteractionJankMonitor interactionJankMonitor;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl onTaskResizeAnimationListener;
    public RectEvaluator rectEvaluator;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = null;

        @Override // java.util.function.Supplier
        public final Object get() {
            return new SurfaceControl.Transaction();
        }
    }

    public static void startTransition$default(ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, WindowContainerTransaction windowContainerTransaction, Rect rect, int i) {
        if ((i & 2) != 0) {
            rect = null;
        }
        toggleResizeDesktopTaskTransitionHandler.transitions.startTransition(1112, windowContainerTransaction, toggleResizeDesktopTaskTransitionHandler);
        toggleResizeDesktopTaskTransitionHandler.initialBounds = rect;
        toggleResizeDesktopTaskTransitionHandler.callback = null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change change;
        ActivityManager.RunningTaskInfo taskInfo;
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
            change2.getClass();
            if ((2 & change2.getFlags()) == 0 && change2.getTaskInfo() != null && ((taskInfo = change2.getTaskInfo()) == null || taskInfo.taskId != -1)) {
                if (change2.getMode() == 6) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.size() != 1) {
            Object[] objArr = {Integer.valueOf(arrayList.size())};
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "ToggleResizeDesktopTaskTransitionHandler", objArr);
            ProtoLog.e(shellProtoLogGroup, "%s: Expected 1 relevant change but found: %d", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
            change = null;
        } else {
            change = (TransitionInfo.Change) CollectionsKt.first((List) arrayList);
        }
        if (change == null) {
            return false;
        }
        SurfaceControl leash = change.getLeash();
        ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
        if (taskInfo2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i = taskInfo2.taskId;
        Rect startAbsBounds = this.initialBounds;
        if (startAbsBounds == null) {
            startAbsBounds = change.getStartAbsBounds();
        }
        Rect endAbsBounds = change.getEndAbsBounds();
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
        Animator animator = this.boundsAnimator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, endAbsBounds).setDuration(300L);
        duration.getClass();
        ToggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1 toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1 = new ToggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1();
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$finishTransaction$inlined = transaction2;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$leash$inlined = leash;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$endBounds$inlined = endAbsBounds;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.this$0 = this;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$taskId$inlined = i;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$finishCallback$inlined = transitionFinishCallback;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$startTransaction$inlined = transaction;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$leash$inlined$1 = leash;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$startBounds$inlined = startAbsBounds;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1.$taskId$inlined$1 = i;
        VarHandle.storeStoreFence();
        duration.addListener(toggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1);
        ToggleResizeDesktopTaskTransitionHandler$startAnimation$1$3 toggleResizeDesktopTaskTransitionHandler$startAnimation$1$3 = new ToggleResizeDesktopTaskTransitionHandler$startAnimation$1$3();
        toggleResizeDesktopTaskTransitionHandler$startAnimation$1$3.$tx = transaction3;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$1$3.$leash = leash;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$1$3.this$0 = this;
        toggleResizeDesktopTaskTransitionHandler$startAnimation$1$3.$taskId = i;
        VarHandle.storeStoreFence();
        duration.addUpdateListener(toggleResizeDesktopTaskTransitionHandler$startAnimation$1$3);
        duration.start();
        this.boundsAnimator = duration;
        return true;
    }
}
