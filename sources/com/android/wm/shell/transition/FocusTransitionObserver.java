package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArraySet;
import android.util.Slog;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.IFocusTransitionListener$Stub$Proxy;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FocusTransitionObserver {
    public int mFocusedDisplayId;
    public SparseArray mFocusedTaskOnDisplay;
    public Map mLocalListeners;
    public IFocusTransitionListener$Stub$Proxy mRemoteListener;
    public ShellCommandHandler mShellCommandHandler;
    public ArraySet mTmpTasksToBeNotified;

    public final int getGloballyFocusedDisplayId() {
        int i;
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue() || (i = this.mFocusedDisplayId) == -1) {
            return -1;
        }
        return i;
    }

    public final int getGloballyFocusedTaskId() {
        int i;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue() || (i = this.mFocusedDisplayId) == -1 || (runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mFocusedTaskOnDisplay.get(i)) == null) {
            return -1;
        }
        return runningTaskInfo.taskId;
    }

    public final boolean hasGlobalFocus(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return !DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue() ? runningTaskInfo.isFocused : runningTaskInfo.displayId == this.mFocusedDisplayId && isFocusedOnDisplay(runningTaskInfo);
    }

    public final boolean isFocusedOnDisplay(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
            return runningTaskInfo.isFocused;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) this.mFocusedTaskOnDisplay.get(runningTaskInfo.displayId);
        return runningTaskInfo2 != null && runningTaskInfo2.taskId == runningTaskInfo.taskId;
    }

    public final void notifyFocusedDisplayChangedToRemote() {
        IFocusTransitionListener$Stub$Proxy iFocusTransitionListener$Stub$Proxy = this.mRemoteListener;
        if (iFocusTransitionListener$Stub$Proxy != null) {
            try {
                int i = this.mFocusedDisplayId;
                Parcel parcelObtain = Parcel.obtain(iFocusTransitionListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.wm.shell.shared.IFocusTransitionListener");
                    parcelObtain.writeInt(i);
                    iFocusTransitionListener$Stub$Proxy.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e) {
                Slog.w("FocusTransitionObserver", "Failed call notifyFocusedDisplayChangedToRemote", e);
            }
        }
    }

    public final void setLocalFocusTransitionListener(FocusTransitionListener focusTransitionListener, Executor executor) {
        if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
            this.mLocalListeners.put(focusTransitionListener, executor);
            FocusTransitionObserver$$ExternalSyntheticLambda2 focusTransitionObserver$$ExternalSyntheticLambda2 = new FocusTransitionObserver$$ExternalSyntheticLambda2(0);
            focusTransitionObserver$$ExternalSyntheticLambda2.f$0 = this;
            focusTransitionObserver$$ExternalSyntheticLambda2.f$1 = focusTransitionListener;
            VarHandle.storeStoreFence();
            executor.execute(focusTransitionObserver$$ExternalSyntheticLambda2);
        }
    }

    public final void updateFocusState(TransitionInfo transitionInfo) {
        boolean z;
        if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
            SparseArray sparseArrayClone = this.mFocusedTaskOnDisplay.clone();
            ArrayList arrayList = new ArrayList();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo == null) {
                    z = false;
                } else {
                    boolean z2 = sparseBooleanArray.get(taskInfo.taskId);
                    if (taskInfo.hasParentTask()) {
                        sparseBooleanArray.put(taskInfo.parentTaskId, true);
                    }
                    z = true ^ z2;
                }
                if (z) {
                    arrayList.add(Integer.valueOf(change.getTaskInfo().taskId));
                }
            }
            List changes = transitionInfo.getChanges();
            for (int size = changes.size() - 1; size >= 0; size--) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) changes.get(size);
                ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
                if (!DesktopExperienceFlags.EXCLUDE_DESK_ROOTS_FROM_DESKTOP_TASKS.isTrue() ? taskInfo2 != null : !(taskInfo2 == null || !arrayList.contains(Integer.valueOf(taskInfo2.taskId)))) {
                    if (change2.hasFlags(1048576) || change2.getMode() == 1) {
                        int i2 = taskInfo2.displayId;
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mFocusedTaskOnDisplay.get(i2);
                        if (runningTaskInfo != null) {
                            this.mTmpTasksToBeNotified.add(runningTaskInfo);
                        }
                        this.mTmpTasksToBeNotified.add(taskInfo2);
                        this.mFocusedTaskOnDisplay.put(i2, taskInfo2);
                    } else {
                        boolean z3 = (change2.getStartDisplayId() == -1 || change2.getEndDisplayId() == -1 || change2.getStartDisplayId() == change2.getEndDisplayId()) ? false : true;
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) sparseArrayClone.get(change2.getStartDisplayId());
                        boolean z4 = runningTaskInfo2 != null && taskInfo2.taskId == runningTaskInfo2.taskId;
                        if (change2.getMode() == 6 && z3 && z4) {
                            int endDisplayId = change2.getEndDisplayId();
                            ActivityManager.RunningTaskInfo runningTaskInfo3 = (ActivityManager.RunningTaskInfo) this.mFocusedTaskOnDisplay.get(endDisplayId);
                            if (runningTaskInfo3 != null) {
                                this.mTmpTasksToBeNotified.add(runningTaskInfo3);
                            }
                            this.mTmpTasksToBeNotified.add(taskInfo2);
                            this.mFocusedTaskOnDisplay.put(endDisplayId, taskInfo2);
                        }
                    }
                }
                if (change2.hasFlags(32) && change2.hasFlags(1048576) && this.mFocusedDisplayId != change2.getEndDisplayId()) {
                    int endDisplayId2 = change2.getEndDisplayId();
                    ActivityManager.RunningTaskInfo runningTaskInfo4 = (ActivityManager.RunningTaskInfo) this.mFocusedTaskOnDisplay.get(this.mFocusedDisplayId);
                    if (runningTaskInfo4 != null) {
                        this.mTmpTasksToBeNotified.add(runningTaskInfo4);
                    }
                    this.mFocusedDisplayId = endDisplayId2;
                    notifyFocusedDisplayChangedToRemote();
                    Map map = this.mLocalListeners;
                    FocusTransitionObserver$$ExternalSyntheticLambda1 focusTransitionObserver$$ExternalSyntheticLambda1 = new FocusTransitionObserver$$ExternalSyntheticLambda1(1);
                    focusTransitionObserver$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((HashMap) map).forEach(focusTransitionObserver$$ExternalSyntheticLambda1);
                    ActivityManager.RunningTaskInfo runningTaskInfo5 = (ActivityManager.RunningTaskInfo) this.mFocusedTaskOnDisplay.get(this.mFocusedDisplayId);
                    if (runningTaskInfo5 != null) {
                        this.mTmpTasksToBeNotified.add(runningTaskInfo5);
                    }
                }
            }
            ArraySet arraySet = this.mTmpTasksToBeNotified;
            FocusTransitionObserver$$ExternalSyntheticLambda3 focusTransitionObserver$$ExternalSyntheticLambda3 = new FocusTransitionObserver$$ExternalSyntheticLambda3();
            focusTransitionObserver$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            arraySet.forEach(focusTransitionObserver$$ExternalSyntheticLambda3);
            this.mTmpTasksToBeNotified.clear();
        }
    }
}
