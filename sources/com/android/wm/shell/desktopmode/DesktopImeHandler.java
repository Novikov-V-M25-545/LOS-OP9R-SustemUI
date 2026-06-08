package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.view.animation.PathInterpolator;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.WindowAnimator;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopImeHandler implements DisplayImeController.ImePositionProcessor, Transitions.TransitionHandler {
    public static final WindowAnimator.BoundsAnimationParams boundsChangeAnimatorDef = new WindowAnimator.BoundsAnimationParams(275, new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f), null, 94);
    public ShellExecutor animExecutor;
    public Context context;
    public Optional desktopModeWindowDecorViewModel;
    public DisplayController displayController;
    public DisplayImeController displayImeController;
    public FocusTransitionObserver focusTransitionObserver;
    public IBinder imeTriggeredTransition;
    public boolean isCaptionPressed;
    public ShellExecutor mainExecutor;
    public ShellTaskOrganizer shellTaskOrganizer;
    public Map taskToImeTarget;
    public Transitions transitions;
    public DesktopUserRepositories userRepositories;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopImeHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $tmp0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    DesktopImeHandler desktopImeHandler = (DesktopImeHandler) this.$tmp0;
                    desktopImeHandler.getClass();
                    if (DesktopExperienceFlags.ENABLE_DESKTOP_IME_BUGFIX.isTrue()) {
                        desktopImeHandler.displayImeController.addPositionProcessor(desktopImeHandler);
                        Optional optional = desktopImeHandler.desktopModeWindowDecorViewModel;
                        DesktopImeHandler$onInit$1 desktopImeHandler$onInit$1 = new DesktopImeHandler$onInit$1();
                        desktopImeHandler$onInit$1.this$0 = desktopImeHandler;
                        VarHandle.storeStoreFence();
                        optional.ifPresent(desktopImeHandler$onInit$1);
                    }
                    break;
                default:
                    Iterator it = ((List) this.$tmp0).iterator();
                    while (it.hasNext()) {
                        ((Animator) it.next()).start();
                    }
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ImeTarget {
        public Rect newBounds;
        public Rect previousBounds;
        public ActivityManager.RunningTaskInfo topTask;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImeTarget)) {
                return false;
            }
            ImeTarget imeTarget = (ImeTarget) obj;
            return Intrinsics.areEqual(this.topTask, imeTarget.topTask) && Intrinsics.areEqual(this.previousBounds, imeTarget.previousBounds) && Intrinsics.areEqual(this.newBounds, imeTarget.newBounds);
        }

        public final int hashCode() {
            int iHashCode = this.topTask.hashCode() * 31;
            Rect rect = this.previousBounds;
            int iHashCode2 = (iHashCode + (rect == null ? 0 : rect.hashCode())) * 31;
            Rect rect2 = this.newBounds;
            return iHashCode2 + (rect2 != null ? rect2.hashCode() : 0);
        }

        public final String toString() {
            return "ImeTarget(topTask=" + this.topTask + ", previousBounds=" + this.previousBounds + ", newBounds=" + this.newBounds + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopImeHandler$onImeStartPositioning$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08541 implements BiConsumer {
        public /* synthetic */ WindowContainerTransaction $wct;
        public /* synthetic */ DesktopImeHandler this$0;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            ImeTarget imeTarget = (ImeTarget) obj2;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.this$0.shellTaskOrganizer.getRunningTaskInfo(num.intValue());
            if (runningTaskInfo != null && Intrinsics.areEqual(runningTaskInfo.configuration.windowConfiguration.getBounds(), imeTarget.newBounds)) {
                Rect rect = imeTarget.previousBounds;
                DesktopImeHandler.logD$6("Restoring task %d due to IME", num);
                this.$wct.setBounds(imeTarget.topTask.token, rect);
            }
        }
    }

    public static void logD$6(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopImeHandler", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
    public final int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2) {
        Object obj;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        WindowConfiguration windowConfiguration;
        Rect bounds;
        Transitions transitions = this.transitions;
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        if (desktopUserRepositories.getCurrent().isAnyDeskActive(i) && !z2) {
            if (!z) {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                Map map = this.taskToImeTarget;
                C08541 c08541 = new C08541();
                c08541.this$0 = this;
                c08541.$wct = windowContainerTransaction;
                VarHandle.storeStoreFence();
                map.forEach(c08541);
                if (!windowContainerTransaction.isEmpty()) {
                    transitions.startTransition(6, windowContainerTransaction, this);
                }
                this.taskToImeTarget.clear();
            } else {
                if (this.isCaptionPressed) {
                    logD$6("Caption is pressed, do not move task with IME", new Object[0]);
                    return 0;
                }
                ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
                if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
                    runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(this.focusTransitionObserver.getGloballyFocusedTaskId());
                } else {
                    ArrayList runningTasks = shellTaskOrganizer.getRunningTasks(i);
                    int size = runningTasks.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            obj = null;
                            break;
                        }
                        obj = runningTasks.get(i4);
                        i4++;
                        if (((ActivityManager.RunningTaskInfo) obj).isFocused) {
                            break;
                        }
                    }
                    runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                }
                if (runningTaskInfo != null && desktopUserRepositories.getCurrent().isActiveTask(runningTaskInfo.taskId) && (windowConfiguration = runningTaskInfo.configuration.windowConfiguration) != null && (bounds = windowConfiguration.getBounds()) != null && this.taskToImeTarget.get(Integer.valueOf(runningTaskInfo.taskId)) == null) {
                    Rect rect = new Rect(bounds);
                    ImeTarget imeTarget = new ImeTarget();
                    imeTarget.topTask = runningTaskInfo;
                    imeTarget.previousBounds = rect;
                    imeTarget.newBounds = null;
                    this.taskToImeTarget.put(Integer.valueOf(runningTaskInfo.taskId), imeTarget);
                    int iHeight = bounds.height();
                    Rect rect2 = new Rect();
                    DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
                    if (displayLayout == null) {
                        throw new IllegalStateException("Expected non-null display layout for displayId");
                    }
                    displayLayout.getStableBounds(rect2);
                    if (bounds.bottom > i3) {
                        int i5 = rect2.top;
                        if (i3 - i5 > iHeight) {
                            i5 = i3 - iHeight;
                        } else {
                            i3 = i5 + iHeight;
                        }
                        Rect rect3 = new Rect(bounds.left, i5, bounds.right, i3);
                        logD$6("Moving task %d due to IME", Integer.valueOf(runningTaskInfo.taskId));
                        this.imeTriggeredTransition = transitions.startTransition(6, new WindowContainerTransaction().setBounds(runningTaskInfo.token, rect3), this);
                        ImeTarget imeTarget2 = (ImeTarget) this.taskToImeTarget.get(Integer.valueOf(runningTaskInfo.taskId));
                        if (imeTarget2 != null) {
                            imeTarget2.newBounds = rect3;
                            return 0;
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo) {
        if (Intrinsics.areEqual(iBinder, this.imeTriggeredTransition) || this.taskToImeTarget.isEmpty()) {
            return;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            Map map = this.taskToImeTarget;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (map.get(taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null) != null) {
                Map map2 = this.taskToImeTarget;
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                TypeIntrinsics.asMutableMap(map2).remove(taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null);
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i;
        ActivityManager.RunningTaskInfo taskInfo;
        transaction.apply();
        ArrayList arrayList = new ArrayList();
        DesktopImeHandler$$ExternalSyntheticLambda0 desktopImeHandler$$ExternalSyntheticLambda0 = new DesktopImeHandler$$ExternalSyntheticLambda0();
        desktopImeHandler$$ExternalSyntheticLambda0.f$0 = this;
        desktopImeHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
        desktopImeHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        List changes = transitionInfo.getChanges();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = changes.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            change.getClass();
            if (change.getMode() == 6 && (taskInfo = change.getTaskInfo()) != null) {
                if (this.userRepositories.getCurrent().isActiveTask(taskInfo.taskId)) {
                    arrayList2.add(next);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
            change2.getClass();
            SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
            transaction2.show(change2.getLeash());
            ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
            AnimatorSet animatorSet = null;
            if ((taskInfo2 != null ? this.displayController.getDisplayContext(taskInfo2.displayId) : null) != null) {
                ValueAnimator valueAnimatorCreateBoundsAnimator = WindowAnimator.createBoundsAnimator(this.context.getResources().getDisplayMetrics(), boundsChangeAnimatorDef, change2, transaction3);
                DesktopImeHandler$createAnimation$listener$1 desktopImeHandler$createAnimation$listener$1 = new DesktopImeHandler$createAnimation$listener$1();
                desktopImeHandler$createAnimation$listener$1.$onAnimFinish = desktopImeHandler$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                animatorSet = new AnimatorSet();
                animatorSet.play(valueAnimatorCreateBoundsAnimator);
                animatorSet.addListener(desktopImeHandler$createAnimation$listener$1);
            }
            if (animatorSet != null) {
                arrayList3.add(animatorSet);
            }
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList);
        if (arrayList.isEmpty()) {
            return false;
        }
        ShellExecutor shellExecutor = this.animExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$tmp0 = arrayList;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(anonymousClass1);
        return true;
    }
}
