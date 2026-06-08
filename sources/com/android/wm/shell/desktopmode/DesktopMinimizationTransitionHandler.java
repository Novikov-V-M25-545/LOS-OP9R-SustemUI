package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemProperties;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.MinimizeAnimator;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopMinimizationTransitionHandler implements Transitions.TransitionHandler {
    public static final Duration TASK_LIMIT_ANIM_START_DELAY = Duration.ofMillis(SystemProperties.getLong("persist.wm.debug.desktop_transitions.minimize.start_delay_ms", 0));
    public ShellExecutor animExecutor;
    public Handler animHandler;
    public DisplayController displayController;
    public ShellExecutor mainExecutor;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler$startAnimation$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ List $animations;

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.$animations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).start();
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (TransitionUtil.isClosingType(transitionInfo.getType()) || transitionInfo.getType() == 1020 || transitionInfo.getType() == 1113) {
            ArrayList arrayList = new ArrayList();
            DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda0 desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0 = new DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda0();
            desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
            desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
            desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            Duration duration = transitionInfo.getType() == 1113 ? TASK_LIMIT_ANIM_START_DELAY : Duration.ZERO;
            List changes = transitionInfo.getChanges();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : changes) {
                TransitionInfo.Change change = (TransitionInfo.Change) obj;
                change.getClass();
                if (change.getMode() == transitionInfo.getType() || ((transitionInfo.getType() == 1020 && change.getMode() == 4) || (transitionInfo.getType() == 1113 && change.getMode() == 4))) {
                    ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                    if ((taskInfo != null && taskInfo.getWindowingMode() == 5) || DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                        arrayList2.add(obj);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
                change2.getClass();
                duration.getClass();
                SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                transaction2.hide(change2.getLeash());
                ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
                Animator animatorCreate = null;
                Context displayContext = taskInfo2 != null ? this.displayController.getDisplayContext(taskInfo2.displayId) : null;
                if (displayContext == null) {
                    ActivityManager.RunningTaskInfo taskInfo3 = change2.getTaskInfo();
                    Integer numValueOf = taskInfo3 != null ? Integer.valueOf(taskInfo3.taskId) : null;
                    ActivityManager.RunningTaskInfo taskInfo4 = change2.getTaskInfo();
                    String str = "displayContext is null for taskId=" + numValueOf + ", displayId=" + (taskInfo4 != null ? Integer.valueOf(taskInfo4.displayId) : null);
                    ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
                    String strConcat = "%s: ".concat(str);
                    SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopMinimizationTransitionHandler", new Object[0]);
                    ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
                } else {
                    animatorCreate = MinimizeAnimator.create(displayContext, change2, transaction3, desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0, InteractionJankMonitor.getInstance(), this.animHandler, duration);
                }
                if (animatorCreate != null) {
                    arrayList3.add(animatorCreate);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList);
            if (!arrayList.isEmpty()) {
                ShellExecutor shellExecutor = this.animExecutor;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$animations = arrayList;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(anonymousClass3);
                return true;
            }
        }
        return false;
    }
}
