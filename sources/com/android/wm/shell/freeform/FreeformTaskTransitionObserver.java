package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FreeformTaskTransitionObserver implements Transitions.TransitionObserver {
    public DesksOrganizer mDesksOrganizer;
    public Optional mDesksTransitionObserver;
    public Optional mDesktopBackNavTransitionObserver;
    public Optional mDesktopImeHandler;
    public Optional mDesktopImmersiveController;
    public Optional mDesktopInOrderTransitionObserver;
    public DesktopModeLoggerTransitionObserver mDesktopModeLoggerTransitionObserver;
    public FocusTransitionObserver mFocusTransitionObserver;
    public Map mPendingHiddenTasks;
    public Optional mTaskChangeListener;
    public IBinder mTransientTransition;
    public Map mTransitionToTaskInfo;
    public Transitions mTransitions;
    public WindowDecorViewModel mWindowDecorViewModel;

    public final void notifyChange(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change, ArrayList arrayList) {
        WindowDecorViewModel windowDecorViewModel = this.mWindowDecorViewModel;
        int mode = change.getMode();
        int i = 2;
        int i2 = 1;
        if (mode == 1) {
            Optional optional = this.mTaskChangeListener;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda6 freeformTaskTransitionObserver$$ExternalSyntheticLambda6 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda6(i);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda6.f$0 = change;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda6);
            windowDecorViewModel.onTaskOpening(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
            this.mPendingHiddenTasks.remove(Integer.valueOf(change.getTaskInfo().taskId));
            return;
        }
        if (mode == 2) {
            arrayList.add(change.getTaskInfo());
            Optional optional2 = this.mTaskChangeListener;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda6 freeformTaskTransitionObserver$$ExternalSyntheticLambda62 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda6(0);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda62.f$0 = change;
            VarHandle.storeStoreFence();
            optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda62);
            windowDecorViewModel.onTaskClosing(change.getTaskInfo(), transaction, transaction2);
            return;
        }
        int i3 = 3;
        if (mode == 3) {
            Optional optional3 = this.mTaskChangeListener;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda6 freeformTaskTransitionObserver$$ExternalSyntheticLambda63 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda6(i3);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda63.f$0 = change;
            VarHandle.storeStoreFence();
            optional3.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda63);
            windowDecorViewModel.onTaskChanging(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
            this.mPendingHiddenTasks.remove(Integer.valueOf(change.getTaskInfo().taskId));
            return;
        }
        int i4 = 4;
        if (mode != 4) {
            if (mode != 6) {
                return;
            }
            Optional optional4 = this.mTaskChangeListener;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda6 freeformTaskTransitionObserver$$ExternalSyntheticLambda64 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda6(i4);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda64.f$0 = change;
            VarHandle.storeStoreFence();
            optional4.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda64);
            windowDecorViewModel.onTaskChanging(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
            this.mPendingHiddenTasks.remove(Integer.valueOf(change.getTaskInfo().taskId));
            return;
        }
        if (transitionInfo.getType() == 1021) {
            this.mTransientTransition = iBinder;
        }
        if (this.mTransientTransition != null) {
            this.mPendingHiddenTasks.put(Integer.valueOf(change.getTaskInfo().taskId), change.getTaskInfo());
        } else {
            Optional optional5 = this.mTaskChangeListener;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda6 freeformTaskTransitionObserver$$ExternalSyntheticLambda65 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda6(i2);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda65.f$0 = change;
            VarHandle.storeStoreFence();
            optional5.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda65);
        }
        windowDecorViewModel.onTaskChanging(change.getTaskInfo(), change.getLeash(), transaction, transaction2);
    }

    public void onInit() {
        this.mTransitions.registerObserver(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        int i = 0;
        if (DesktopExperienceFlags.ENABLE_INORDER_TRANSITION_CALLBACKS_FOR_DESKTOP.isTrue()) {
            Optional optional = this.mDesktopInOrderTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda14 freeformTaskTransitionObserver$$ExternalSyntheticLambda14 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda14(i);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda14.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda14.f$1 = z;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda14);
        } else {
            Optional optional2 = this.mDesksTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda15 freeformTaskTransitionObserver$$ExternalSyntheticLambda15 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda15(i);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda15.f$0 = iBinder;
            VarHandle.storeStoreFence();
            optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda15);
            if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
                Optional optional3 = this.mDesktopImmersiveController;
                FreeformTaskTransitionObserver$$ExternalSyntheticLambda14 freeformTaskTransitionObserver$$ExternalSyntheticLambda142 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda14(1);
                freeformTaskTransitionObserver$$ExternalSyntheticLambda142.f$0 = iBinder;
                freeformTaskTransitionObserver$$ExternalSyntheticLambda142.f$1 = z;
                VarHandle.storeStoreFence();
                optional3.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda142);
            }
            this.mDesktopModeLoggerTransitionObserver.onTransitionFinished(iBinder, z);
        }
        List list = (List) ((HashMap) this.mTransitionToTaskInfo).getOrDefault(iBinder, Collections.EMPTY_LIST);
        this.mTransitionToTaskInfo.remove(iBinder);
        while (i < list.size()) {
            this.mWindowDecorViewModel.destroyWindowDecoration((ActivityManager.RunningTaskInfo) list.get(i));
            i++;
        }
        if (iBinder == this.mTransientTransition) {
            for (ActivityManager.RunningTaskInfo runningTaskInfo : this.mPendingHiddenTasks.values()) {
                Optional optional4 = this.mTaskChangeListener;
                FreeformTaskTransitionObserver$$ExternalSyntheticLambda15 freeformTaskTransitionObserver$$ExternalSyntheticLambda152 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda15(2);
                freeformTaskTransitionObserver$$ExternalSyntheticLambda152.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                optional4.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda152);
            }
            this.mPendingHiddenTasks.clear();
            this.mTransientTransition = null;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        if (DesktopExperienceFlags.ENABLE_INORDER_TRANSITION_CALLBACKS_FOR_DESKTOP.isTrue()) {
            Optional optional = this.mDesktopInOrderTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda11 freeformTaskTransitionObserver$$ExternalSyntheticLambda11 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda11(0);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda11.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda11.f$1 = iBinder2;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda11);
        } else {
            Optional optional2 = this.mDesksTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda11 freeformTaskTransitionObserver$$ExternalSyntheticLambda112 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda11(1);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda112.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda112.f$1 = iBinder2;
            VarHandle.storeStoreFence();
            optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda112);
            if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
                Optional optional3 = this.mDesktopImmersiveController;
                FreeformTaskTransitionObserver$$ExternalSyntheticLambda11 freeformTaskTransitionObserver$$ExternalSyntheticLambda113 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda11(2);
                freeformTaskTransitionObserver$$ExternalSyntheticLambda113.f$0 = iBinder;
                freeformTaskTransitionObserver$$ExternalSyntheticLambda113.f$1 = iBinder2;
                VarHandle.storeStoreFence();
                optional3.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda113);
            }
        }
        List list = (List) this.mTransitionToTaskInfo.get(iBinder);
        if (list == null) {
            return;
        }
        this.mTransitionToTaskInfo.remove(iBinder);
        List list2 = (List) this.mTransitionToTaskInfo.get(iBinder2);
        if (list2 != null) {
            list2.addAll(list);
        } else {
            this.mTransitionToTaskInfo.put(iBinder2, list);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        ActivityManager.RunningTaskInfo taskInfo;
        boolean zContains;
        TransitionInfo transitionInfo2 = transitionInfo;
        SurfaceControl.Transaction transaction3 = transaction;
        SurfaceControl.Transaction transaction4 = transaction2;
        int i = 2;
        int i2 = 0;
        int i3 = 1;
        if (DesktopExperienceFlags.ENABLE_INORDER_TRANSITION_CALLBACKS_FOR_DESKTOP.isTrue()) {
            Optional optional = this.mDesktopInOrderTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda1 freeformTaskTransitionObserver$$ExternalSyntheticLambda1 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda1(i2);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda1.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda1.f$1 = transitionInfo2;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda1.f$2 = transaction3;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda1.f$3 = transaction4;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda1);
        } else {
            Optional optional2 = this.mDesksTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 freeformTaskTransitionObserver$$ExternalSyntheticLambda2 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(i2);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda2.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda2.f$1 = transitionInfo2;
            VarHandle.storeStoreFence();
            optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda2);
            if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
                Optional optional3 = this.mDesktopImmersiveController;
                FreeformTaskTransitionObserver$$ExternalSyntheticLambda1 freeformTaskTransitionObserver$$ExternalSyntheticLambda12 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda1(i3);
                freeformTaskTransitionObserver$$ExternalSyntheticLambda12.f$0 = iBinder;
                freeformTaskTransitionObserver$$ExternalSyntheticLambda12.f$1 = transitionInfo2;
                freeformTaskTransitionObserver$$ExternalSyntheticLambda12.f$2 = transaction3;
                freeformTaskTransitionObserver$$ExternalSyntheticLambda12.f$3 = transaction4;
                VarHandle.storeStoreFence();
                optional3.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda12);
            }
            this.mFocusTransitionObserver.updateFocusState(transitionInfo2);
            Optional optional4 = this.mDesktopImeHandler;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 freeformTaskTransitionObserver$$ExternalSyntheticLambda22 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(i3);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda22.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda22.f$1 = transitionInfo2;
            VarHandle.storeStoreFence();
            optional4.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda22);
            Optional optional5 = this.mDesktopBackNavTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 freeformTaskTransitionObserver$$ExternalSyntheticLambda23 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(i);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda23.f$0 = iBinder;
            freeformTaskTransitionObserver$$ExternalSyntheticLambda23.f$1 = transitionInfo2;
            VarHandle.storeStoreFence();
            optional5.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda23);
            this.mDesktopModeLoggerTransitionObserver.onTransitionReady(iBinder, transitionInfo2, transaction3, transaction4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (TransitionInfo.Change change : transitionInfo2.getChanges()) {
            if ((change.getFlags() & 2) == 0 && !((DesktopExperienceFlags.ENABLE_NO_WINDOW_DECORATION_FOR_DESKS.isTrue() && ((RootTaskDesksOrganizer) this.mDesksOrganizer).isDeskChange(change)) || (taskInfo = change.getTaskInfo()) == null || taskInfo.taskId == -1)) {
                if (change.getParent() != null && transitionInfo2.getChange(change.getParent()).getTaskInfo() != null) {
                    arrayList2.add(change.getParent());
                }
                zContains = arrayList2.contains(change.getContainer());
            } else {
                zContains = true;
            }
            if (!zContains) {
                arrayList3.add(change);
            }
        }
        if (DesktopExperienceFlags.ENABLE_WINDOWING_TASK_STACK_ORDER_BUGFIX.isTrue()) {
            Iterator it = arrayList3.reversed().iterator();
            while (it.hasNext()) {
                notifyChange(iBinder, transitionInfo2, transaction3, transaction4, (TransitionInfo.Change) it.next(), arrayList);
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
            }
        } else {
            int size = arrayList3.size();
            for (int i4 = 0; i4 < size; i4++) {
                notifyChange(iBinder, transitionInfo, transaction, transaction2, (TransitionInfo.Change) arrayList3.get(i4), arrayList);
            }
        }
        this.mTransitionToTaskInfo.put(iBinder, arrayList);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
        if (DesktopExperienceFlags.ENABLE_INORDER_TRANSITION_CALLBACKS_FOR_DESKTOP.isTrue()) {
            Optional optional = this.mDesktopInOrderTransitionObserver;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda15 freeformTaskTransitionObserver$$ExternalSyntheticLambda15 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda15(1);
            freeformTaskTransitionObserver$$ExternalSyntheticLambda15.f$0 = iBinder;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda15);
            return;
        }
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue()) {
            Optional optional2 = this.mDesktopImmersiveController;
            FreeformTaskTransitionObserver$$ExternalSyntheticLambda19 freeformTaskTransitionObserver$$ExternalSyntheticLambda19 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda19();
            VarHandle.storeStoreFence();
            optional2.ifPresent(freeformTaskTransitionObserver$$ExternalSyntheticLambda19);
        }
    }
}
