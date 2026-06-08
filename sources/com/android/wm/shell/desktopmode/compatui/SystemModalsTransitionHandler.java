package com.android.wm.shell.desktopmode.compatui;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.app.animation.Interpolators;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemModalsTransitionHandler implements Transitions.TransitionHandler {
    public ShellExecutor animExecutor;
    public DesktopModeCompatPolicy desktopModeCompatPolicy;
    public DesktopUserRepositories desktopUserRepositories;
    public ShellExecutor mainExecutor;
    public Set showingSystemModalsIds;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    SystemModalsTransitionHandler systemModalsTransitionHandler = (SystemModalsTransitionHandler) this.this$0;
                    systemModalsTransitionHandler.transitions.addHandler(systemModalsTransitionHandler);
                    break;
                case 1:
                    ((Transitions.TransitionFinishCallback) this.this$0).onTransitionFinished(null);
                    break;
                default:
                    ((ValueAnimator) this.this$0).start();
                    break;
            }
        }
    }

    public static void logV$6(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "SystemModalsTransitionHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void animateSystemModal(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, boolean z) {
        float f = z ? 0.0f : 1.0f;
        float f2 = z ? 1.0f : 0.0f;
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        SystemModalsTransitionHandler$createAlphaAnimator$1$1 systemModalsTransitionHandler$createAlphaAnimator$1$1 = new SystemModalsTransitionHandler$createAlphaAnimator$1$1();
        systemModalsTransitionHandler$createAlphaAnimator$1$1.$transaction = transaction3;
        systemModalsTransitionHandler$createAlphaAnimator$1$1.$leash = surfaceControl;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(systemModalsTransitionHandler$createAlphaAnimator$1$1);
        SystemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1 systemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1 = new SystemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1();
        systemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1.this$0 = this;
        systemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1.$finishCallback$inlined = transitionFinishCallback;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(systemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1);
        if (z) {
            transaction2.show(surfaceControl);
        } else {
            transaction2.hide(surfaceControl);
        }
        transaction.setAlpha(surfaceControl, f);
        transaction.apply();
        ShellExecutor shellExecutor = this.animExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(anonymousClass1);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        if (this.desktopUserRepositories.getCurrent().isAnyDeskActive(0)) {
            Object obj = null;
            if (TransitionUtil.isOpeningType(transitionInfo.getType())) {
                Iterator it = transitionInfo.getChanges().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    TransitionInfo.Change change = (TransitionInfo.Change) next;
                    if (TransitionUtil.isOpeningMode(change.getMode()) && (taskInfo2 = change.getTaskInfo()) != null) {
                        ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                        if (!DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo2) && this.desktopModeCompatPolicy.isTopActivityExemptFromDesktopWindowing(taskInfo2)) {
                            obj = next;
                            break;
                        }
                    }
                }
                TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
                if (change2 != null) {
                    ActivityManager.RunningTaskInfo taskInfo3 = change2.getTaskInfo();
                    if (taskInfo3 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    logV$6("Animating system modal launch: taskId=%d", Integer.valueOf(taskInfo3.taskId));
                    this.showingSystemModalsIds.add(Integer.valueOf(taskInfo3.taskId));
                    animateSystemModal(change2.getLeash(), transaction, transaction2, transitionFinishCallback, true);
                    return true;
                }
            } else if (TransitionUtil.isClosingType(transitionInfo.getType())) {
                for (Object obj2 : transitionInfo.getChanges()) {
                    TransitionInfo.Change change3 = (TransitionInfo.Change) obj2;
                    if (TransitionUtil.isClosingMode(change3.getMode()) && (taskInfo = change3.getTaskInfo()) != null) {
                        ComponentName componentName2 = DesktopWallpaperActivity.wallpaperActivityComponent;
                        if ((!DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo) && this.desktopModeCompatPolicy.isTopActivityExemptFromDesktopWindowing(taskInfo)) || this.showingSystemModalsIds.contains(Integer.valueOf(taskInfo.taskId))) {
                            obj = obj2;
                            break;
                        }
                    }
                }
                TransitionInfo.Change change4 = (TransitionInfo.Change) obj;
                if (change4 != null) {
                    ActivityManager.RunningTaskInfo taskInfo4 = change4.getTaskInfo();
                    if (taskInfo4 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    logV$6("Animating system modal close: taskId=%d", Integer.valueOf(taskInfo4.taskId));
                    this.showingSystemModalsIds.remove(Integer.valueOf(taskInfo4.taskId));
                    animateSystemModal(change4.getLeash(), transaction, transaction2, transitionFinishCallback, false);
                    return true;
                }
            }
        }
        return false;
    }
}
