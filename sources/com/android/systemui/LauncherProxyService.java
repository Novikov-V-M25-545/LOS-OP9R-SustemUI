package com.android.systemui;

import android.R;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.graphics.Region;
import android.hardware.input.InputManagerGlobal;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import android.view.DisplayInfo;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.app.AssistUtils;
import com.android.internal.app.IVoiceInteractionSessionListener;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.ScreenshotHelper;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.navigationbar.views.buttons.KeyButtonView;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.recents.ScreenPinningRequest;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.recents.ISystemUiProxy;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserModeImpl;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInterface;
import dagger.Lazy;
import dagger.internal.Provider;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LauncherProxyService implements CallbackController, NavigationModeController.ModeChangedListener, Dumpable {
    static final String ACTION_QUICKSTEP = "android.intent.action.QUICKSTEP_SERVICE";
    public Region mActiveNavBarRegion;
    public final BackAnimationController.BackAnimationImpl mBackAnimation;
    public boolean mBound;
    public final CommandQueue mCommandQueue;
    public int mConnectionBackoffAttempts;
    public final List mConnectionCallbacks;
    public final LauncherProxyService$$ExternalSyntheticLambda0 mConnectionRunnable;
    public final Context mContext;
    public int mCurrentBoundedUserId;
    public final SysUiState mDefaultDisplaySysUIState;
    public final LauncherProxyService$$ExternalSyntheticLambda0 mDeferredBindAfterTimedOutCleanup;
    public final LauncherProxyService$$ExternalSyntheticLambda0 mDeferredConnectionCallback;
    public final DesktopState mDesktopState;
    public final DisplayRepositoryImpl mDisplayRepository;
    public final DisplayTracker mDisplayTracker;
    public final Handler mHandler;
    public final HeadlessSystemUserModeImpl mHeadlessSystemUserMode;
    public long mInputFocusTransferStartMillis;
    public float mInputFocusTransferStartY;
    public boolean mInputFocusTransferStarted;
    public boolean mIsEnabled;
    public boolean mIsPrevServiceCleanedUp;
    public final boolean mIsSystemOrVisibleBgUser;
    public ILauncherProxy mLauncherProxy;
    public final AnonymousClass4 mLauncherServiceConnection;
    public final LauncherProxyService$$ExternalSyntheticLambda4 mLauncherServiceDeathRcpt;
    public final AnonymousClass2 mLauncherStateChangedReceiver;
    public final Lazy mNavBarControllerLazy;
    public int mNavBarMode;
    public final PerDisplayRepository mPerDisplaySysUiStateRepository;
    public final Intent mQuickStepIntent;
    public final ComponentName mRecentsComponentName;
    public final ScreenPinningRequest mScreenPinningRequest;
    public final ScreenshotHelper mScreenshotHelper;
    public final StatusBarTouchShadeDisplayPolicy mShadeDisplayPolicy;
    public final Lazy mShadeViewControllerLazy;
    public final ShellInterface mShellInterface;
    public final NotificationShadeWindowController mStatusBarWinController;
    public final StatusBarWindowCallback mStatusBarWindowCallback;
    public ISystemUiProxy mSysUiProxy;
    public final AnonymousClass7 mSysUiStateCallback;
    public final KeyguardUnlockAnimationController mSysuiUnlockAnimationController;
    public final UiEventLogger mUiEventLogger;
    public final Optional mUnfoldTransitionProgressForwarder;
    public final UserTracker.Callback mUserChangedCallback;
    public final AnonymousClass2 mUserEventReceiver;
    public final UserTracker mUserTracker;
    public final AnonymousClass5 mVoiceInteractionSessionListener;
    public final AnonymousClass10 mWakefulnessLifecycleObserver;

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass10 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            LauncherProxyService launcherProxyService = this.this$0;
            SysUiState flag = launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, false).setFlag(536870912L, false);
            launcherProxyService.mContext.getDisplayId();
            ((SysUiStateImpl) flag).commitUpdate();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            LauncherProxyService launcherProxyService = this.this$0;
            SysUiState flag = launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, true).setFlag(536870912L, false);
            launcherProxyService.mContext.getDisplayId();
            ((SysUiStateImpl) flag).commitUpdate();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            LauncherProxyService launcherProxyService = this.this$0;
            SysUiState flag = launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, false).setFlag(536870912L, true);
            launcherProxyService.mContext.getDisplayId();
            ((SysUiStateImpl) flag).commitUpdate();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            LauncherProxyService launcherProxyService = this.this$0;
            SysUiState flag = launcherProxyService.mDefaultDisplaySysUIState.setFlag(268435456L, true).setFlag(536870912L, true);
            launcherProxyService.mContext.getDisplayId();
            ((SysUiStateImpl) flag).commitUpdate();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements ServiceConnection {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            Log.w("LauncherProxyService", "Binding died of '" + componentName + "', try reconnecting");
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mCurrentBoundedUserId = -1;
            launcherProxyService.retryConnectionWithBackoff();
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            Log.w("LauncherProxyService", "Null binding of '" + componentName + "', try reconnecting");
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mCurrentBoundedUserId = -1;
            launcherProxyService.retryConnectionWithBackoff();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ILauncherProxy iLauncherProxy;
            Log.d("LauncherProxyService", "Launcher proxy service connected");
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mConnectionBackoffAttempts = 0;
            launcherProxyService.mHandler.removeCallbacks(launcherProxyService.mDeferredConnectionCallback);
            try {
                iBinder.linkToDeath(this.this$0.mLauncherServiceDeathRcpt, 0);
                LauncherProxyService launcherProxyService2 = this.this$0;
                launcherProxyService2.mCurrentBoundedUserId = ((UserTrackerImpl) launcherProxyService2.mUserTracker).getUserId();
                LauncherProxyService launcherProxyService3 = this.this$0;
                int i = ILauncherProxy.Stub.$r8$clinit;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.shared.recents.ILauncherProxy");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILauncherProxy)) {
                    ILauncherProxy.Stub.Proxy proxy = new ILauncherProxy.Stub.Proxy();
                    proxy.mRemote = iBinder;
                    iLauncherProxy = proxy;
                } else {
                    iLauncherProxy = (ILauncherProxy) iInterfaceQueryLocalInterface;
                }
                launcherProxyService3.mLauncherProxy = iLauncherProxy;
                Bundle bundle = new Bundle();
                QuickStepContract.addInterface(this.this$0.mSysUiProxy, bundle);
                QuickStepContract.addInterface(this.this$0.mSysuiUnlockAnimationController, bundle);
                QuickStepContract.addInterface((IInterface) this.this$0.mUnfoldTransitionProgressForwarder.orElse(null), bundle);
                this.this$0.mShellInterface.createExternalInterfaces(bundle);
                try {
                    Log.d("LauncherProxyService", "LauncherProxyService connected, initializing launcher proxy");
                    ILauncherProxy.Stub.Proxy proxy2 = (ILauncherProxy.Stub.Proxy) this.this$0.mLauncherProxy;
                    Parcel parcelObtain = Parcel.obtain(proxy2.mRemote);
                    try {
                        parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                        parcelObtain.writeTypedObject(bundle, 0);
                        proxy2.mRemote.transact(13, parcelObtain, null, 1);
                        parcelObtain.recycle();
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    this.this$0.mCurrentBoundedUserId = -1;
                    Log.e("LauncherProxyService", "Failed to call onInitialize()", e);
                }
                this.this$0.dispatchNavButtonBounds();
                LauncherProxyService launcherProxyService4 = this.this$0;
                if (ShadeWindowGoesAround.FLAG.isTrue()) {
                    Iterator it = ((Set) launcherProxyService4.mDisplayRepository.displayRepositoryFromLib.getDisplayIds().getValue()).iterator();
                    while (it.hasNext()) {
                        launcherProxyService4.updateSysUIStateForNavbarWithDisplayId(((Integer) it.next()).intValue());
                    }
                } else {
                    launcherProxyService4.updateSysUIStateForNavbarWithDisplayId(0);
                }
                ((ShadeViewController) launcherProxyService4.mShadeViewControllerLazy.get()).updateSystemUiStateFlags();
                NotificationShadeWindowController notificationShadeWindowController = launcherProxyService4.mStatusBarWinController;
                if (notificationShadeWindowController != null) {
                    ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).notifyStateChangedCallbacks();
                }
                if (ShadeWindowGoesAround.FLAG.isTrue()) {
                    this.this$0.notifySysUiStateFlagsForAllDisplays();
                } else {
                    LauncherProxyService launcherProxyService5 = this.this$0;
                    launcherProxyService5.notifySystemUiStateFlags(0, launcherProxyService5.mDefaultDisplaySysUIState.getFlags());
                }
                this.this$0.notifyConnectionChanged();
            } catch (RemoteException e2) {
                Log.e("LauncherProxyService", "Lost connection to launcher service", e2);
                this.this$0.disconnectFromLauncherService("Lost connection to launcher service");
                this.this$0.retryConnectionWithBackoff();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.w("LauncherProxyService", "Service disconnected");
            this.this$0.mCurrentBoundedUserId = -1;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements UserTracker.Callback {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            LauncherProxyService launcherProxyService = this.this$0;
            launcherProxyService.mConnectionBackoffAttempts = 0;
            launcherProxyService.internalConnectToCurrentUser("User changed");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements SysUiState.SysUiStateCallback {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
        public final void onSystemUiStateChanged(int i, long j) {
            this.this$0.notifySystemUiStateFlags(i, j);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements CommandQueue.Callbacks {
        public /* synthetic */ LauncherProxyService this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToStageSplit(int i, boolean z) {
            LauncherProxyService launcherProxyService = this.this$0;
            if (launcherProxyService.mLauncherProxy != null) {
                try {
                    if (!launcherProxyService.mDesktopState.canEnterDesktopMode() || (launcherProxyService.mDefaultDisplaySysUIState.getFlags() & 67108864) == 0) {
                        ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) launcherProxyService.mLauncherProxy;
                        Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                        try {
                            parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                            parcelObtain.writeInt(i);
                            parcelObtain.writeBoolean(z);
                            proxy.mRemote.transact(26, parcelObtain, null, 1);
                        } finally {
                            parcelObtain.recycle();
                        }
                    }
                } catch (RemoteException unused) {
                    Log.w("LauncherProxyService", "Unable to enter stage split from the current running app");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.content.BroadcastReceiver, com.android.systemui.LauncherProxyService$2] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.content.BroadcastReceiver, com.android.systemui.LauncherProxyService$2] */
    public LauncherProxyService(Context context, Executor executor, CommandQueue commandQueue, ShellInterface shellInterface, Lazy lazy, Lazy lazy2, ScreenPinningRequest screenPinningRequest, NavigationModeController navigationModeController, NotificationShadeWindowController notificationShadeWindowController, PerDisplayRepository perDisplayRepository, Provider provider, Provider provider2, Provider provider3, StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, UserTracker userTracker, UserManager userManager, WakefulnessLifecycle wakefulnessLifecycle, UiEventLogger uiEventLogger, DisplayTracker displayTracker, KeyguardUnlockAnimationController keyguardUnlockAnimationController, AssistUtils assistUtils, DumpManager dumpManager, Optional optional, BroadcastDispatcher broadcastDispatcher, Optional optional2, DisplayRepositoryImpl displayRepositoryImpl, DesktopState desktopState, HeadlessSystemUserModeImpl headlessSystemUserModeImpl) {
        final int i = 0;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = new LauncherProxyService$$ExternalSyntheticLambda0(0);
        launcherProxyService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mConnectionRunnable = launcherProxyService$$ExternalSyntheticLambda0;
        this.mConnectionCallbacks = new ArrayList();
        final int i2 = 1;
        this.mIsPrevServiceCleanedUp = true;
        this.mCurrentBoundedUserId = -1;
        this.mNavBarMode = 0;
        this.mSysUiProxy = new AnonymousClass1();
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda02 = new LauncherProxyService$$ExternalSyntheticLambda0(1);
        launcherProxyService$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeferredConnectionCallback = launcherProxyService$$ExternalSyntheticLambda02;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda03 = new LauncherProxyService$$ExternalSyntheticLambda0(2);
        launcherProxyService$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeferredBindAfterTimedOutCleanup = launcherProxyService$$ExternalSyntheticLambda03;
        ?? r8 = new BroadcastReceiver(this) { // from class: com.android.systemui.LauncherProxyService.2
            public final /* synthetic */ LauncherProxyService this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i) {
                    case 0:
                        if (Objects.equals(intent.getAction(), "android.intent.action.USER_UNLOCKED")) {
                            LauncherProxyService launcherProxyService = this.this$0;
                            if (launcherProxyService.mLauncherProxy == null) {
                                launcherProxyService.startConnectionToCurrentUser();
                            }
                        }
                        break;
                    default:
                        if (Objects.equals(intent.getAction(), "android.intent.action.PACKAGE_ADDED")) {
                            this.this$0.updateEnabledAndBinding();
                            break;
                        } else {
                            String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list");
                            if (stringArrayExtra != null) {
                                ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(new Intent(LauncherProxyService.ACTION_QUICKSTEP), 0);
                                if (resolveInfoResolveService != null) {
                                    String str = resolveInfoResolveService.serviceInfo.name;
                                    for (String str2 : stringArrayExtra) {
                                        if (str.equals(str2)) {
                                            Log.i("LauncherProxyService", "Rebinding for component [" + str2 + "] change");
                                            this.this$0.updateEnabledAndBinding();
                                        }
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.mUserEventReceiver = r8;
        ?? r9 = new BroadcastReceiver(this) { // from class: com.android.systemui.LauncherProxyService.2
            public final /* synthetic */ LauncherProxyService this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i2) {
                    case 0:
                        if (Objects.equals(intent.getAction(), "android.intent.action.USER_UNLOCKED")) {
                            LauncherProxyService launcherProxyService = this.this$0;
                            if (launcherProxyService.mLauncherProxy == null) {
                                launcherProxyService.startConnectionToCurrentUser();
                            }
                        }
                        break;
                    default:
                        if (Objects.equals(intent.getAction(), "android.intent.action.PACKAGE_ADDED")) {
                            this.this$0.updateEnabledAndBinding();
                            break;
                        } else {
                            String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.changed_component_name_list");
                            if (stringArrayExtra != null) {
                                ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(new Intent(LauncherProxyService.ACTION_QUICKSTEP), 0);
                                if (resolveInfoResolveService != null) {
                                    String str = resolveInfoResolveService.serviceInfo.name;
                                    for (String str2 : stringArrayExtra) {
                                        if (str.equals(str2)) {
                                            Log.i("LauncherProxyService", "Rebinding for component [" + str2 + "] change");
                                            this.this$0.updateEnabledAndBinding();
                                        }
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        };
        this.mLauncherStateChangedReceiver = r9;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherServiceConnection = anonymousClass4;
        LauncherProxyService$$ExternalSyntheticLambda3 launcherProxyService$$ExternalSyntheticLambda3 = new LauncherProxyService$$ExternalSyntheticLambda3();
        launcherProxyService$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarWindowCallback = launcherProxyService$$ExternalSyntheticLambda3;
        LauncherProxyService$$ExternalSyntheticLambda4 launcherProxyService$$ExternalSyntheticLambda4 = new LauncherProxyService$$ExternalSyntheticLambda4();
        launcherProxyService$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherServiceDeathRcpt = launcherProxyService$$ExternalSyntheticLambda4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        this.mVoiceInteractionSessionListener = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSysUiStateCallback = anonymousClass7;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessLifecycleObserver = anonymousClass10;
        this.mHeadlessSystemUserMode = headlessSystemUserModeImpl;
        boolean zIsSystemUser = ProcessWrapper.isSystemUser();
        boolean z = userManager.isVisibleBackgroundUsersSupported() && !userManager.isUserForeground();
        if (!zIsSystemUser && z) {
            Log.d("LauncherProxyService", "Initialization for visibleBackgroundUser");
        }
        boolean z2 = zIsSystemUser || z;
        this.mIsSystemOrVisibleBgUser = z2;
        if (!z2) {
            Log.wtf("LauncherProxyService", "Unexpected initialization for non-system foreground user", new Throwable());
        }
        this.mContext = context;
        this.mShellInterface = shellInterface;
        this.mShadeViewControllerLazy = lazy2;
        this.mHandler = new Handler();
        this.mNavBarControllerLazy = lazy;
        this.mScreenPinningRequest = screenPinningRequest;
        this.mStatusBarWinController = notificationShadeWindowController;
        this.mShadeDisplayPolicy = statusBarTouchShadeDisplayPolicy;
        this.mUserTracker = userTracker;
        this.mConnectionBackoffAttempts = 0;
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(context.getString(R.string.config_screenshotAppClipsServiceComponent));
        this.mRecentsComponentName = componentNameUnflattenFromString;
        this.mQuickStepIntent = new Intent(ACTION_QUICKSTEP).setPackage(componentNameUnflattenFromString.getPackageName());
        this.mPerDisplaySysUiStateRepository = perDisplayRepository;
        this.mDisplayRepository = displayRepositoryImpl;
        SysUiState sysUiState = (SysUiState) perDisplayRepository.get(0);
        this.mDefaultDisplaySysUIState = sysUiState;
        SysUiStateImpl sysUiStateImpl = (SysUiStateImpl) sysUiState;
        sysUiStateImpl.stateDispatcher.listeners.add(anonymousClass7);
        anonymousClass7.onSystemUiStateChanged(sysUiStateImpl.getDisplayId(), sysUiStateImpl.getFlags());
        this.mUiEventLogger = uiEventLogger;
        this.mDisplayTracker = displayTracker;
        this.mUnfoldTransitionProgressForwarder = optional;
        this.mBackAnimation = (BackAnimationController.BackAnimationImpl) optional2.orElse(null);
        this.mDesktopState = desktopState;
        this.mSysuiUnlockAnimationController = keyguardUnlockAnimationController;
        dumpManager.registerDumpable("LauncherProxyService", this);
        this.mNavBarMode = navigationModeController.addListener(this);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart(componentNameUnflattenFromString.getPackageName(), 0);
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        context.registerReceiver(r9, intentFilter);
        broadcastDispatcher.registerReceiver(r8, new IntentFilter("android.intent.action.USER_UNLOCKED"), null, UserHandle.ALL);
        ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).registerCallback(launcherProxyService$$ExternalSyntheticLambda3);
        this.mScreenshotHelper = new ScreenshotHelper(context);
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass8);
        this.mCommandQueue = commandQueue;
        ((UserTrackerImpl) userTracker).addCallback(anonymousClass6, executor);
        wakefulnessLifecycle.mObservers.add(anonymousClass10);
        updateEnabledAndBinding();
        assistUtils.registerVoiceInteractionSessionListener(anonymousClass5);
    }

    public final void disconnectFromLauncherService(String str) {
        Log.d("LauncherProxyService", "disconnectFromLauncherService bound?: " + this.mBound + " currentProxy: " + this.mLauncherProxy + " disconnectReason: " + str, new Throwable());
        if (this.mBound) {
            this.mContext.unbindService(this.mLauncherServiceConnection);
            this.mBound = false;
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy != null) {
                try {
                    IInterface iInterface = new IRemoteCallback.Stub() { // from class: com.android.systemui.LauncherProxyService.9
                        public final void sendResult(Bundle bundle) {
                            LauncherProxyService launcherProxyService = LauncherProxyService.this;
                            launcherProxyService.mIsPrevServiceCleanedUp = true;
                            if (launcherProxyService.mHandler.hasCallbacks(launcherProxyService.mDeferredBindAfterTimedOutCleanup)) {
                                LauncherProxyService launcherProxyService2 = LauncherProxyService.this;
                                launcherProxyService2.mHandler.removeCallbacks(launcherProxyService2.mDeferredBindAfterTimedOutCleanup);
                                LauncherProxyService.this.maybeBindService();
                            }
                        }
                    };
                    ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                    Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                    try {
                        parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                        parcelObtain.writeStrongInterface(iInterface);
                        proxy.mRemote.transact(36, parcelObtain, null, 1);
                        parcelObtain.recycle();
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (RemoteException unused) {
                    Log.w("LauncherProxyService", "disconnectFromLauncherService failed to notify Launcher");
                    this.mIsPrevServiceCleanedUp = true;
                }
            }
        }
        ILauncherProxy iLauncherProxy2 = this.mLauncherProxy;
        if (iLauncherProxy2 != null) {
            ((ILauncherProxy.Stub.Proxy) iLauncherProxy2).mRemote.unlinkToDeath(this.mLauncherServiceDeathRcpt, 0);
            this.mLauncherProxy = null;
            notifyConnectionChanged();
        }
    }

    public final void dispatchNavButtonBounds() {
        Region region;
        ILauncherProxy iLauncherProxy = this.mLauncherProxy;
        if (iLauncherProxy == null || (region = this.mActiveNavBarRegion) == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeTypedObject(region, 0);
                proxy.mRemote.transact(12, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onActiveNavBarRegionChanges()", e);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("LauncherProxyService state:");
        printWriter.print("  isConnected=");
        printWriter.println(this.mLauncherProxy != null);
        printWriter.print("  mIsEnabled=");
        printWriter.println(this.mIsEnabled);
        printWriter.print("  mRecentsComponentName=");
        printWriter.println(this.mRecentsComponentName);
        printWriter.print("  mQuickStepIntent=");
        printWriter.println(this.mQuickStepIntent);
        printWriter.print("  mBound=");
        printWriter.println(this.mBound);
        printWriter.print("  mCurrentBoundedUserId=");
        printWriter.println(this.mCurrentBoundedUserId);
        printWriter.print("  mConnectionBackoffAttempts=");
        printWriter.println(this.mConnectionBackoffAttempts);
        printWriter.print("  mInputFocusTransferStarted=");
        printWriter.println(this.mInputFocusTransferStarted);
        printWriter.print("  mInputFocusTransferStartY=");
        printWriter.println(this.mInputFocusTransferStartY);
        printWriter.print("  mInputFocusTransferStartMillis=");
        printWriter.println(this.mInputFocusTransferStartMillis);
        printWriter.print("  mActiveNavBarRegion=");
        printWriter.println(this.mActiveNavBarRegion);
        printWriter.print("  mNavBarMode=");
        printWriter.println(this.mNavBarMode);
        printWriter.print("  mIsPrevServiceCleanedUp=");
        printWriter.println(this.mIsPrevServiceCleanedUp);
        ((SysUiStateImpl) this.mDefaultDisplaySysUIState).dump(printWriter, strArr);
    }

    public final void internalConnectToCurrentUser(String str) {
        if (!this.mIsSystemOrVisibleBgUser) {
            Log.w("LauncherProxyService", "Skipping connection to launcher service due to non-system foreground user caller");
            return;
        }
        disconnectFromLauncherService(str);
        if (this.mIsEnabled) {
            this.mHandler.removeCallbacks(this.mConnectionRunnable);
            maybeBindService();
        }
    }

    public final void maybeBindService() {
        boolean z = this.mIsPrevServiceCleanedUp;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = this.mDeferredConnectionCallback;
        Handler handler = this.mHandler;
        if (!z) {
            Log.w("LauncherProxyService", "Skipping connection to TouchInteractionService until previous instance is cleaned up.");
            if (handler.hasCallbacks(launcherProxyService$$ExternalSyntheticLambda0)) {
                return;
            }
            handler.postDelayed(this.mDeferredBindAfterTimedOutCleanup, 1000L);
            return;
        }
        UserHandle userHandleOf = UserHandle.of(((UserTrackerImpl) this.mUserTracker).getUserId());
        this.mHeadlessSystemUserMode.getClass();
        if (UserManager.isHeadlessSystemUserMode() && userHandleOf.isSystem()) {
            Log.w("LauncherProxyService", "Skipping connection to TouchInteractionService for the System user in HSUM mode.");
            return;
        }
        try {
            this.mBound = this.mContext.bindServiceAsUser(this.mQuickStepIntent, this.mLauncherServiceConnection, 33554433, userHandleOf);
        } catch (SecurityException e) {
            Log.e("LauncherProxyService", "Unable to bind because of security error", e);
        }
        if (!this.mBound) {
            retryConnectionWithBackoff();
        } else {
            this.mIsPrevServiceCleanedUp = false;
            handler.postDelayed(launcherProxyService$$ExternalSyntheticLambda0, 5000L);
        }
    }

    public final void notifyConnectionChanged() {
        for (int size = ((ArrayList) this.mConnectionCallbacks).size() - 1; size >= 0; size--) {
            ((LauncherProxyListener) ((ArrayList) this.mConnectionCallbacks).get(size)).onConnectionChanged(this.mLauncherProxy != null);
        }
    }

    public void notifySysUiStateFlagsForAllDisplays() {
        Iterator it = ((Set) this.mDisplayRepository.displayRepositoryFromLib.getDisplayIds().getValue()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            SysUiState sysUiState = (SysUiState) this.mPerDisplaySysUiStateRepository.get(iIntValue);
            if (sysUiState != null) {
                notifySystemUiStateFlags(iIntValue, sysUiState.getFlags());
            }
        }
    }

    public final void notifySystemUiStateFlags(int i, long j) {
        try {
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy != null) {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    proxy.mRemote.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to notify sysui state change", e);
        }
    }

    public final void onActionCornerActivated(int i, int i2) {
        try {
            ILauncherProxy iLauncherProxy = this.mLauncherProxy;
            if (iLauncherProxy != null) {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    proxy.mRemote.transact(40, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onActionCornerActivated()", e);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavBarMode = i;
    }

    public final void retryConnectionWithBackoff() {
        Handler handler = this.mHandler;
        LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = this.mConnectionRunnable;
        if (handler.hasCallbacks(launcherProxyService$$ExternalSyntheticLambda0)) {
            return;
        }
        long jMin = (long) Math.min(Math.scalb(1000.0f, this.mConnectionBackoffAttempts), 600000.0f);
        handler.postDelayed(launcherProxyService$$ExternalSyntheticLambda0, jMin);
        this.mConnectionBackoffAttempts++;
        Log.w("LauncherProxyService", "Failed to connect on attempt " + this.mConnectionBackoffAttempts + " will try again in " + jMin + "ms");
    }

    public final boolean shouldShowSwipeUpUI() {
        return this.mIsEnabled && this.mNavBarMode != 0;
    }

    public void shutdownForTest() {
        this.mContext.unregisterReceiver(this.mLauncherStateChangedReceiver);
        this.mIsEnabled = false;
        this.mHandler.removeCallbacks(this.mConnectionRunnable);
        disconnectFromLauncherService("Shutdown for test");
    }

    public final void startConnectionToCurrentUser() {
        Handler handler = this.mHandler;
        if (handler.getLooper() != Looper.myLooper()) {
            handler.post(this.mConnectionRunnable);
        } else {
            internalConnectToCurrentUser("startConnectionToCurrentUser");
        }
    }

    public final void updateEnabledAndBinding() {
        this.mIsEnabled = this.mContext.getPackageManager().resolveServiceAsUser(this.mQuickStepIntent, 1048576, ((UserTrackerImpl) this.mUserTracker).getUserId()) != null;
        startConnectionToCurrentUser();
    }

    public final void updateSysUIStateForNavbarWithDisplayId(int i) {
        Lazy lazy = this.mNavBarControllerLazy;
        NavigationBar navigationBar = ((NavigationBarControllerImpl) lazy.get()).getNavigationBar(i);
        NavigationBarView navigationBarView = ((NavigationBarControllerImpl) lazy.get()).getNavigationBarView(i);
        SysUiState sysUiState = (SysUiState) this.mPerDisplaySysUiStateRepository.get(i);
        if (sysUiState == null) {
            return;
        }
        if (navigationBar != null) {
            navigationBar.updateSystemUiStateFlags();
        }
        if (navigationBarView != null) {
            navigationBarView.updateDisabledSystemUiStateFlags(sysUiState);
        }
        sysUiState.setFlag(137438953472L, !((NavigationBarControllerImpl) lazy.get()).canCreateNavBarOrTaskBar(i)).commitUpdate();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(LauncherProxyListener launcherProxyListener) {
        if (!this.mConnectionCallbacks.contains(launcherProxyListener)) {
            this.mConnectionCallbacks.add(launcherProxyListener);
        }
        launcherProxyListener.onConnectionChanged(this.mLauncherProxy != null);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(LauncherProxyListener launcherProxyListener) {
        this.mConnectionCallbacks.remove(launcherProxyListener);
    }

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends Binder implements ISystemUiProxy {
        public AnonymousClass1() {
            attachInterface(this, "com.android.systemui.shared.recents.ISystemUiProxy");
        }

        public static boolean sendEvent(int i, int i2, int i3, int i4, int i5) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, i2, i4, 0, -1, 0, i5 | 72, 257);
            keyEvent.setDisplayId(i3);
            return InputManagerGlobal.getInstance().injectInputEvent(keyEvent, 0);
        }

        public void moveShadeWindowIfNeeded(MotionEvent motionEvent) {
            if (ShadeWindowGoesAround.FLAG.isTrue()) {
                Trace.beginSection("LauncherProxyService#moveShadeWindowIfNeeded");
                DisplayInfo displayInfo = new DisplayInfo();
                DisplayTracker displayTracker = LauncherProxyService.this.mDisplayTracker;
                ((DisplayTrackerImpl) displayTracker).displayManager.getDisplay(motionEvent.getDisplayId()).getDisplayInfo(displayInfo);
                LauncherProxyService.this.mShadeDisplayPolicy.onStatusBarOrLauncherTouched(motionEvent, displayInfo.logicalWidth);
                Trace.endSection();
            }
        }

        public final void onKeyEvent(int i, int i2) {
            String str = "onKeyEvent " + KeyEvent.keyCodeToString(i) + " displayId=" + i2;
            LauncherProxyService$1$$ExternalSyntheticLambda5 launcherProxyService$1$$ExternalSyntheticLambda5 = new LauncherProxyService$1$$ExternalSyntheticLambda5(1);
            launcherProxyService$1$$ExternalSyntheticLambda5.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda5.f$1 = i;
            launcherProxyService$1$$ExternalSyntheticLambda5.f$2 = i2;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda5, str);
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            int i3 = 1;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.systemui.shared.recents.ISystemUiProxy");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.systemui.shared.recents.ISystemUiProxy");
                return true;
            }
            int i4 = 2;
            int i5 = 0;
            if (i == 2) {
                int i6 = parcel.readInt();
                parcel.enforceNoDataAvail();
                LauncherProxyService$1$$ExternalSyntheticLambda2 launcherProxyService$1$$ExternalSyntheticLambda2 = new LauncherProxyService$1$$ExternalSyntheticLambda2(i5);
                launcherProxyService$1$$ExternalSyntheticLambda2.f$0 = this;
                launcherProxyService$1$$ExternalSyntheticLambda2.f$1 = i6;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda2, "startScreenPinning");
                return true;
            }
            if (i == 7) {
                parcel.readBoolean();
                parcel.enforceNoDataAvail();
                LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda6 = new LauncherProxyService$1$$ExternalSyntheticLambda6(5);
                launcherProxyService$1$$ExternalSyntheticLambda6.f$0 = this;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda6, "onOverviewShown");
                return true;
            }
            if (i == 10) {
                MotionEvent motionEvent = (MotionEvent) parcel.readTypedObject(MotionEvent.CREATOR);
                parcel.enforceNoDataAvail();
                moveShadeWindowIfNeeded(motionEvent);
                if (shouldIgnoreEvent(motionEvent)) {
                    Log.d("LauncherProxyService", "Ignoring launcher swipe event for legacy shade due to touch event on display without notification shade");
                    return true;
                }
                LauncherProxyService$1$$ExternalSyntheticLambda16 launcherProxyService$1$$ExternalSyntheticLambda16 = new LauncherProxyService$1$$ExternalSyntheticLambda16(0);
                launcherProxyService$1$$ExternalSyntheticLambda16.f$0 = this;
                launcherProxyService$1$$ExternalSyntheticLambda16.f$1 = motionEvent;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentity(launcherProxyService$1$$ExternalSyntheticLambda16, "onStatusBarTouchEvent");
                return true;
            }
            if (i == 26) {
                int i7 = parcel.readInt();
                parcel.enforceNoDataAvail();
                LauncherProxyService$1$$ExternalSyntheticLambda2 launcherProxyService$1$$ExternalSyntheticLambda22 = new LauncherProxyService$1$$ExternalSyntheticLambda2(i3);
                launcherProxyService$1$$ExternalSyntheticLambda22.f$0 = this;
                launcherProxyService$1$$ExternalSyntheticLambda22.f$1 = i7;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda22, "notifyPrioritizedRotation");
                return true;
            }
            if (i == 30) {
                LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda62 = new LauncherProxyService$1$$ExternalSyntheticLambda6(3);
                launcherProxyService$1$$ExternalSyntheticLambda62.f$0 = this;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda62, "expandNotificationPanel");
                return true;
            }
            if (i == 13) {
                float f = parcel.readFloat();
                parcel.enforceNoDataAvail();
                LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda3 = new LauncherProxyService$1$$ExternalSyntheticLambda3(0);
                launcherProxyService$1$$ExternalSyntheticLambda3.f$0 = this;
                launcherProxyService$1$$ExternalSyntheticLambda3.f$1 = f;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda3, "onAssistantProgress");
                return true;
            }
            if (i == 14) {
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                LauncherProxyService$1$$ExternalSyntheticLambda1 launcherProxyService$1$$ExternalSyntheticLambda1 = new LauncherProxyService$1$$ExternalSyntheticLambda1(0);
                launcherProxyService$1$$ExternalSyntheticLambda1.f$0 = this;
                launcherProxyService$1$$ExternalSyntheticLambda1.f$1 = bundle;
                VarHandle.storeStoreFence();
                verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda1, "startAssistant");
                return true;
            }
            int i8 = 4;
            switch (i) {
                case 16:
                    int i9 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    LauncherProxyService$1$$ExternalSyntheticLambda2 launcherProxyService$1$$ExternalSyntheticLambda23 = new LauncherProxyService$1$$ExternalSyntheticLambda2(i4);
                    launcherProxyService$1$$ExternalSyntheticLambda23.f$0 = this;
                    launcherProxyService$1$$ExternalSyntheticLambda23.f$1 = i9;
                    VarHandle.storeStoreFence();
                    verifyCallerAndClearCallingIdentity(launcherProxyService$1$$ExternalSyntheticLambda23, "notifyAccessibilityButtonClicked");
                    return true;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda63 = new LauncherProxyService$1$$ExternalSyntheticLambda6(i8);
                    launcherProxyService$1$$ExternalSyntheticLambda63.f$0 = this;
                    VarHandle.storeStoreFence();
                    verifyCallerAndClearCallingIdentity(launcherProxyService$1$$ExternalSyntheticLambda63, "notifyAccessibilityButtonLongClicked");
                    return true;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    verifyCallerAndClearCallingIdentityPostMain(new LauncherProxyService$1$$ExternalSyntheticLambda9(), "stopScreenPinning");
                    return true;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    float f2 = parcel.readFloat();
                    parcel.enforceNoDataAvail();
                    LauncherProxyService$1$$ExternalSyntheticLambda3 launcherProxyService$1$$ExternalSyntheticLambda32 = new LauncherProxyService$1$$ExternalSyntheticLambda3(1);
                    launcherProxyService$1$$ExternalSyntheticLambda32.f$0 = this;
                    launcherProxyService$1$$ExternalSyntheticLambda32.f$1 = f2;
                    VarHandle.storeStoreFence();
                    verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda32, "onAssistantGestureCompletion");
                    return true;
                default:
                    switch (i) {
                        case 45:
                            KeyEvent keyEvent = (KeyEvent) parcel.readTypedObject(KeyEvent.CREATOR);
                            int i10 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            BackAnimationController.BackAnimationImpl backAnimationImpl = LauncherProxyService.this.mBackAnimation;
                            if (backAnimationImpl == null || keyEvent == null) {
                                onKeyEvent(4, i10);
                                return true;
                            }
                            backAnimationImpl.setTriggerBack(!keyEvent.isCanceled());
                            LauncherProxyService.this.mBackAnimation.onBackMotion(0.0f, 0.0f, keyEvent.getAction(), 2, i10);
                            return true;
                        case 46:
                            boolean z = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda0 = new LauncherProxyService$5$$ExternalSyntheticLambda0(i4);
                            launcherProxyService$5$$ExternalSyntheticLambda0.f$0 = this;
                            launcherProxyService$5$$ExternalSyntheticLambda0.f$1 = z;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$5$$ExternalSyntheticLambda0, "setHomeRotationEnabled");
                            return true;
                        case 47:
                            int i11 = parcel.readInt();
                            int i12 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda5 launcherProxyService$1$$ExternalSyntheticLambda5 = new LauncherProxyService$1$$ExternalSyntheticLambda5(0);
                            launcherProxyService$1$$ExternalSyntheticLambda5.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda5.f$1 = i11;
                            launcherProxyService$1$$ExternalSyntheticLambda5.f$2 = i12;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda5, "onLongPressKeyEvent");
                            return true;
                        case 48:
                            boolean z2 = parcel.readBoolean();
                            boolean z3 = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda0 launcherProxyService$1$$ExternalSyntheticLambda0 = new LauncherProxyService$1$$ExternalSyntheticLambda0();
                            launcherProxyService$1$$ExternalSyntheticLambda0.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda0.f$1 = z2;
                            launcherProxyService$1$$ExternalSyntheticLambda0.f$2 = z3;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda0, "notifyTaskbarStatus");
                            return true;
                        case 49:
                            boolean z4 = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda02 = new LauncherProxyService$5$$ExternalSyntheticLambda0(i3);
                            launcherProxyService$5$$ExternalSyntheticLambda02.f$0 = this;
                            launcherProxyService$5$$ExternalSyntheticLambda02.f$1 = z4;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$5$$ExternalSyntheticLambda02, "notifyTaskbarAutohideSuspend");
                            return true;
                        case 50:
                            InputMethodManager inputMethodManager = (InputMethodManager) LauncherProxyService.this.mContext.getSystemService(InputMethodManager.class);
                            LauncherProxyService.this.mDisplayTracker.getClass();
                            inputMethodManager.onImeSwitchButtonClickFromSystem(0);
                            LauncherProxyService.this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_TAP);
                            return true;
                        case 51:
                            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda64 = new LauncherProxyService$1$$ExternalSyntheticLambda6(i5);
                            launcherProxyService$1$$ExternalSyntheticLambda64.f$0 = this;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda64, "toggleNotificationPanel");
                            return true;
                        case 52:
                            ScreenshotRequest screenshotRequest = (ScreenshotRequest) parcel.readTypedObject(ScreenshotRequest.CREATOR);
                            parcel.enforceNoDataAvail();
                            LauncherProxyService launcherProxyService = LauncherProxyService.this;
                            launcherProxyService.mScreenshotHelper.takeScreenshot(screenshotRequest, launcherProxyService.mHandler, (Consumer) null);
                            return true;
                        case 53:
                            MotionEvent motionEvent2 = (MotionEvent) parcel.readTypedObject(MotionEvent.CREATOR);
                            parcel.enforceNoDataAvail();
                            moveShadeWindowIfNeeded(motionEvent2);
                            LauncherProxyService$1$$ExternalSyntheticLambda16 launcherProxyService$1$$ExternalSyntheticLambda162 = new LauncherProxyService$1$$ExternalSyntheticLambda16(1);
                            launcherProxyService$1$$ExternalSyntheticLambda162.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda162.f$1 = motionEvent2;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda162, "onStatusBarTrackpadEvent");
                            return true;
                        case 54:
                            int[] iArrCreateIntArray = parcel.createIntArray();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda1 launcherProxyService$1$$ExternalSyntheticLambda12 = new LauncherProxyService$1$$ExternalSyntheticLambda1(1);
                            launcherProxyService$1$$ExternalSyntheticLambda12.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda12.f$1 = iArrCreateIntArray;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda12, "setAssistantOverridesRequested");
                            return true;
                        case 55:
                            boolean z5 = parcel.readBoolean();
                            boolean z6 = parcel.readBoolean();
                            long j = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda11 launcherProxyService$1$$ExternalSyntheticLambda11 = new LauncherProxyService$1$$ExternalSyntheticLambda11();
                            launcherProxyService$1$$ExternalSyntheticLambda11.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda11.f$1 = z5;
                            launcherProxyService$1$$ExternalSyntheticLambda11.f$2 = z6;
                            launcherProxyService$1$$ExternalSyntheticLambda11.f$3 = j;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda11, "animateNavBarLongPress");
                            return true;
                        case 56:
                            long j2 = parcel.readLong();
                            float f3 = parcel.readFloat();
                            boolean z7 = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda15 launcherProxyService$1$$ExternalSyntheticLambda15 = new LauncherProxyService$1$$ExternalSyntheticLambda15();
                            launcherProxyService$1$$ExternalSyntheticLambda15.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda15.f$1 = j2;
                            launcherProxyService$1$$ExternalSyntheticLambda15.f$2 = f3;
                            launcherProxyService$1$$ExternalSyntheticLambda15.f$3 = z7;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda15, "setOverrideHomeButtonLongPress");
                            return true;
                        case 57:
                            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda65 = new LauncherProxyService$1$$ExternalSyntheticLambda6(i3);
                            launcherProxyService$1$$ExternalSyntheticLambda65.f$0 = this;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda65, "toggleQuickSettingsPanel");
                            return true;
                        case 58:
                            InputMethodManager inputMethodManager2 = (InputMethodManager) LauncherProxyService.this.mContext.getSystemService(InputMethodManager.class);
                            LauncherProxyService.this.mDisplayTracker.getClass();
                            inputMethodManager2.showInputMethodPickerFromSystem(true, 0);
                            LauncherProxyService.this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_LONGPRESS);
                            return true;
                        case 59:
                            boolean z8 = parcel.readBoolean();
                            String string = parcel.readString();
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda21 launcherProxyService$1$$ExternalSyntheticLambda21 = new LauncherProxyService$1$$ExternalSyntheticLambda21(0);
                            launcherProxyService$1$$ExternalSyntheticLambda21.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda21.f$1 = z8;
                            launcherProxyService$1$$ExternalSyntheticLambda21.f$2 = string;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda21, "updateContextualEduStats");
                            return true;
                        case 60:
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda6 launcherProxyService$1$$ExternalSyntheticLambda66 = new LauncherProxyService$1$$ExternalSyntheticLambda6(i4);
                            launcherProxyService$1$$ExternalSyntheticLambda66.f$0 = this;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentityPostMain(launcherProxyService$1$$ExternalSyntheticLambda66, "notifyRecentsButtonPositionChanged");
                            return true;
                        case 61:
                            int i13 = parcel.readInt();
                            int i14 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            onKeyEvent(i13, i14);
                            return true;
                        case 62:
                            MotionEvent motionEvent3 = (MotionEvent) parcel.readTypedObject(MotionEvent.CREATOR);
                            parcel.enforceNoDataAvail();
                            LauncherProxyService$1$$ExternalSyntheticLambda16 launcherProxyService$1$$ExternalSyntheticLambda163 = new LauncherProxyService$1$$ExternalSyntheticLambda16(2);
                            launcherProxyService$1$$ExternalSyntheticLambda163.f$0 = this;
                            launcherProxyService$1$$ExternalSyntheticLambda163.f$1 = motionEvent3;
                            VarHandle.storeStoreFence();
                            verifyCallerAndClearCallingIdentity(launcherProxyService$1$$ExternalSyntheticLambda163, "onSleepEvent");
                            return true;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
            }
        }

        public boolean shouldIgnoreEvent(MotionEvent motionEvent) {
            return ShadeWindowGoesAround.FLAG.isTrue() && motionEvent.getDisplayId() != ((Integer) LauncherProxyService.this.mShadeDisplayPolicy.displayId.getValue()).intValue();
        }

        public final void verifyCallerAndClearCallingIdentity(String str, Supplier supplier) {
            int identifier = Binder.getCallingUserHandle().getIdentifier();
            if (identifier == LauncherProxyService.this.mCurrentBoundedUserId) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    supplier.get();
                    return;
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }
            Log.w("LauncherProxyService", "Launcher called sysui with invalid user: " + identifier + ", reason: " + str);
        }

        public final void verifyCallerAndClearCallingIdentityPostMain(Runnable runnable, String str) {
            LauncherProxyService$1$$ExternalSyntheticLambda29 launcherProxyService$1$$ExternalSyntheticLambda29 = new LauncherProxyService$1$$ExternalSyntheticLambda29();
            launcherProxyService$1$$ExternalSyntheticLambda29.f$0 = this;
            launcherProxyService$1$$ExternalSyntheticLambda29.f$1 = runnable;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentity(str, launcherProxyService$1$$ExternalSyntheticLambda29);
        }

        public final void verifyCallerAndClearCallingIdentity(Runnable runnable, String str) {
            LauncherProxyService$1$$ExternalSyntheticLambda25 launcherProxyService$1$$ExternalSyntheticLambda25 = new LauncherProxyService$1$$ExternalSyntheticLambda25();
            launcherProxyService$1$$ExternalSyntheticLambda25.f$0 = runnable;
            VarHandle.storeStoreFence();
            verifyCallerAndClearCallingIdentity(str, launcherProxyService$1$$ExternalSyntheticLambda25);
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.LauncherProxyService$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 extends IVoiceInteractionSessionListener.Stub {
        public AnonymousClass5() {
        }

        public final void onVoiceSessionWindowVisibilityChanged(boolean z) {
            Executor mainExecutor = LauncherProxyService.this.mContext.getMainExecutor();
            LauncherProxyService$5$$ExternalSyntheticLambda0 launcherProxyService$5$$ExternalSyntheticLambda0 = new LauncherProxyService$5$$ExternalSyntheticLambda0(0);
            launcherProxyService$5$$ExternalSyntheticLambda0.f$0 = this;
            launcherProxyService$5$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            mainExecutor.execute(launcherProxyService$5$$ExternalSyntheticLambda0);
        }

        public final void onSetInvocationEffectEnabled(boolean z) {
        }

        public final void onSetUiHints(Bundle bundle) {
        }

        public final void onVoiceSessionHidden() {
        }

        public final void onVoiceSessionShown() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface LauncherProxyListener {
        default void onAssistantGestureCompletion(float f) {
        }

        default void onAssistantProgress(float f) {
        }

        default void onConnectionChanged(boolean z) {
        }

        default void onHomeRotationEnabled(boolean z) {
        }

        default void onOverviewShown() {
        }

        default void onPrioritizedRotation(int i) {
        }

        default void onTaskbarAutohideSuspend$1(boolean z) {
        }

        default void onToggleRecentApps() {
        }

        default void setAssistantOverridesRequested(int[] iArr) {
        }

        default void startAssistant(Bundle bundle) {
        }

        default void onTaskbarStatusUpdated$1(boolean z, boolean z2) {
        }

        default void updateContextualEduStats(boolean z, GestureType gestureType) {
        }

        default void animateNavBarLongPress(boolean z, boolean z2, long j) {
        }

        default void setOverrideHomeButtonLongPress(float f, long j, boolean z) {
        }
    }
}
