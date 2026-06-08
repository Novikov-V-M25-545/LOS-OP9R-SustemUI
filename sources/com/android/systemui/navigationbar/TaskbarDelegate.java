package com.android.systemui.navigationbar;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.Display;
import android.view.WindowInsets;
import android.window.DesktopExperienceFlags;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda5;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskbarDelegate implements CommandQueue.Callbacks, LauncherProxyService.LauncherProxyListener, NavigationModeController.ModeChangedListener, Dumpable {
    public int mAppearance;
    public AutoHideController mAutoHideController;
    public final AnonymousClass3 mAutoHideUiElement;
    public BackAnimationController.BackAnimationImpl mBackAnimation;
    public int mBehavior;
    public final Handler mBgHandler;
    public CommandQueue mCommandQueue;
    public final Context mContext;
    public int mDefaultDisplayId;
    public int mDisabledFlags;
    public final DisplayManager mDisplayManager;
    public DisplayTracker mDisplayTracker;
    public EdgeBackGestureHandler mEdgeBackGestureHandler;
    public boolean mInitialized;
    public LauncherProxyService mLauncherProxyService;
    public LightBarControllerImpl mLightBarController;
    public LightBarTransitionsController mLightBarTransitionsController;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass79 mLightBarTransitionsControllerFactory;
    public NavBarHelper mNavBarHelper;
    public int mNavbarFlags;
    public final AnonymousClass1 mNavbarTaskbarStateUpdater;
    public int mNavigationMode;
    public NavigationModeController mNavigationModeController;
    public final TaskbarDelegate$$ExternalSyntheticLambda0 mPipListener;
    public Optional mPipOptional;
    public ScreenPinningNotify mScreenPinningNotify;
    public final StatusBarStateController mStatusBarStateController;
    public SysUiState mSysUiState;
    public int mTaskBarWindowState;
    public TaskStackChangeListeners mTaskStackChangeListeners;
    public final AnonymousClass2 mTaskStackListener;
    public boolean mTaskbarTransientShowing;
    public int mTransitionMode;

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.TaskbarDelegate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NavBarHelper.NavbarTaskbarStateUpdater {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAccessibilityServicesState() {
            this.this$0.updateSysuiFlags();
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAssistantAvailable(boolean z, boolean z2) {
            ILauncherProxy iLauncherProxy = this.this$0.mLauncherProxyService.mLauncherProxy;
            if (iLauncherProxy == null) {
                return;
            }
            try {
                ((ILauncherProxy.Stub.Proxy) iLauncherProxy).onAssistantAvailable(z, z2);
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "onAssistantAvailable() failed, available: " + z, e);
            }
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateWallpaperVisibility(int i, boolean z) {
            ILauncherProxy iLauncherProxy = this.this$0.mLauncherProxyService.mLauncherProxy;
            if (iLauncherProxy == null) {
                return;
            }
            try {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    proxy.mRemote.transact(30, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "updateWallpaperVisibility() failed, visible: " + z, e);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.TaskbarDelegate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TaskStackChangeListener {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onLockTaskModeChanged(int i) {
            ((SysUiStateImpl) this.this$0.mSysUiState.setFlag(1L, i == 2)).commitUpdate();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.TaskbarDelegate$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements AutoHideUiElement, LightBarTransitionsController.DarkIntensityApplier {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
        public void applyDarkIntensity(float f) {
            Handler handler = this.this$0.mBgHandler;
            TaskbarDelegate$4$$ExternalSyntheticLambda0 taskbarDelegate$4$$ExternalSyntheticLambda0 = new TaskbarDelegate$4$$ExternalSyntheticLambda0();
            taskbarDelegate$4$$ExternalSyntheticLambda0.f$0 = this;
            taskbarDelegate$4$$ExternalSyntheticLambda0.f$1 = f;
            VarHandle.storeStoreFence();
            handler.post(taskbarDelegate$4$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
        public int getTintAnimationDuration() {
            return 120;
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean isVisible() {
            return this.this$0.mTaskbarTransientShowing;
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public void synchronizeState() {
            TaskbarDelegate taskbarDelegate = this.this$0;
            for (Display display : ((DisplayTrackerImpl) taskbarDelegate.mDisplayTracker).displayManager.getDisplays()) {
                taskbarDelegate.checkNavBarModes(display.getDisplayId());
            }
        }
    }

    public TaskbarDelegate(Context context, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass79 anonymousClass79, StatusBarKeyguardViewManager statusBarKeyguardViewManager, StatusBarStateController statusBarStateController, Handler handler) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNavbarTaskbarStateUpdater = anonymousClass1;
        this.mTaskBarWindowState = 0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = anonymousClass2;
        this.mNavigationMode = -1;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideUiElement = anonymousClass3;
        this.mLightBarTransitionsControllerFactory = anonymousClass79;
        this.mContext = context;
        this.mBgHandler = handler;
        this.mDisplayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        TaskbarDelegate$$ExternalSyntheticLambda0 taskbarDelegate$$ExternalSyntheticLambda0 = new TaskbarDelegate$$ExternalSyntheticLambda0(2);
        taskbarDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipListener = taskbarDelegate$$ExternalSyntheticLambda0;
        statusBarKeyguardViewManager.mTaskbarDelegate = this;
        this.mStatusBarStateController = statusBarStateController;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void abortTransient(int i, int i2) {
        if (i == this.mDefaultDisplayId && (WindowInsets.Type.navigationBars() & i2) != 0 && this.mTaskbarTransientShowing) {
            this.mTaskbarTransientShowing = false;
            this.mEdgeBackGestureHandler.mIsNavBarShownTransiently = false;
            int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, false);
            if (updateTransitionMode$1(iTransitionMode)) {
                LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
                lightBarControllerImpl.mHasLightNavigationBar = LightBarControllerImpl.isLight(lightBarControllerImpl.mAppearance, iTransitionMode, 16);
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionCancelled(int i) {
        appTransitionPending(false);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
        appTransitionPending(false);
    }

    public final void appTransitionPending(boolean z) {
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeBoolean(z);
                proxy.mRemote.transact(35, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "appTransitionPending() failed, pending: " + z, e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionStarting(int i, long j, long j2, boolean z) {
        appTransitionPending(false);
    }

    public final void checkNavBarModes(int i) {
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                proxy.mRemote.transact(31, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "checkNavBarModes() failed", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        if (i == this.mDefaultDisplayId) {
            this.mDisabledFlags = i2;
            updateSysuiFlags();
        }
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy == null) {
                Log.e("LauncherProxyService", "Failed to get launcher proxy for disable flags.");
                return;
            }
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                parcelObtain.writeInt(i2);
                parcelObtain.writeInt(i3);
                parcelObtain.writeBoolean(z);
                proxy.mRemote.transact(20, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call disable()", e);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("TaskbarDelegate (mDefaultDisplayId=" + this.mDefaultDisplayId + "):");
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mNavbarFlags="), this.mNavbarFlags, printWriter, "  mNavigationMode="), this.mNavigationMode, printWriter, "  mDisabledFlags="), this.mDisabledFlags, printWriter, "  mTaskBarWindowState="), this.mTaskBarWindowState, printWriter, "  mBehavior="), this.mBehavior, printWriter, "  mTaskbarTransientShowing="), this.mTaskbarTransientShowing, printWriter);
        this.mEdgeBackGestureHandler.dump(printWriter);
    }

    public int getNavigationMode() {
        return this.mNavigationMode;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayAddSystemDecorations(int i) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        edgeBackGestureHandler.getClass();
        int i2 = 1;
        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue() && edgeBackGestureHandler.mIsEnabled) {
            UiThreadContext uiThreadContext = edgeBackGestureHandler.mUiThreadContext;
            EdgeBackGestureHandler$$ExternalSyntheticLambda5 edgeBackGestureHandler$$ExternalSyntheticLambda5 = new EdgeBackGestureHandler$$ExternalSyntheticLambda5(i2);
            edgeBackGestureHandler$$ExternalSyntheticLambda5.f$0 = edgeBackGestureHandler;
            edgeBackGestureHandler$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            uiThreadContext.handler.runWithScissors(edgeBackGestureHandler$$ExternalSyntheticLambda5, 150L);
        }
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                proxy.mRemote.transact(37, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "onDisplayAddSystemDecorations() failed", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoveSystemDecorations(int i) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        edgeBackGestureHandler.getClass();
        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
            UiThreadContext uiThreadContext = edgeBackGestureHandler.mUiThreadContext;
            EdgeBackGestureHandler$$ExternalSyntheticLambda5 edgeBackGestureHandler$$ExternalSyntheticLambda5 = new EdgeBackGestureHandler$$ExternalSyntheticLambda5(0);
            edgeBackGestureHandler$$ExternalSyntheticLambda5.f$0 = edgeBackGestureHandler;
            edgeBackGestureHandler$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            uiThreadContext.handler.runWithScissors(edgeBackGestureHandler$$ExternalSyntheticLambda5, 150L);
        }
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                proxy.mRemote.transact(39, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "onDisplaySystemDecorationsRemoved() failed", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoved(int i) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        edgeBackGestureHandler.getClass();
        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
            UiThreadContext uiThreadContext = edgeBackGestureHandler.mUiThreadContext;
            EdgeBackGestureHandler$$ExternalSyntheticLambda5 edgeBackGestureHandler$$ExternalSyntheticLambda5 = new EdgeBackGestureHandler$$ExternalSyntheticLambda5(0);
            edgeBackGestureHandler$$ExternalSyntheticLambda5.f$0 = edgeBackGestureHandler;
            edgeBackGestureHandler$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            uiThreadContext.handler.runWithScissors(edgeBackGestureHandler$$ExternalSyntheticLambda5, 150L);
        }
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                proxy.mRemote.transact(38, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "onDisplayRemoved() failed", e);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavigationMode = i;
        this.mEdgeBackGestureHandler.onNavigationModeChanged(i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRotationProposal(int i, boolean z) {
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy == null) {
                Log.e("LauncherProxyService", "Failed to get launcher proxy for proposing rotation.");
                return;
            }
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                parcelObtain.writeBoolean(z);
                proxy.mRemote.transact(19, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onRotationProposal()", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        boolean zUpdateTransitionMode$1;
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i3);
                    proxy.mRemote.transact(21, parcelObtain, null, 1);
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            } else {
                Log.e("LauncherProxyService", "Failed to get launcher proxy for system bar attr change.");
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onSystemBarAttributesChanged()", e);
        }
        if (i != this.mDefaultDisplayId) {
            return;
        }
        if (this.mAppearance != i2) {
            this.mAppearance = i2;
            zUpdateTransitionMode$1 = updateTransitionMode$1(NavBarHelper.transitionMode(i2, this.mTaskbarTransientShowing));
        } else {
            zUpdateTransitionMode$1 = false;
        }
        this.mLightBarController.onNavigationBarAppearanceChanged(i2, this.mTransitionMode, zUpdateTransitionMode$1, z);
        if (this.mBehavior != i3) {
            this.mBehavior = i3;
            updateSysuiFlags();
        }
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void onTaskbarAutohideSuspend$1(boolean z) {
        if (z) {
            AutoHideControllerImpl autoHideControllerImpl = (AutoHideControllerImpl) this.mAutoHideController;
            Handler handler = autoHideControllerImpl.mHandler;
            handler.removeCallbacks(autoHideControllerImpl.mAutoHide);
            Runnable checkBarModesRunnable = autoHideControllerImpl.getCheckBarModesRunnable();
            if (checkBarModesRunnable != null) {
                handler.removeCallbacks(checkBarModesRunnable);
            }
            autoHideControllerImpl.mAutoHideSuspended = autoHideControllerImpl.isAnyTransientBarShown();
            return;
        }
        AutoHideControllerImpl autoHideControllerImpl2 = (AutoHideControllerImpl) this.mAutoHideController;
        Handler handler2 = autoHideControllerImpl2.mHandler;
        if (autoHideControllerImpl2.mAutoHideSuspended) {
            autoHideControllerImpl2.mAutoHideSuspended = false;
            AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = autoHideControllerImpl2.mAutoHide;
            handler2.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
            handler2.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, autoHideControllerImpl2.mAccessibilityManager.getRecommendedTimeoutMillis(2250, 4));
            Runnable checkBarModesRunnable2 = autoHideControllerImpl2.getCheckBarModesRunnable();
            if (checkBarModesRunnable2 != null) {
                handler2.postDelayed(checkBarModesRunnable2, 500L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        if (i != this.mDefaultDisplayId) {
            return;
        }
        int iUpdateNavbarFlagsFromIme = Utilities.updateNavbarFlagsFromIme(this.mNavbarFlags, i3, this.mNavBarHelper.isImeVisible(i2), z);
        if (iUpdateNavbarFlagsFromIme == this.mNavbarFlags) {
            return;
        }
        this.mNavbarFlags = iUpdateNavbarFlagsFromIme;
        updateSysuiFlags();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy == null) {
                Log.e("LauncherProxyService", "Failed to get launcher proxy to enable/disable nav bar lumasampling");
                return;
            }
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                parcelObtain.writeBoolean(z);
                proxy.mRemote.transact(24, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onNavigationBarLumaSamplingEnabled()", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        if (i == this.mDefaultDisplayId && i2 == 2 && this.mTaskBarWindowState != i3) {
            this.mTaskBarWindowState = i3;
            updateSysuiFlags();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showPinningEnterExitToast(boolean z) {
        updateSysuiFlags();
        ScreenPinningNotify screenPinningNotify = this.mScreenPinningNotify;
        if (screenPinningNotify == null) {
            return;
        }
        if (z) {
            screenPinningNotify.makeAllUserToastAndShow(R.string.screen_pinning_start);
        } else {
            screenPinningNotify.makeAllUserToastAndShow(R.string.screen_pinning_exit);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showPinningEscapeToast() {
        updateSysuiFlags();
        ScreenPinningNotify screenPinningNotify = this.mScreenPinningNotify;
        if (screenPinningNotify == null) {
            return;
        }
        screenPinningNotify.showEscapeToast(QuickStepContract.isGesturalMode(this.mNavigationMode), !QuickStepContract.isGesturalMode(this.mNavigationMode));
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showTransient(int i, int i2, boolean z) {
        if (i != this.mDefaultDisplayId || (WindowInsets.Type.navigationBars() & i2) == 0 || this.mTaskbarTransientShowing) {
            return;
        }
        this.mTaskbarTransientShowing = true;
        this.mEdgeBackGestureHandler.mIsNavBarShownTransiently = true;
        int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, true);
        if (updateTransitionMode$1(iTransitionMode)) {
            LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
            lightBarControllerImpl.mHasLightNavigationBar = LightBarControllerImpl.isLight(lightBarControllerImpl.mAppearance, iTransitionMode, 16);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleTaskbar() {
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                proxy.mRemote.transact(28, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "onTaskbarToggled() failed", e);
        }
    }

    public final void updateSysuiFlags() {
        long j = this.mNavBarHelper.mA11yButtonState;
        ((SysUiStateImpl) this.mSysUiState.setFlag(16L, (j & 16) != 0).setFlag(32L, (j & 32) != 0).setFlag(262144L, (this.mNavbarFlags & 2) != 0).setFlag(1048576L, (this.mNavbarFlags & 4) != 0).setFlag(68719476736L, (this.mNavbarFlags & 1) != 0).setFlag(128L, (this.mDisabledFlags & 16777216) != 0).setFlag(256L, (this.mDisabledFlags & LineageHardwareManager.FEATURE_ANTI_FLICKER) != 0).setFlag(4194304L, (this.mDisabledFlags & 4194304) != 0).setFlag(2L, !(this.mTaskBarWindowState == 0)).setFlag(131072L, this.mBehavior != 2)).commitUpdate();
    }

    public final boolean updateTransitionMode$1(int i) {
        if (this.mTransitionMode == i) {
            return false;
        }
        this.mTransitionMode = i;
        ILauncherProxy iLauncherProxy = this.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy != null) {
            try {
                ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
                Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(true);
                    proxy.mRemote.transact(22, parcelObtain, null, 1);
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "onTransitionModeUpdated() failed, barMode: " + i, e);
            }
        }
        AutoHideController autoHideController = this.mAutoHideController;
        if (autoHideController != null) {
            ((AutoHideControllerImpl) autoHideController).touchAutoHide();
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionPending(int i, boolean z) {
        appTransitionPending(true);
    }
}
