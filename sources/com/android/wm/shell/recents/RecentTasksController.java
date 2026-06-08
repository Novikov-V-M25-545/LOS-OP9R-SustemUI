package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IApplicationThread;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;
import android.util.SparseIntArray;
import android.window.DesktopModeFlags;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.wmshell.WMShell$$ExternalSyntheticLambda2;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.GroupedTaskInfo;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.UserChangeListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentTasksController implements TaskStackListenerCallback, RemoteCallable, DesktopRepository.ActiveTasksListener, UserChangeListener, DesktopRepository.DeskChangeListener {
    public ActivityTaskManager mActivityTaskManager;
    public Context mContext;
    public DesktopState mDesktopState;
    public Optional mDesktopUserRepositories;
    public RecentTasksImpl mImpl;
    public IRecentTasksListener mListener;
    public ShellExecutor mMainExecutor;
    public boolean mPcFeatureEnabled;
    public RecentsShellCommandHandler mRecentsShellCommandHandler;
    public ShellCommandHandler mShellCommandHandler;
    public ShellController mShellController;
    public SparseIntArray mSplitTasks;
    public Map mTaskSplitBoundsMap;
    public TaskStackListenerImpl mTaskStackListener;
    public TaskStackTransitionObserver mTaskStackTransitionObserver;
    public Map mTmpDesks;
    public Map mTmpRemaining;
    public RecentsTransitionHandler mTransitionHandler;
    public int mUserId;
    public List mVisibleTasks;
    public Map mVisibleTasksMap;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Desk {
        public int mDeskId;
        public ArrayList mDeskTasks;
        public int mDisplayId;
        public Set mMinimizedDeskTasks;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RecentTasksImpl implements RecentTasks {
        public /* synthetic */ RecentTasksController this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.recents.RecentTasksController$RecentTasksImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements RecentsTransitionStateListener {
            public /* synthetic */ Executor val$executor;
            public /* synthetic */ WMShell$$ExternalSyntheticLambda2 val$listener;

            @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
            public final void onTransitionStateChanged(int i) {
                Executor executor = this.val$executor;
                WMShell$$ExternalSyntheticLambda2 wMShell$$ExternalSyntheticLambda2 = this.val$listener;
                RecentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0 recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0 = new RecentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0();
                recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0.f$0 = wMShell$$ExternalSyntheticLambda2;
                recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                executor.execute(recentTasksController$RecentTasksImpl$1$$ExternalSyntheticLambda0);
            }
        }
    }

    public static boolean excludeTaskFromGeneratedList(TaskInfo taskInfo) {
        if (taskInfo.getWindowingMode() == 2) {
            return true;
        }
        ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
        return DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo);
    }

    public final ActivityManager.RecentTaskInfo findTaskInBackground(int i) {
        List recentTasks = this.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser());
        for (int i2 = 0; i2 < recentTasks.size(); i2++) {
            ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) recentTasks.get(i2);
            if (!recentTaskInfo.isVisible && i == recentTaskInfo.taskId) {
                return recentTaskInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList generateList(java.util.List r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.recents.RecentTasksController.generateList(java.util.List, java.lang.String):java.util.ArrayList");
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    public final Desk getOrCreateDesk(int i) {
        Desk desk = (Desk) this.mTmpDesks.get(Integer.valueOf(i));
        if (desk != null) {
            return desk;
        }
        int displayForDesk = i != -1 ? ((DesktopUserRepositories) this.mDesktopUserRepositories.get()).getCurrent().desktopData.getDisplayForDesk(i) : -1;
        Desk desk2 = new Desk();
        desk2.mDeskTasks = new ArrayList();
        desk2.mMinimizedDeskTasks = new HashSet();
        desk2.mDeskId = i;
        desk2.mDisplayId = displayForDesk;
        VarHandle.storeStoreFence();
        this.mTmpDesks.put(Integer.valueOf(i), desk2);
        return desk2;
    }

    public ArrayList getRecentTasks(int i, int i2, int i3) {
        return generateList(this.mActivityTaskManager.getRecentTasks(i, i2, i3), "getRecentTasks");
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public final ActivityManager.RunningTaskInfo getTopRunningTask(WindowContainerToken windowContainerToken) {
        List tasks = this.mActivityTaskManager.getTasks(2, false);
        for (int i = 0; i < tasks.size(); i++) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) tasks.get(i);
            if (!runningTaskInfo.token.equals(windowContainerToken)) {
                return runningTaskInfo;
            }
        }
        return null;
    }

    public boolean hasRecentTasksListener() {
        return this.mListener != null;
    }

    public void notifyRecentTasksChanged() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_RECENT_TASKS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_RECENT_TASKS, -1654962621925607965L, 0, null);
        }
        IRecentTasksListener iRecentTasksListener = this.mListener;
        if (iRecentTasksListener == null) {
            return;
        }
        try {
            iRecentTasksListener.onRecentTasksChanged();
        } catch (RemoteException e) {
            Slog.w("RecentTasksController", "Failed call notifyRecentTasksChanged", e);
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.ActiveTasksListener
    public final void onActiveTasksChanged(int i) {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onDeskAdded(int i, int i2) {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onDeskRemoved(int i, int i2) {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onRecentTaskListUpdated() {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onRecentTaskRemovedForAddTask(int i) {
        Optional optional = this.mDesktopUserRepositories;
        RecentTasksController$$ExternalSyntheticLambda0 recentTasksController$$ExternalSyntheticLambda0 = new RecentTasksController$$ExternalSyntheticLambda0();
        recentTasksController$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        optional.ifPresent(recentTasksController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onTaskStackChanged() {
        notifyRecentTasksChanged();
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        if (this.mDesktopUserRepositories.isEmpty()) {
            return;
        }
        DesktopRepository profile = ((DesktopUserRepositories) this.mDesktopUserRepositories.get()).getProfile(this.mUserId);
        this.mUserId = i;
        DesktopRepository profile2 = ((DesktopUserRepositories) this.mDesktopUserRepositories.get()).getProfile(i);
        if (profile.userId == profile2.userId) {
            return;
        }
        profile.activeTasksListeners.remove(this);
        profile2.activeTasksListeners.add(this);
    }

    public void registerRecentTasksListener(IRecentTasksListener iRecentTasksListener) {
        this.mListener = iRecentTasksListener;
    }

    public final void removeSplitPair(int i) {
        int i2 = this.mSplitTasks.get(i, -1);
        if (i2 != -1) {
            this.mSplitTasks.delete(i);
            this.mSplitTasks.delete(i2);
            this.mTaskSplitBoundsMap.remove(Integer.valueOf(i));
            this.mTaskSplitBoundsMap.remove(Integer.valueOf(i2));
            notifyRecentTasksChanged();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2481655932528676172L, 5, Long.valueOf(i), Long.valueOf(i2));
            }
        }
    }

    public final boolean shouldEnableRunningTasksForDesktopMode() {
        if (this.mPcFeatureEnabled) {
            return true;
        }
        return this.mDesktopState.canEnterDesktopMode() && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_TASKBAR_RUNNING_APPS.isTrue();
    }

    public void unregisterRecentTasksListener() {
        this.mListener = null;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IRecentTasksImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public RecentTasksController mController;
        public SingleInstanceRemoteListener mListener;
        public AnonymousClass1 mRecentTasksListener;

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IInterface iInterfaceQueryLocalInterface;
            GroupedTaskInfo[] groupedTaskInfoArr;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.recents.IRecentTasks");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.recents.IRecentTasks");
                return true;
            }
            int i3 = 2;
            IRecentTasksListener iRecentTasksListener = null;
            IRecentsAnimationRunner iRecentsAnimationRunner = null;
            if (i == 2) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.android.wm.shell.recents.IRecentTasksListener");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IRecentTasksListener)) {
                        IRecentTasksListener$Stub$Proxy iRecentTasksListener$Stub$Proxy = new IRecentTasksListener$Stub$Proxy();
                        iRecentTasksListener$Stub$Proxy.mRemote = strongBinder;
                        iRecentTasksListener = iRecentTasksListener$Stub$Proxy;
                    } else {
                        iRecentTasksListener = (IRecentTasksListener) iInterfaceQueryLocalInterface2;
                    }
                }
                parcel.enforceNoDataAvail();
                RecentTasksController recentTasksController = this.mController;
                RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4();
                recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4.f$0 = this;
                recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4.f$1 = iRecentTasksListener;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(recentTasksController, "registerRecentTasksListener", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4, false);
                return true;
            }
            if (i == 3) {
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null && (iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.android.wm.shell.recents.IRecentTasksListener")) != null && (iInterfaceQueryLocalInterface instanceof IRecentTasksListener)) {
                }
                parcel.enforceNoDataAvail();
                RecentTasksController recentTasksController2 = this.mController;
                RecentTasksController$$ExternalSyntheticLambda6 recentTasksController$$ExternalSyntheticLambda6 = new RecentTasksController$$ExternalSyntheticLambda6(i3);
                recentTasksController$$ExternalSyntheticLambda6.f$0 = this;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(recentTasksController2, "unregisterRecentTasksListener", recentTasksController$$ExternalSyntheticLambda6, false);
                return true;
            }
            if (i == 4) {
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                parcel.enforceNoDataAvail();
                RecentTasksController recentTasksController3 = this.mController;
                if (recentTasksController3 == null) {
                    groupedTaskInfoArr = new GroupedTaskInfo[0];
                } else {
                    GroupedTaskInfo[][] groupedTaskInfoArr2 = {null};
                    RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0();
                    recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$0 = i4;
                    recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$1 = i5;
                    recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$2 = i6;
                    recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0.f$3 = groupedTaskInfoArr2;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(recentTasksController3, "getRecentTasks", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0, true);
                    groupedTaskInfoArr = groupedTaskInfoArr2[0];
                }
                parcel2.writeNoException();
                parcel2.writeTypedArray(groupedTaskInfoArr, 1);
                return true;
            }
            if (i == 5) {
                int i7 = parcel.readInt();
                parcel.enforceNoDataAvail();
                ActivityManager.RunningTaskInfo[][] runningTaskInfoArr = {null};
                RecentTasksController recentTasksController4 = this.mController;
                RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1();
                recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1.f$0 = runningTaskInfoArr;
                recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1.f$1 = i7;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(recentTasksController4, "getRunningTasks", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1, true);
                ActivityManager.RunningTaskInfo[] runningTaskInfoArr2 = runningTaskInfoArr[0];
                parcel2.writeNoException();
                parcel2.writeTypedArray(runningTaskInfoArr2, 1);
                return true;
            }
            if (i != 6) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            PendingIntent pendingIntent = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
            Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
            Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
            WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) parcel.readTypedObject(WindowContainerTransaction.CREATOR);
            IApplicationThread iApplicationThreadAsInterface = IApplicationThread.Stub.asInterface(parcel.readStrongBinder());
            IBinder strongBinder3 = parcel.readStrongBinder();
            if (strongBinder3 != null) {
                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.android.wm.shell.recents.IRecentsAnimationRunner");
                if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof IRecentsAnimationRunner)) {
                    IRecentsAnimationRunner$Stub$Proxy iRecentsAnimationRunner$Stub$Proxy = new IRecentsAnimationRunner$Stub$Proxy();
                    iRecentsAnimationRunner$Stub$Proxy.mRemote = strongBinder3;
                    iRecentsAnimationRunner = iRecentsAnimationRunner$Stub$Proxy;
                } else {
                    iRecentsAnimationRunner = (IRecentsAnimationRunner) iInterfaceQueryLocalInterface3;
                }
            }
            parcel.enforceNoDataAvail();
            RecentTasksController recentTasksController5 = this.mController;
            if (recentTasksController5.mTransitionHandler == null) {
                Slog.e("RecentTasksController", "Used shell-transitions startRecentsTransition without shell-transitions");
                return true;
            }
            RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5 recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5 = new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5();
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$0 = pendingIntent;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$1 = intent;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$2 = bundle;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$3 = windowContainerTransaction;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$4 = iApplicationThreadAsInterface;
            recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5.f$5 = iRecentsAnimationRunner;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(recentTasksController5, "startRecentsTransition", recentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5, false);
            return true;
        }

        /* JADX INFO: renamed from: com.android.wm.shell.recents.RecentTasksController$IRecentTasksImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 extends Binder implements IRecentTasksListener {
            public AnonymousClass1() {
                attachInterface(this, "com.android.wm.shell.recents.IRecentTasksListener");
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onRecentTasksChanged() {
                IRecentTasksImpl.this.mListener.call(new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda2());
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onRunningTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(0);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onRunningTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(3);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onRunningTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(1);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1(2);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1);
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onTaskMovedToFront(GroupedTaskInfo groupedTaskInfo) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0(0);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0.f$0 = groupedTaskInfo;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0);
            }

            @Override // android.os.Binder
            public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("com.android.wm.shell.recents.IRecentTasksListener");
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.android.wm.shell.recents.IRecentTasksListener");
                    return true;
                }
                switch (i) {
                    case 1:
                        onRecentTasksChanged();
                        return true;
                    case 2:
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        onRunningTaskAppeared(runningTaskInfo);
                        return true;
                    case 3:
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        onRunningTaskVanished(runningTaskInfo2);
                        return true;
                    case 4:
                        ActivityManager.RunningTaskInfo runningTaskInfo3 = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        onRunningTaskChanged(runningTaskInfo3);
                        return true;
                    case 5:
                        GroupedTaskInfo groupedTaskInfo = (GroupedTaskInfo) parcel.readTypedObject(GroupedTaskInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        onTaskMovedToFront(groupedTaskInfo);
                        return true;
                    case 6:
                        ActivityManager.RunningTaskInfo runningTaskInfo4 = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        onTaskInfoChanged(runningTaskInfo4);
                        return true;
                    case 7:
                        GroupedTaskInfo[] groupedTaskInfoArr = (GroupedTaskInfo[]) parcel.createTypedArray(GroupedTaskInfo.CREATOR);
                        parcel.enforceNoDataAvail();
                        onVisibleTasksChanged(groupedTaskInfoArr);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }

            @Override // com.android.wm.shell.recents.IRecentTasksListener
            public final void onVisibleTasksChanged(GroupedTaskInfo[] groupedTaskInfoArr) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IRecentTasksImpl.this.mListener;
                RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 = new RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0(1);
                recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0.f$0 = groupedTaskInfoArr;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(recentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0);
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this;
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onCanCreateDesksChanged(boolean z) {
    }

    @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
    public final void onActiveDeskChanged(int i, int i2, int i3) {
    }
}
