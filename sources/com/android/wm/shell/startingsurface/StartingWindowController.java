package com.android.wm.shell.startingsurface;

import android.R;
import android.app.ActivityThread;
import android.app.TaskInfo;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Slog;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.SurfaceControl;
import android.view.WindowManagerGlobal;
import android.window.StartingWindowRemovalInfo;
import android.window.TransitionInfo;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.function.TriConsumer;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.startingsurface.SplashscreenContentDrawer;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import com.android.wm.shell.startingsurface.phone.PhoneStartingWindowTypeAlgorithm;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StartingWindowController implements RemoteCallable {
    public final Context mContext;
    public final StartingSurfaceImpl mImpl;
    final RemoveStartingObserver mRemoveStartingObserver;
    public final ShellController mShellController;
    public final ShellExecutor mShellMainExecutor;
    public final ShellTaskOrganizer mShellTaskOrganizer;
    public final ShellExecutor mSplashScreenExecutor;
    public final StartingSurfaceDrawer mStartingSurfaceDrawer;
    public final PhoneStartingWindowTypeAlgorithm mStartingWindowTypeAlgorithm;
    public final SparseIntArray mTaskBackgroundColors;
    public TriConsumer mTaskLaunchingCallback;
    public final Transitions mTransitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class RemoveStartingObserver implements Transitions.TransitionObserver {
        public ArrayMap mUncertainTrackers;
        public SparseArray mWindowRecords;
        public /* synthetic */ StartingWindowController this$0;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class UncertainTracker implements SurfaceControl.TransactionCommittedListener, Runnable {
            public StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 mCleanUp;
            public int mTransitionId;

            @Override // android.view.SurfaceControl.TransactionCommittedListener
            public final void onTransactionCommitted() {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, 5045949682598099039L, 0, String.valueOf(this));
                }
                this.mCleanUp.run();
            }

            @Override // java.lang.Runnable
            public final void run() {
                Log.wtf("ShellStartingWindow", "RSO:Uncertain transition tracker timeout! " + this);
                this.mCleanUp.run();
            }

            public final String toString() {
                return "UncertainTracker@" + Integer.toHexString(System.identityHashCode(this)) + ", monitor transitionId= " + this.mTransitionId;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class WindowRecord {
            public ArraySet mAppTokens;
            public StartingWindowRemovalInfo mStartingWindowRemovalInfo;
            public int mTaskId;
            public boolean mTransactionApplied;
            public IBinder mTransition;
        }

        public final void executeRemovalIfPossible(WindowRecord windowRecord) {
            if (windowRecord.mStartingWindowRemovalInfo == null) {
                return;
            }
            if (windowRecord.mTransition == null || (windowRecord.mTransactionApplied && this.mUncertainTrackers.isEmpty())) {
                this.mWindowRecords.remove(windowRecord.mTaskId);
                StartingWindowController startingWindowController = this.this$0;
                StartingWindowRemovalInfo startingWindowRemovalInfo = windowRecord.mStartingWindowRemovalInfo;
                ShellExecutor shellExecutor = startingWindowController.mSplashScreenExecutor;
                StartingWindowController$$ExternalSyntheticLambda10 startingWindowController$$ExternalSyntheticLambda10 = new StartingWindowController$$ExternalSyntheticLambda10(0);
                startingWindowController$$ExternalSyntheticLambda10.f$0 = startingWindowController;
                startingWindowController$$ExternalSyntheticLambda10.f$1 = startingWindowRemovalInfo;
                VarHandle.storeStoreFence();
                HandlerExecutor handlerExecutor = (HandlerExecutor) shellExecutor;
                handlerExecutor.execute(startingWindowController$$ExternalSyntheticLambda10);
                if (startingWindowRemovalInfo.windowlessSurface) {
                    return;
                }
                StartingWindowController$$ExternalSyntheticLambda10 startingWindowController$$ExternalSyntheticLambda102 = new StartingWindowController$$ExternalSyntheticLambda10(1);
                startingWindowController$$ExternalSyntheticLambda102.f$0 = startingWindowController;
                startingWindowController$$ExternalSyntheticLambda102.f$1 = startingWindowRemovalInfo;
                VarHandle.storeStoreFence();
                handlerExecutor.executeDelayed(startingWindowController$$ExternalSyntheticLambda102, 5000L);
            }
        }

        public final ArrayList findRecords(IBinder iBinder) {
            ArrayList arrayList = null;
            for (int size = this.mWindowRecords.size() - 1; size >= 0; size--) {
                WindowRecord windowRecord = (WindowRecord) this.mWindowRecords.valueAt(size);
                if (windowRecord.mTransition == iBinder) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(windowRecord);
                }
            }
            return arrayList;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionFinished(IBinder iBinder, boolean z) {
            if (this.mWindowRecords.size() != 0) {
                ArrayList arrayListFindRecords = findRecords(iBinder);
                if (arrayListFindRecords == null) {
                    uncertainTrackComplete(iBinder);
                    return;
                }
                for (int size = arrayListFindRecords.size() - 1; size >= 0; size--) {
                    WindowRecord windowRecord = (WindowRecord) arrayListFindRecords.get(size);
                    windowRecord.mTransactionApplied = true;
                    executeRemovalIfPossible(windowRecord);
                }
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            StartingWindowController startingWindowController = this.this$0;
            if (this.mWindowRecords.size() != 0) {
                ArrayList arrayListFindRecords = findRecords(iBinder);
                if (arrayListFindRecords != null) {
                    Executor executor = startingWindowController.mShellMainExecutor;
                    StartingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0 startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0 = new StartingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0();
                    startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0.f$0 = this;
                    startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0.f$1 = arrayListFindRecords;
                    VarHandle.storeStoreFence();
                    transaction.addTransactionCommittedListener(executor, startingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0);
                    return;
                }
                int i = 1;
                for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                    TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                    if ((change.hasFlags(LineageHardwareManager.FEATURE_READING_ENHANCEMENT) || change.hasFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE)) && TransitionUtil.isOpeningMode(change.getMode())) {
                        int debugId = transitionInfo.getDebugId();
                        StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0 = new StartingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0(i);
                        startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$0 = this;
                        startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0.f$1 = iBinder;
                        VarHandle.storeStoreFence();
                        UncertainTracker uncertainTracker = new UncertainTracker();
                        uncertainTracker.mTransitionId = debugId;
                        uncertainTracker.mCleanUp = startingWindowController$StartingSurfaceImpl$$ExternalSyntheticLambda0;
                        VarHandle.storeStoreFence();
                        this.mUncertainTrackers.put(iBinder, uncertainTracker);
                        transaction.addTransactionCommittedListener(startingWindowController.mShellMainExecutor, uncertainTracker);
                        ((HandlerExecutor) startingWindowController.mShellMainExecutor).executeDelayed(uncertainTracker, 2000L);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, -8223954716847820149L, 0, String.valueOf(uncertainTracker));
                            return;
                        }
                        return;
                    }
                }
            }
        }

        public final void uncertainTrackComplete(IBinder iBinder) {
            UncertainTracker uncertainTracker = (UncertainTracker) this.mUncertainTrackers.remove(iBinder);
            if (uncertainTracker == null) {
                return;
            }
            ((HandlerExecutor) this.this$0.mShellMainExecutor).removeCallbacks(uncertainTracker);
            if (this.mUncertainTrackers.isEmpty()) {
                for (int size = this.mWindowRecords.size() - 1; size >= 0; size--) {
                    executeRemovalIfPossible((WindowRecord) this.mWindowRecords.valueAt(size));
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartingSurfaceImpl {
        public /* synthetic */ StartingWindowController this$0;

        public final int getBackgroundColor(TaskInfo taskInfo) {
            synchronized (this.this$0.mTaskBackgroundColors) {
                try {
                    int iIndexOfKey = this.this$0.mTaskBackgroundColors.indexOfKey(taskInfo.taskId);
                    if (iIndexOfKey >= 0) {
                        return this.this$0.mTaskBackgroundColors.valueAt(iIndexOfKey);
                    }
                    SplashscreenWindowCreator splashscreenWindowCreator = this.this$0.mStartingSurfaceDrawer.mSplashscreenWindowCreator;
                    splashscreenWindowCreator.getClass();
                    ActivityInfo activityInfo = taskInfo.topActivityInfo;
                    int iPeekWindowBGColor = 0;
                    if (activityInfo != null) {
                        String str = activityInfo.packageName;
                        int i = taskInfo.userId;
                        try {
                            Context contextCreatePackageContextAsUser = splashscreenWindowCreator.mContext.createPackageContextAsUser(str, 4, UserHandle.of(i));
                            try {
                                String splashScreenTheme = ActivityThread.getPackageManager().getSplashScreenTheme(str, i);
                                int identifier = splashScreenTheme != null ? contextCreatePackageContextAsUser.getResources().getIdentifier(splashScreenTheme, null, null) : 0;
                                if (identifier == 0) {
                                    identifier = activityInfo.getThemeResource() != 0 ? activityInfo.getThemeResource() : R.style.Theme.DeviceDefault.DayNight;
                                }
                                if (identifier != contextCreatePackageContextAsUser.getThemeResId()) {
                                    contextCreatePackageContextAsUser.setTheme(identifier);
                                }
                                SplashscreenContentDrawer splashscreenContentDrawer = splashscreenWindowCreator.mSplashscreenContentDrawer;
                                SplashscreenContentDrawer.SplashScreenWindowAttrs splashScreenWindowAttrs = new SplashscreenContentDrawer.SplashScreenWindowAttrs();
                                SplashscreenContentDrawer.getWindowAttrs(contextCreatePackageContextAsUser, splashScreenWindowAttrs);
                                iPeekWindowBGColor = splashscreenContentDrawer.peekWindowBGColor(contextCreatePackageContextAsUser, splashScreenWindowAttrs);
                            } catch (RemoteException | RuntimeException e) {
                                Slog.w("ShellStartingWindow", "failed get starting window background color at taskId: " + taskInfo.taskId, e);
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Failed creating package context with package name ", str, " for user ");
                            sbM.append(taskInfo.userId);
                            Slog.w("ShellStartingWindow", sbM.toString(), e2);
                        }
                    }
                    return iPeekWindowBGColor != 0 ? iPeekWindowBGColor : SplashscreenContentDrawer.getSystemBGColor();
                } finally {
                }
            }
        }
    }

    public StartingWindowController(Context context, ShellInit shellInit, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, PhoneStartingWindowTypeAlgorithm phoneStartingWindowTypeAlgorithm, IconProvider iconProvider, TransactionPool transactionPool, ShellExecutor shellExecutor2, Transitions transitions) {
        StartingSurfaceImpl startingSurfaceImpl = new StartingSurfaceImpl();
        startingSurfaceImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mImpl = startingSurfaceImpl;
        this.mTaskBackgroundColors = new SparseIntArray();
        RemoveStartingObserver removeStartingObserver = new RemoveStartingObserver();
        removeStartingObserver.this$0 = this;
        removeStartingObserver.mWindowRecords = new SparseArray();
        removeStartingObserver.mUncertainTrackers = new ArrayMap();
        VarHandle.storeStoreFence();
        this.mRemoveStartingObserver = removeStartingObserver;
        this.mContext = context;
        this.mShellController = shellController;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        StartingSurfaceDrawer startingSurfaceDrawer = new StartingSurfaceDrawer();
        StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager = new StartingSurfaceDrawer.StartingWindowRecordManager();
        startingSurfaceDrawer.mWindowRecords = startingWindowRecordManager;
        StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager2 = new StartingSurfaceDrawer.StartingWindowRecordManager();
        startingSurfaceDrawer.mWindowlessRecords = startingWindowRecordManager2;
        startingSurfaceDrawer.mSplashScreenExecutor = shellExecutor;
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        SplashscreenContentDrawer splashscreenContentDrawer = new SplashscreenContentDrawer();
        splashscreenContentDrawer.mTmpAttrs = new SplashscreenContentDrawer.SplashScreenWindowAttrs();
        splashscreenContentDrawer.mForceInvertStateChangeListener = null;
        splashscreenContentDrawer.mUiModeManager = null;
        splashscreenContentDrawer.mContext = context;
        SplashscreenContentDrawer.HighResIconProvider highResIconProvider = new SplashscreenContentDrawer.HighResIconProvider();
        highResIconProvider.mSharedContext = context;
        highResIconProvider.mSharedIconProvider = iconProvider;
        VarHandle.storeStoreFence();
        splashscreenContentDrawer.mHighResIconProvider = highResIconProvider;
        splashscreenContentDrawer.mTransactionPool = transactionPool;
        HandlerThread handlerThread = new HandlerThread("wmshell.splashworker", -10);
        handlerThread.start();
        Handler threadHandler = handlerThread.getThreadHandler();
        splashscreenContentDrawer.mSplashscreenWorkerHandler = threadHandler;
        SplashscreenContentDrawer.ColorCache colorCache = new SplashscreenContentDrawer.ColorCache();
        colorCache.mColorMap = new ArrayMap();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        context.registerReceiverAsUser(colorCache, UserHandle.ALL, intentFilter, null, threadHandler);
        VarHandle.storeStoreFence();
        splashscreenContentDrawer.mColorCache = colorCache;
        splashscreenContentDrawer.mCanUseAppIconForSplashScreen = context.getResources().getBoolean(com.android.wm.shell.R.bool.config_canUseAppIconForSplashScreen);
        SplashscreenContentDrawer$$ExternalSyntheticLambda0 splashscreenContentDrawer$$ExternalSyntheticLambda0 = new SplashscreenContentDrawer$$ExternalSyntheticLambda0();
        splashscreenContentDrawer$$ExternalSyntheticLambda0.f$0 = splashscreenContentDrawer;
        VarHandle.storeStoreFence();
        splashscreenContentDrawer.mForceInvertStateChangeListener = splashscreenContentDrawer$$ExternalSyntheticLambda0;
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class);
        splashscreenContentDrawer.mUiModeManager = uiModeManager;
        if (uiModeManager != null) {
            splashscreenContentDrawer.mForceInvertState = uiModeManager.getForceInvertState();
            Objects.requireNonNull(threadHandler);
            ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
            concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = threadHandler;
            VarHandle.storeStoreFence();
            uiModeManager.addForceInvertStateChangeListener(concurrencyHelpers$$ExternalSyntheticLambda0, splashscreenContentDrawer$$ExternalSyntheticLambda0);
        }
        VarHandle.storeStoreFence();
        startingSurfaceDrawer.mSplashscreenContentDrawer = splashscreenContentDrawer;
        displayManager.getDisplay(0);
        SplashscreenWindowCreator splashscreenWindowCreator = new SplashscreenWindowCreator(splashscreenContentDrawer, context, shellExecutor, displayManager, startingWindowRecordManager);
        splashscreenWindowCreator.mAnimatedSplashScreenSurfaceHosts = new SparseArray(1);
        SplashscreenWindowCreator$$ExternalSyntheticLambda0 splashscreenWindowCreator$$ExternalSyntheticLambda0 = new SplashscreenWindowCreator$$ExternalSyntheticLambda0();
        splashscreenWindowCreator$$ExternalSyntheticLambda0.f$0 = splashscreenWindowCreator;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(splashscreenWindowCreator$$ExternalSyntheticLambda0);
        splashscreenWindowCreator.mWindowManagerGlobal = WindowManagerGlobal.getInstance();
        VarHandle.storeStoreFence();
        startingSurfaceDrawer.mSplashscreenWindowCreator = splashscreenWindowCreator;
        SnapshotWindowCreator snapshotWindowCreator = new SnapshotWindowCreator();
        snapshotWindowCreator.mMainExecutor = shellExecutor;
        snapshotWindowCreator.mStartingWindowRecordManager = startingWindowRecordManager;
        VarHandle.storeStoreFence();
        startingSurfaceDrawer.mSnapshotWindowCreator = snapshotWindowCreator;
        WindowlessSplashWindowCreator windowlessSplashWindowCreator = new WindowlessSplashWindowCreator(splashscreenContentDrawer, context, shellExecutor, displayManager, startingWindowRecordManager2);
        windowlessSplashWindowCreator.mTransactionPool = transactionPool;
        VarHandle.storeStoreFence();
        startingSurfaceDrawer.mWindowlessSplashWindowCreator = windowlessSplashWindowCreator;
        WindowlessSnapshotWindowCreator windowlessSnapshotWindowCreator = new WindowlessSnapshotWindowCreator();
        windowlessSnapshotWindowCreator.mStartingWindowRecordManager = startingWindowRecordManager2;
        windowlessSnapshotWindowCreator.mContext = context;
        windowlessSnapshotWindowCreator.mDisplayManager = displayManager;
        windowlessSnapshotWindowCreator.mSplashscreenContentDrawer = splashscreenContentDrawer;
        windowlessSnapshotWindowCreator.mTransactionPool = transactionPool;
        VarHandle.storeStoreFence();
        startingSurfaceDrawer.mWindowlessSnapshotWindowCreator = windowlessSnapshotWindowCreator;
        VarHandle.storeStoreFence();
        this.mStartingSurfaceDrawer = startingSurfaceDrawer;
        this.mStartingWindowTypeAlgorithm = phoneStartingWindowTypeAlgorithm;
        this.mSplashScreenExecutor = shellExecutor;
        this.mShellMainExecutor = shellExecutor2;
        this.mTransitions = transitions;
        StartingWindowController$$ExternalSyntheticLambda3 startingWindowController$$ExternalSyntheticLambda3 = new StartingWindowController$$ExternalSyntheticLambda3(0);
        startingWindowController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(startingWindowController$$ExternalSyntheticLambda3, this);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mSplashScreenExecutor;
    }

    public boolean hasStartingWindowListener() {
        return this.mTaskLaunchingCallback != null;
    }

    public void setStartingWindowListener(TriConsumer triConsumer) {
        this.mTaskLaunchingCallback = triConsumer;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IStartingWindowImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public StartingWindowController mController;
        public SingleInstanceRemoteListener mListener;
        public StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1 mStartingWindowListener;

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IStartingWindowListener$Stub$Proxy iStartingWindowListener$Stub$Proxy;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.startingsurface.IStartingWindow");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.startingsurface.IStartingWindow");
                return true;
            }
            if (i != 44) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                iStartingWindowListener$Stub$Proxy = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.wm.shell.startingsurface.IStartingWindowListener");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IStartingWindowListener$Stub$Proxy)) {
                    IStartingWindowListener$Stub$Proxy iStartingWindowListener$Stub$Proxy2 = new IStartingWindowListener$Stub$Proxy();
                    iStartingWindowListener$Stub$Proxy2.mRemote = strongBinder;
                    iStartingWindowListener$Stub$Proxy = iStartingWindowListener$Stub$Proxy2;
                } else {
                    iStartingWindowListener$Stub$Proxy = (IStartingWindowListener$Stub$Proxy) iInterfaceQueryLocalInterface;
                }
            }
            parcel.enforceNoDataAvail();
            StartingWindowController startingWindowController = this.mController;
            StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0();
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0.f$0 = this;
            startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0.f$1 = iStartingWindowListener$Stub$Proxy;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(startingWindowController, "setStartingWindowListener", startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0, false);
            return true;
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
