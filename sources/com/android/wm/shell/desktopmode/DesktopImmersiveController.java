package com.android.wm.shell.desktopmode;

import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopImmersiveController implements Transitions.TransitionHandler, Transitions.TransitionObserver {
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl onTaskResizeAnimationListener;
    public List pendingImmersiveTransitions;
    public RectEvaluator rectEvaluator;
    public ShellCommandHandler shellCommandHandler;
    public ShellTaskOrganizer shellTaskOrganizer;
    public DesktopImmersiveController$$ExternalSyntheticLambda0 transactionSupplier;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopImmersiveController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ DesktopImmersiveController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopImmersiveController desktopImmersiveController = this.this$0;
            ShellCommandHandler shellCommandHandler = desktopImmersiveController.shellCommandHandler;
            DesktopImmersiveController$onInit$1 desktopImmersiveController$onInit$1 = new DesktopImmersiveController$onInit$1();
            desktopImmersiveController$onInit$1.$tmp0 = desktopImmersiveController;
            VarHandle.storeStoreFence();
            shellCommandHandler.addDumpCallback(desktopImmersiveController$onInit$1, desktopImmersiveController);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction ENTER;
        public static final Direction EXIT;

        static {
            Direction direction = new Direction("ENTER", 0);
            ENTER = direction;
            Direction direction2 = new Direction("EXIT", 1);
            EXIT = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            EnumEntriesKt.enumEntries(directionArr);
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExitReason {
        public static final /* synthetic */ ExitReason[] $VALUES;
        public static final ExitReason APP_NOT_IMMERSIVE;
        public static final ExitReason CLOSED;
        public static final ExitReason MINIMIZED;
        public static final ExitReason TASK_LAUNCH;
        public static final ExitReason USER_INTERACTION;

        static {
            ExitReason exitReason = new ExitReason("APP_NOT_IMMERSIVE", 0);
            APP_NOT_IMMERSIVE = exitReason;
            ExitReason exitReason2 = new ExitReason("USER_INTERACTION", 1);
            USER_INTERACTION = exitReason2;
            ExitReason exitReason3 = new ExitReason("TASK_LAUNCH", 2);
            TASK_LAUNCH = exitReason3;
            ExitReason exitReason4 = new ExitReason("MINIMIZED", 3);
            MINIMIZED = exitReason4;
            ExitReason exitReason5 = new ExitReason("CLOSED", 4);
            CLOSED = exitReason5;
            ExitReason[] exitReasonArr = {exitReason, exitReason2, exitReason3, exitReason4, exitReason5};
            $VALUES = exitReasonArr;
            EnumEntriesKt.enumEntries(exitReasonArr);
        }

        public static ExitReason valueOf(String str) {
            return (ExitReason) Enum.valueOf(ExitReason.class, str);
        }

        public static ExitReason[] values() {
            return (ExitReason[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ExitResult {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Exit extends ExitResult {
            public final int exitingTask;
            public final Function1 runOnTransitionStart;

            public Exit(int i, Function1 function1) {
                this.exitingTask = i;
                this.runOnTransitionStart = function1;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Exit)) {
                    return false;
                }
                Exit exit = (Exit) obj;
                return this.exitingTask == exit.exitingTask && Intrinsics.areEqual(this.runOnTransitionStart, exit.runOnTransitionStart);
            }

            public final int hashCode() {
                return this.runOnTransitionStart.hashCode() + (Integer.hashCode(this.exitingTask) * 31);
            }

            public final String toString() {
                return "Exit(exitingTask=" + this.exitingTask + ", runOnTransitionStart=" + this.runOnTransitionStart + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class NoExit extends ExitResult {
            public static final NoExit INSTANCE = new NoExit();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NoExit);
            }

            public final int hashCode() {
                return 897436376;
            }

            public final String toString() {
                return "NoExit";
            }
        }

        public final Exit asExit() {
            if (this instanceof Exit) {
                return (Exit) this;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PendingTransition {
        public boolean animate;
        public Direction direction;
        public int displayId;
        public int taskId;
        public IBinder transition;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingTransition)) {
                return false;
            }
            PendingTransition pendingTransition = (PendingTransition) obj;
            return this.taskId == pendingTransition.taskId && this.displayId == pendingTransition.displayId && this.direction == pendingTransition.direction && Intrinsics.areEqual(this.transition, pendingTransition.transition) && this.animate == pendingTransition.animate;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.animate) + ((this.transition.hashCode() + ((this.direction.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.taskId) * 31, 31)) * 31)) * 31);
        }

        public final String toString() {
            int i = this.taskId;
            int i2 = this.displayId;
            Direction direction = this.direction;
            IBinder iBinder = this.transition;
            boolean z = this.animate;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "PendingTransition(taskId=", ", displayId=", ", direction=");
            sbM.append(direction);
            sbM.append(", transition=");
            sbM.append(iBinder);
            sbM.append(", animate=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionState {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TransitionState);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "TransitionState(transition=null, displayId=0, taskId=0, direction=null)";
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopImmersiveController$startAnimation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Transitions.TransitionFinishCallback {
        public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;
        public /* synthetic */ PendingTransition $immersiveTransition;
        public /* synthetic */ DesktopImmersiveController this$0;

        @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
        public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
            this.$finishCallback.onTransitionFinished(null);
            this.this$0.pendingImmersiveTransitions.remove(this.$immersiveTransition);
        }
    }

    public static void logD$3(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopImmersive", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logV$3(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopImmersive", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void addPendingImmersiveTransition(int i, int i2, Direction direction, IBinder iBinder, boolean z) {
        List list = this.pendingImmersiveTransitions;
        PendingTransition pendingTransition = new PendingTransition();
        pendingTransition.taskId = i;
        pendingTransition.displayId = i2;
        pendingTransition.direction = direction;
        pendingTransition.transition = iBinder;
        pendingTransition.animate = z;
        VarHandle.storeStoreFence();
        list.add(pendingTransition);
    }

    public final void animateResizeChange(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        taskInfo.getClass();
        int i = taskInfo.taskId;
        SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        logD$3("Animating resize change for task#%d from %s to %s", Integer.valueOf(i), startAbsBounds, endAbsBounds);
        transaction.setPosition(leash, startAbsBounds.left, startAbsBounds.top).setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height()).show(leash);
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl != null) {
            exclusionRegionListenerImpl.onAnimationStart(i, transaction, startAbsBounds);
        } else {
            transaction.apply();
        }
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, endAbsBounds);
        valueAnimatorOfObject.setDuration(336L);
        valueAnimatorOfObject.setInterpolator(new DecelerateInterpolator());
        DesktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1 desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1 = new DesktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1();
        desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1.$finishTransaction$inlined = transaction2;
        desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1.$leash$inlined = leash;
        desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1.$endBounds$inlined = endAbsBounds;
        desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1.this$0 = this;
        desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1.$taskId$inlined = i;
        desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1.$finishCallback$inlined = transitionFinishCallback;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addListener(desktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1);
        DesktopImmersiveController$animateResizeChange$1$2 desktopImmersiveController$animateResizeChange$1$2 = new DesktopImmersiveController$animateResizeChange$1$2();
        desktopImmersiveController$animateResizeChange$1$2.$updateTransaction = transaction3;
        desktopImmersiveController$animateResizeChange$1$2.$leash = leash;
        desktopImmersiveController$animateResizeChange$1$2.this$0 = this;
        desktopImmersiveController$animateResizeChange$1$2.$taskId = i;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(desktopImmersiveController$animateResizeChange$1$2);
        valueAnimatorOfObject.start();
    }

    public final ExitResult exitImmersiveIfApplicable(WindowContainerTransaction windowContainerTransaction, int i, Integer num) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ExitReason exitReason = ExitReason.TASK_LAUNCH;
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            Desk activeDesk = this.desktopUserRepositories.getCurrent().desktopData.getActiveDesk(i);
            Integer num2 = activeDesk != null ? activeDesk.fullImmersiveTaskId : null;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                if ((num == null || iIntValue != num.intValue()) && (runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue)) != null) {
                    logV$3("Appending immersive exit for task: %d in display: %d for reason: %s", num2, Integer.valueOf(i), exitReason);
                    windowContainerTransaction.setBounds(runningTaskInfo.token, getExitDestinationBounds(runningTaskInfo));
                    DesktopImmersiveController$$ExternalSyntheticLambda2 desktopImmersiveController$$ExternalSyntheticLambda2 = new DesktopImmersiveController$$ExternalSyntheticLambda2();
                    desktopImmersiveController$$ExternalSyntheticLambda2.f$0 = this;
                    desktopImmersiveController$$ExternalSyntheticLambda2.f$1 = iIntValue;
                    desktopImmersiveController$$ExternalSyntheticLambda2.f$2 = i;
                    VarHandle.storeStoreFence();
                    return new ExitResult.Exit(iIntValue, desktopImmersiveController$$ExternalSyntheticLambda2);
                }
            }
        }
        return ExitResult.NoExit.INSTANCE;
    }

    public final Rect getExitDestinationBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(runningTaskInfo.displayId);
        if (displayLayout != null) {
            if (!DesktopModeFlags.ENABLE_RESTORE_TO_PREVIOUS_SIZE_FROM_DESKTOP_IMMERSIVE.isTrue()) {
                return DesktopModeUtils.calculateMaximizeBounds(runningTaskInfo, displayLayout);
            }
            Rect rect = (Rect) this.desktopUserRepositories.getCurrent().boundsBeforeFullImmersiveByTaskId.removeReturnOld(runningTaskInfo.taskId);
            return rect == null ? DesktopModeFlags.ENABLE_WINDOWING_DYNAMIC_INITIAL_BOUNDS.isTrue() ? DesktopModeUtils.calculateInitialBounds$default(displayLayout, runningTaskInfo, 0.0f, 0, null, 28) : DesktopModeUtils.calculateDefaultDesktopTaskBounds(displayLayout) : rect;
        }
        throw new IllegalStateException(("Expected non-null display layout for displayId: " + runningTaskInfo.displayId).toString());
    }

    public final PendingTransition getImmersiveTransition(IBinder iBinder) {
        Object next;
        Iterator it = this.pendingImmersiveTransitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PendingTransition) next).transition, iBinder)) {
                break;
            }
        }
        return (PendingTransition) next;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean isImmersiveChange(IBinder iBinder, TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo;
        List<PendingTransition> list = this.pendingImmersiveTransitions;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (PendingTransition pendingTransition : list) {
            if (Intrinsics.areEqual(pendingTransition.transition, iBinder) && (taskInfo = change.getTaskInfo()) != null && pendingTransition.taskId == taskInfo.taskId) {
                return true;
            }
        }
        return false;
    }

    public final void moveTaskToNonImmersive(ActivityManager.RunningTaskInfo runningTaskInfo, ExitReason exitReason) {
        if (!runningTaskInfo.isFreeform()) {
            throw new IllegalStateException("Task must already be in freeform");
        }
        if (!this.pendingImmersiveTransitions.isEmpty()) {
            logV$3("Cannot start exit because transition(s) already in progress: %s", this.pendingImmersiveTransitions);
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(runningTaskInfo.token, getExitDestinationBounds(runningTaskInfo));
        logV$3("Moving task %d out of immersive mode, reason: %s", Integer.valueOf(runningTaskInfo.taskId), exitReason);
        IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransaction, this);
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.displayId;
        Direction direction = Direction.EXIT;
        iBinderStartTransition.getClass();
        addPendingImmersiveTransition(i, i2, direction, iBinderStartTransition, true);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        PendingTransition immersiveTransition = getImmersiveTransition(iBinder);
        if (immersiveTransition != null) {
            logV$3("Pending exit transition %s for task#%s finished", iBinder, immersiveTransition);
            this.pendingImmersiveTransitions.remove(immersiveTransition);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        Object next;
        Iterator it = this.pendingImmersiveTransitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((PendingTransition) next).transition, iBinder)) {
                    break;
                }
            }
        }
        PendingTransition pendingTransition = (PendingTransition) next;
        if (pendingTransition != null) {
            logV$3("Pending transition %s for task#%s merged into %s", iBinder, Integer.valueOf(pendingTransition.taskId), iBinder2);
            pendingTransition.transition = iBinder2;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Object next;
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        DesktopRepository.MultiDesktopData multiDesktopData = current.desktopData;
        PendingTransition immersiveTransition = getImmersiveTransition(iBinder);
        if (immersiveTransition != null) {
            Direction direction = immersiveTransition.direction;
            int i = immersiveTransition.taskId;
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
                if (taskInfo != null && taskInfo.taskId == i) {
                    break;
                }
            }
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            if (change == null) {
                logV$3("Transition for task#%d in %s direction missing immersive change.", Integer.valueOf(i), direction);
                return;
            }
            logV$3("Immersive transition for task#%d in %s direction verified", Integer.valueOf(i), direction);
            int i2 = immersiveTransition.displayId;
            boolean z = direction == Direction.ENTER;
            Desk activeDesk = multiDesktopData.getActiveDesk(i2);
            if (activeDesk != null) {
                current.setTaskInFullImmersiveStateInDesk(activeDesk.deskId, i, z);
            }
            if (DesktopModeFlags.ENABLE_RESTORE_TO_PREVIOUS_SIZE_FROM_DESKTOP_IMMERSIVE.isTrue()) {
                int iOrdinal = direction.ordinal();
                if (iOrdinal == 0) {
                    current.boundsBeforeFullImmersiveByTaskId.set(i, new Rect(change.getStartAbsBounds()));
                } else {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            if (((TransitionInfo.Change) obj).getTaskInfo() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ActivityManager.RunningTaskInfo taskInfo2 = ((TransitionInfo.Change) obj2).getTaskInfo();
            taskInfo2.getClass();
            if (current.isTaskInFullImmersiveState(taskInfo2.taskId)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj3;
            if (change2.getStartRotation() != change2.getEndRotation()) {
                arrayList3.add(obj3);
            }
        }
        int size3 = arrayList3.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList3.get(i5);
            i5++;
            TransitionInfo.Change change3 = (TransitionInfo.Change) obj4;
            ActivityManager.RunningTaskInfo taskInfo3 = change3.getTaskInfo();
            taskInfo3.getClass();
            logV$3("Detected immersive exit due to rotation for task#%d", Integer.valueOf(taskInfo3.taskId));
            ActivityManager.RunningTaskInfo taskInfo4 = change3.getTaskInfo();
            taskInfo4.getClass();
            int i6 = taskInfo4.displayId;
            ActivityManager.RunningTaskInfo taskInfo5 = change3.getTaskInfo();
            taskInfo5.getClass();
            int i7 = taskInfo5.taskId;
            Desk activeDesk2 = multiDesktopData.getActiveDesk(i6);
            if (activeDesk2 != null) {
                current.setTaskInFullImmersiveStateInDesk(activeDesk2.deskId, i7, false);
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        PendingTransition immersiveTransition = getImmersiveTransition(iBinder);
        if (immersiveTransition == null || !immersiveTransition.animate) {
            return false;
        }
        logD$3("startAnimation transition=%s", iBinder);
        int i = immersiveTransition.taskId;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$finishCallback = transitionFinishCallback;
        anonymousClass1.this$0 = this;
        anonymousClass1.$immersiveTransition = immersiveTransition;
        VarHandle.storeStoreFence();
        logD$3("animateResize for task#%d", Integer.valueOf(i));
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (taskInfo != null && taskInfo.taskId == i) {
                break;
            }
        }
        TransitionInfo.Change change = (TransitionInfo.Change) next;
        if (change != null) {
            animateResizeChange(change, transaction, transaction2, anonymousClass1);
            return true;
        }
        logD$3("Did not find change for task#%d to animate", Integer.valueOf(i));
        transaction.apply();
        anonymousClass1.onTransitionFinished(null);
        return true;
    }

    public final ExitResult exitImmersiveIfApplicable(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, ExitReason exitReason) {
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue() && this.desktopUserRepositories.getCurrent().isTaskInFullImmersiveState(runningTaskInfo.taskId)) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, getExitDestinationBounds(runningTaskInfo));
            logV$3("Appending immersive exit for task: %d for reason: %s", Integer.valueOf(runningTaskInfo.taskId), exitReason);
            int i = runningTaskInfo.taskId;
            DesktopImmersiveController$$ExternalSyntheticLambda1 desktopImmersiveController$$ExternalSyntheticLambda1 = new DesktopImmersiveController$$ExternalSyntheticLambda1();
            desktopImmersiveController$$ExternalSyntheticLambda1.f$0 = this;
            desktopImmersiveController$$ExternalSyntheticLambda1.f$1 = runningTaskInfo;
            VarHandle.storeStoreFence();
            return new ExitResult.Exit(i, desktopImmersiveController$$ExternalSyntheticLambda1);
        }
        return ExitResult.NoExit.INSTANCE;
    }

    public static /* synthetic */ void getPendingImmersiveTransitions$annotations() {
    }
}
