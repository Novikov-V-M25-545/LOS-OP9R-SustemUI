package com.android.systemui.navigationbar;

import android.animation.ValueAnimator;
import android.app.StatusBarManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Trace;
import android.provider.DeviceConfig;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.View;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.app.displaylib.DisplayDecorationListener;
import com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat;
import com.android.internal.statusbar.RegisterStatusBarResult;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.Dumpable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.flags.WmCallbackForSysDecorFlag;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.TaskbarDelegate;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBar$$ExternalSyntheticLambda0;
import com.android.systemui.navigationbar.views.NavigationBarInflaterView;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.navigationbar.views.buttons.ContextualButton;
import com.android.systemui.navigationbar.views.buttons.ContextualButtonGroup;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.Utils;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NavigationBarControllerImpl implements ConfigurationController.ConfigurationListener, NavigationModeController.ModeChangedListener, Dumpable {
    public final AnonymousClass1 mCommandQueueCallbacks;
    public final InterestingConfigChanges mConfigChanges;
    public final Context mContext;
    public final AnonymousClass2 mDisplayDecorationListener;
    public final DisplayManager mDisplayManager;
    public final DisplayTracker mDisplayTracker;
    public final Executor mExecutor;
    boolean mIsLargeScreen;
    boolean mIsPhone;
    public final NavBarHelper mNavBarHelper;
    public int mNavMode;
    public final DaggerReferenceGlobalRootComponent.NavigationBarComponentFactory mNavigationBarComponentFactory;
    public final TaskbarDelegate mTaskbarDelegate;
    SparseArray mNavigationBars = new SparseArray();
    public final SparseBooleanArray mHasNavBarOrTaskbar = new SparseBooleanArray();

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.NavigationBarControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements CommandQueue.Callbacks {
        public /* synthetic */ NavigationBarControllerImpl this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onDisplayAddSystemDecorations(int i) {
            if (WmCallbackForSysDecorFlag.isEnabled()) {
                throw new IllegalStateException("Legacy code path not supported when com.android.window.flags.enable_sys_decors_callbacks_via_wm is enabled.");
            }
            this.this$0.mDisplayDecorationListener.onDisplayAddSystemDecorations(i);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onDisplayRemoveSystemDecorations(int i) {
            if (WmCallbackForSysDecorFlag.isEnabled()) {
                throw new IllegalStateException("Legacy code path not supported when com.android.window.flags.enable_sys_decors_callbacks_via_wm is enabled.");
            }
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0.mDisplayDecorationListener.this$0;
            navigationBarControllerImpl.removeNavigationBar(i);
            navigationBarControllerImpl.mHasNavBarOrTaskbar.delete(i);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onDisplayRemoved(int i) {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0.mDisplayDecorationListener.this$0;
            navigationBarControllerImpl.removeNavigationBar(i);
            navigationBarControllerImpl.mHasNavBarOrTaskbar.delete(i);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
            NavigationBar navigationBar = this.this$0.getNavigationBar(i);
            if (navigationBar != null) {
                RegionSamplingHelper regionSamplingHelper = navigationBar.mRegionSamplingHelper;
                if (z) {
                    regionSamplingHelper.start(navigationBar.mSamplingBounds);
                } else {
                    regionSamplingHelper.stop();
                }
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void showPinningEnterExitToast(boolean z) {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            NavigationBarView navigationBarView = navigationBarControllerImpl.getNavigationBarView(navigationBarControllerImpl.mContext.getDisplayId());
            if (navigationBarView != null) {
                if (z) {
                    navigationBarView.mScreenPinningNotify.makeAllUserToastAndShow(R.string.screen_pinning_start);
                } else {
                    navigationBarView.mScreenPinningNotify.makeAllUserToastAndShow(R.string.screen_pinning_exit);
                }
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void showPinningEscapeToast() {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            NavigationBarView navigationBarView = navigationBarControllerImpl.getNavigationBarView(navigationBarControllerImpl.mContext.getDisplayId());
            if (navigationBarView != null) {
                navigationBarView.mScreenPinningNotify.showEscapeToast(navigationBarView.mNavBarMode == 2, navigationBarView.getRecentsButton().getVisibility() == 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.NavigationBarControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DisplayDecorationListener {
        public /* synthetic */ NavigationBarControllerImpl this$0;

        public final void onDisplayAddSystemDecorations(int i) {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
                try {
                    navigationBarControllerImpl.mHasNavBarOrTaskbar.put(i, WindowManagerGlobal.getWindowManagerService().hasNavigationBar(i));
                } catch (RemoteException e) {
                    Log.w("NavigationBarControllerImpl", "Cannot get WindowManager.", e);
                }
            }
            Display display = navigationBarControllerImpl.mDisplayManager.getDisplay(i);
            navigationBarControllerImpl.mIsLargeScreen = Utilities.isLargeScreen(navigationBarControllerImpl.mContext);
            if (navigationBarControllerImpl.mNavigationBars.get(i) == null) {
                navigationBarControllerImpl.createNavigationBar(display, null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.NavigationBarControllerImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ Display val$display;
        public /* synthetic */ NavigationBar val$navBar;
        public /* synthetic */ RegisterStatusBarResult val$result;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (this.val$result != null) {
                NavigationBar navigationBar = this.val$navBar;
                int displayId = this.val$display.getDisplayId();
                RegisterStatusBarResult registerStatusBarResult = this.val$result;
                navigationBar.setImeWindowStatus(displayId, registerStatusBarResult.mImeWindowVis, registerStatusBarResult.mImeBackDisposition, registerStatusBarResult.mShowImeSwitcher);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public NavigationBarControllerImpl(Context context, LauncherProxyService launcherProxyService, NavigationModeController navigationModeController, SysUiState sysUiState, CommandQueue commandQueue, Executor executor, ConfigurationController configurationController, NavBarHelper navBarHelper, TaskbarDelegate taskbarDelegate, DaggerReferenceGlobalRootComponent.NavigationBarComponentFactory navigationBarComponentFactory, DumpManager dumpManager, AutoHideControllerStore autoHideControllerStore, LightBarControllerImpl lightBarControllerImpl, TaskStackChangeListeners taskStackChangeListeners, Optional optional, Optional optional2, DisplayTracker displayTracker, DeviceStateManager deviceStateManager, DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat, CoroutineDispatcher coroutineDispatcher) {
        InterestingConfigChanges interestingConfigChanges = new InterestingConfigChanges(1073742336);
        this.mConfigChanges = interestingConfigChanges;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandQueueCallbacks = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayDecorationListener = anonymousClass2;
        this.mContext = context;
        this.mExecutor = executor;
        this.mNavigationBarComponentFactory = navigationBarComponentFactory;
        this.mDisplayTracker = displayTracker;
        this.mDisplayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass1);
        if (WmCallbackForSysDecorFlag.isEnabled()) {
            displaysWithDecorationsRepositoryCompat.registerDisplayDecorationListener(anonymousClass2, coroutineDispatcher);
        }
        configurationController.addCallback(this);
        interestingConfigChanges.applyNewConfig(context.getResources());
        this.mNavMode = navigationModeController.addListener(this);
        this.mNavBarHelper = navBarHelper;
        this.mTaskbarDelegate = taskbarDelegate;
        AutoHideController autoHideController = (AutoHideController) autoHideControllerStore.forDisplay(context.getDisplayId());
        BackAnimationController.BackAnimationImpl backAnimationImpl = (BackAnimationController.BackAnimationImpl) optional2.orElse(null);
        taskbarDelegate.mCommandQueue = commandQueue;
        taskbarDelegate.mLauncherProxyService = launcherProxyService;
        taskbarDelegate.mNavBarHelper = navBarHelper;
        taskbarDelegate.mNavigationModeController = navigationModeController;
        taskbarDelegate.mSysUiState = sysUiState;
        dumpManager.registerDumpable(taskbarDelegate);
        taskbarDelegate.mAutoHideController = autoHideController;
        taskbarDelegate.mLightBarController = lightBarControllerImpl;
        taskbarDelegate.mPipOptional = optional;
        taskbarDelegate.mBackAnimation = backAnimationImpl;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass79 anonymousClass79 = taskbarDelegate.mLightBarTransitionsControllerFactory;
        TaskbarDelegate.AnonymousClass3 anonymousClass3 = new TaskbarDelegate.AnonymousClass3();
        anonymousClass3.this$0 = taskbarDelegate;
        VarHandle.storeStoreFence();
        taskbarDelegate.mLightBarTransitionsController = anonymousClass79.create(anonymousClass3);
        taskbarDelegate.mTaskStackChangeListeners = taskStackChangeListeners;
        taskbarDelegate.mEdgeBackGestureHandler = navBarHelper.mEdgeBackGestureHandler;
        taskbarDelegate.mDisplayTracker = displayTracker;
        this.mIsLargeScreen = Utilities.isLargeScreen(context);
        context.getResources();
        this.mIsPhone = !Utils.isDeviceFoldable(deviceStateManager);
        dumpManager.registerDumpable(this);
    }

    public final boolean canCreateNavBarOrTaskBar(int i) {
        if (this.mHasNavBarOrTaskbar.indexOfKey(i) > -1) {
            return this.mHasNavBarOrTaskbar.get(i);
        }
        try {
            boolean zHasNavigationBar = WindowManagerGlobal.getWindowManagerService().hasNavigationBar(i);
            this.mHasNavBarOrTaskbar.put(i, zHasNavigationBar);
            return zHasNavigationBar;
        } catch (RemoteException e) {
            Log.w("NavigationBarControllerImpl", "Cannot get WindowManager.", e);
            return false;
        }
    }

    public final void checkNavBarModes(int i) {
        NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(i);
        if (navigationBar != null) {
            navigationBar.checkNavBarModes();
        } else {
            this.mTaskbarDelegate.checkNavBarModes(i);
        }
    }

    public void createNavigationBar(Display display, Bundle bundle, RegisterStatusBarResult registerStatusBarResult) {
        if (display == null) {
            return;
        }
        int displayId = display.getDisplayId();
        this.mDisplayTracker.getClass();
        boolean z = displayId == 0;
        if (canCreateNavBarOrTaskBar(displayId)) {
            if (z || !DesktopExperienceFlags.ENABLE_TASKBAR_CONNECTED_DISPLAYS.isTrue()) {
                if (z && initializeTaskbarIfNecessary()) {
                    return;
                }
                NavigationBar navigationBar = ((DaggerReferenceGlobalRootComponent.NavigationBarComponentImpl) this.mNavigationBarComponentFactory.create(z ? this.mContext : this.mContext.createDisplayContext(display), bundle)).getNavigationBar();
                navigationBar.init();
                this.mNavigationBars.put(displayId, navigationBar);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.val$result = registerStatusBarResult;
                anonymousClass3.val$navBar = navigationBar;
                anonymousClass3.val$display = display;
                VarHandle.storeStoreFence();
                View view = navigationBar.mView;
                if (view != null) {
                    view.addOnAttachStateChangeListener(anonymousClass3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void createNavigationBars(com.android.internal.statusbar.RegisterStatusBarResult r8) {
        /*
            r7 = this;
            boolean r0 = r7.initializeTaskbarIfNecessary()
            com.android.systemui.settings.DisplayTracker r1 = r7.mDisplayTracker
            r2 = r1
            com.android.systemui.settings.DisplayTrackerImpl r2 = (com.android.systemui.settings.DisplayTrackerImpl) r2
            android.hardware.display.DisplayManager r2 = r2.displayManager
            android.view.Display[] r2 = r2.getDisplays()
            int r3 = r2.length
            r4 = 0
        L11:
            if (r4 >= r3) goto L27
            r5 = r2[r4]
            if (r0 == 0) goto L20
            int r6 = r5.getDisplayId()
            r1.getClass()
            if (r6 == 0) goto L24
        L20:
            r6 = 0
            r7.createNavigationBar(r5, r6, r8)
        L24:
            int r4 = r4 + 1
            goto L11
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.NavigationBarControllerImpl.createNavigationBars(com.android.internal.statusbar.RegisterStatusBarResult):void");
    }

    public final void disableAnimationsDuringHide(int i, long j) {
        NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(i);
        if (navigationBar != null) {
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            navigationBarView.mLayoutTransitionsEnabled = false;
            navigationBarView.updateLayoutTransitionsEnabled();
            navigationBar.mHandler.postDelayed(navigationBar.mEnableLayoutTransitions, j + 448);
        }
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String resourceName;
        ContextualButton contextualButton;
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("mIsLargeScreen="), this.mIsLargeScreen, printWriter, "mNavMode=");
        sbM.append(this.mNavMode);
        printWriter.println(sbM.toString());
        for (int i = 0; i < this.mNavigationBars.size(); i++) {
            if (i > 0) {
                printWriter.println();
            }
            NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.valueAt(i);
            printWriter.println("NavigationBar (displayId=" + navigationBar.mDisplayId + "):");
            StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mStartingQuickSwitchRotation="), navigationBar.mStartingQuickSwitchRotation, printWriter, "  mCurrentRotation="), navigationBar.mCurrentRotation, printWriter, "  mHomeButtonLongPressDurationMs=");
            sbM2.append(navigationBar.mHomeButtonLongPressDurationMs);
            printWriter.println(sbM2.toString());
            printWriter.println("  mOverrideHomeButtonLongPressDurationMs=" + navigationBar.mOverrideHomeButtonLongPressDurationMs);
            printWriter.println("  mOverrideHomeButtonLongPressSlopMultiplier=" + navigationBar.mOverrideHomeButtonLongPressSlopMultiplier);
            StringBuilder sbM3 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mLongPressHomeEnabled="), navigationBar.mLongPressHomeEnabled, printWriter, "  mNavigationBarWindowState=");
            sbM3.append(StatusBarManager.windowStateToString(navigationBar.mNavigationBarWindowState));
            printWriter.println(sbM3.toString());
            printWriter.println("  mNavbarFlags=" + StatusBarManager.navbarFlagsToString(navigationBar.mNavbarFlags));
            printWriter.println("  mTransitionMode=".concat(BarTransitions.modeToString$1(navigationBar.mTransitionMode)));
            KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mTransientShown="), navigationBar.mTransientShown, printWriter, "  mTransientShownFromGestureOnSystemBar="), navigationBar.mTransientShownFromGestureOnSystemBar, printWriter, "  mScreenPinningActive="), navigationBar.mScreenPinningActive, printWriter);
            CentralSurfaces.dumpBarTransitions(printWriter, "mNavigationBarView", navigationBar.mNavigationBarTransitions);
            printWriter.println("  mOrientedHandleSamplingRegion: " + navigationBar.mOrientedHandleSamplingRegion);
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            navigationBarView.getClass();
            Rect rect = new Rect();
            Point point = new Point();
            navigationBarView.getContext().getDisplay().getRealSize(point);
            printWriter.println("NavigationBarView:");
            printWriter.println(String.format("      this: " + CentralSurfaces.viewInfo(navigationBarView) + " " + NavigationBarView.visibilityToString(navigationBarView.getVisibility()), new Object[0]));
            navigationBarView.getWindowVisibleDisplayFrame(rect);
            boolean z = rect.right > point.x || rect.bottom > point.y;
            StringBuilder sb = new StringBuilder("      window: ");
            sb.append(rect.toShortString());
            sb.append(" ");
            sb.append(NavigationBarView.visibilityToString(navigationBarView.getWindowVisibility()));
            sb.append(z ? " OFFSCREEN!" : "");
            printWriter.println(sb.toString());
            int id = navigationBarView.mCurrentView.getId();
            if (id != 0) {
                try {
                    resourceName = navigationBarView.getContext().getResources().getResourceName(id);
                } catch (Resources.NotFoundException unused) {
                    resourceName = "(unknown)";
                }
            } else {
                resourceName = "(null)";
            }
            printWriter.println(String.format("      mCurrentView: id=%s (%dx%d) %s %f", resourceName, Integer.valueOf(navigationBarView.mCurrentView.getWidth()), Integer.valueOf(navigationBarView.mCurrentView.getHeight()), NavigationBarView.visibilityToString(navigationBarView.mCurrentView.getVisibility()), Float.valueOf(navigationBarView.mCurrentView.getAlpha())));
            printWriter.println(String.format("      disabled=0x%08x vertical=%s darkIntensity=%.2f", Integer.valueOf(navigationBarView.mDisabledFlags), navigationBarView.mIsVertical ? "true" : "false", Float.valueOf(navigationBarView.mBarTransitions.mLightTransitionsController.mDarkIntensity)));
            printWriter.println("    mScreenOn: " + navigationBarView.mScreenOn);
            NavigationBarView.dumpButton(printWriter, "back", navigationBarView.getBackButton());
            NavigationBarView.dumpButton(printWriter, BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN, navigationBarView.getHomeButton());
            NavigationBarView.dumpButton(printWriter, "handle", (ButtonDispatcher) navigationBarView.mButtonDispatchers.get(R.id.home_handle));
            NavigationBarView.dumpButton(printWriter, "rcnt", navigationBarView.getRecentsButton());
            NavigationBarView.dumpButton(printWriter, "a11y", (ButtonDispatcher) navigationBarView.mButtonDispatchers.get(R.id.accessibility_button));
            NavigationBarView.dumpButton(printWriter, "ime", (ButtonDispatcher) navigationBarView.mButtonDispatchers.get(R.id.ime_switcher));
            NavigationBarInflaterView navigationBarInflaterView = navigationBarView.mNavigationInflaterView;
            if (navigationBarInflaterView != null) {
                StringBuilder sbM4 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "NavigationBarInflaterView", "  mCurrentLayout: ");
                sbM4.append(navigationBarInflaterView.mCurrentLayout);
                printWriter.println(sbM4.toString());
            }
            NavigationBarTransitions navigationBarTransitions = navigationBarView.mBarTransitions;
            navigationBarTransitions.getClass();
            printWriter.println("NavigationBarTransitions:");
            printWriter.println("  mMode: " + navigationBarTransitions.mMode);
            printWriter.println("  mAlwaysOpaque: false");
            StringBuilder sbM5 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mAllowAutoDimWallpaperNotVisible: "), navigationBarTransitions.mAllowAutoDimWallpaperNotVisible, printWriter, "  mWallpaperVisible: "), navigationBarTransitions.mWallpaperVisible, printWriter, "  mLightsOut: "), navigationBarTransitions.mLightsOut, printWriter, "  mAutoDim: "), navigationBarTransitions.mAutoDim, printWriter, "  bg overrideAlpha: ");
            BarTransitions.BarBackgroundDrawable barBackgroundDrawable = navigationBarTransitions.mBarBackground;
            StringBuilder sbM6 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(sbM5, barBackgroundDrawable.mOverrideAlpha, printWriter, "  bg color: "), barBackgroundDrawable.mColor, printWriter, "  bg frame: ");
            sbM6.append(barBackgroundDrawable.mFrame);
            printWriter.println(sbM6.toString());
            ContextualButtonGroup contextualButtonGroup = navigationBarView.mContextualButtonGroup;
            View view = contextualButtonGroup.mCurrentView;
            StringBuilder sbM7 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "ContextualButtonGroup", "  getVisibleContextButton(): ");
            int size = ((ArrayList) contextualButtonGroup.mButtonData).size() - 1;
            while (true) {
                if (size < 0) {
                    contextualButton = null;
                    break;
                } else {
                    if (((ContextualButtonGroup.ButtonData) ((ArrayList) contextualButtonGroup.mButtonData).get(size)).markedVisible) {
                        contextualButton = ((ContextualButtonGroup.ButtonData) ((ArrayList) contextualButtonGroup.mButtonData).get(size)).button;
                        break;
                    }
                    size--;
                }
            }
            sbM7.append(contextualButton);
            printWriter.println(sbM7.toString());
            StringBuilder sbM8 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  isVisible(): "), contextualButtonGroup.getVisibility() == 0, printWriter, "  attached(): ");
            sbM8.append(view != null && view.isAttachedToWindow());
            printWriter.println(sbM8.toString());
            printWriter.println("  mButtonData [ ");
            for (int size2 = ((ArrayList) contextualButtonGroup.mButtonData).size() - 1; size2 >= 0; size2--) {
                ContextualButtonGroup.ButtonData buttonData = (ContextualButtonGroup.ButtonData) ((ArrayList) contextualButtonGroup.mButtonData).get(size2);
                ContextualButton contextualButton2 = buttonData.button;
                View view2 = contextualButton2.mCurrentView;
                StringBuilder sbM9 = MutableObjectList$$ExternalSyntheticOutline0.m(size2, "    ", ": markedVisible=");
                sbM9.append(buttonData.markedVisible);
                sbM9.append(" visible=");
                sbM9.append(contextualButton2.getVisibility());
                sbM9.append(" attached=");
                sbM9.append(view2 != null && view2.isAttachedToWindow());
                sbM9.append(" alpha=");
                sbM9.append(contextualButton2.getAlpha());
                printWriter.println(sbM9.toString());
            }
            printWriter.println("  ]");
            navigationBarView.mEdgeBackGestureHandler.dump(printWriter);
            RegionSamplingHelper regionSamplingHelper = navigationBar.mRegionSamplingHelper;
            regionSamplingHelper.getClass();
            printWriter.println("RegionSamplingHelper:");
            printWriter.println("\tsampleView isAttached: " + regionSamplingHelper.mSampledView.isAttachedToWindow());
            StringBuilder sb2 = new StringBuilder("\tsampleView isScValid: ");
            sb2.append(regionSamplingHelper.mSampledView.isAttachedToWindow() ? Boolean.valueOf(regionSamplingHelper.mSampledView.getViewRootImpl().getSurfaceControl().isValid()) : "notAttached");
            printWriter.println(sb2.toString());
            StringBuilder sbM10 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("\tmSamplingEnabled: "), regionSamplingHelper.mSamplingEnabled, printWriter, "\tmSamplingListenerRegistered: "), regionSamplingHelper.mSamplingListenerRegistered, printWriter, "\tmSamplingRequestBounds: ");
            sbM10.append(regionSamplingHelper.mSamplingRequestBounds);
            printWriter.println(sbM10.toString());
            printWriter.println("\tmRegisteredSamplingBounds: " + regionSamplingHelper.mRegisteredSamplingBounds);
            StringBuilder sbM11 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(new StringBuilder("\tmLastMedianLuma: "), regionSamplingHelper.mLastMedianLuma, printWriter, "\tmCurrentMedianLuma: "), regionSamplingHelper.mCurrentMedianLuma, printWriter, "\tmWindowVisible: "), regionSamplingHelper.mWindowVisible, printWriter, "\tmWindowHasBlurs: "), regionSamplingHelper.mWindowHasBlurs, printWriter, "\tmWaitingOnDraw: "), regionSamplingHelper.mWaitingOnDraw, printWriter, "\tmRegisteredStopLayer: ");
            sbM11.append(regionSamplingHelper.mRegisteredStopLayer);
            printWriter.println(sbM11.toString());
            printWriter.println("\tmWrappedStopLayer: " + regionSamplingHelper.mWrappedStopLayer);
            KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("\tmIsDestroyed: "), regionSamplingHelper.mIsDestroyed, printWriter);
            AutoHideController autoHideController = navigationBar.mAutoHideController;
            if (autoHideController != null) {
                AutoHideControllerImpl autoHideControllerImpl = (AutoHideControllerImpl) autoHideController;
                StringBuilder sbM12 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "AutoHideController:", "\tmAutoHideSuspended="), autoHideControllerImpl.mAutoHideSuspended, printWriter, "\tisAnyTransientBarShown=");
                sbM12.append(autoHideControllerImpl.isAnyTransientBarShown());
                printWriter.println(sbM12.toString());
                printWriter.println("\thasPendingAutoHide=" + autoHideControllerImpl.mHandler.hasCallbacks(autoHideControllerImpl.mAutoHide));
                printWriter.println("\tgetAutoHideTimeout=" + autoHideControllerImpl.mAccessibilityManager.getRecommendedTimeoutMillis(2250, 4));
                printWriter.println("\tgetUserAutoHideTimeout=" + autoHideControllerImpl.mAccessibilityManager.getRecommendedTimeoutMillis(350, 4));
            }
        }
    }

    public final void finishBarAnimations(int i) {
        NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(i);
        if (navigationBar != null) {
            BarTransitions.BarBackgroundDrawable barBackgroundDrawable = navigationBar.mNavigationBarTransitions.mBarBackground;
            if (barBackgroundDrawable.mAnimating) {
                barBackgroundDrawable.mAnimating = false;
                barBackgroundDrawable.invalidateSelf();
                return;
            }
            return;
        }
        ILauncherProxy iLauncherProxy = this.mTaskbarDelegate.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                proxy.mRemote.transact(32, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "finishBarAnimations() failed", e);
        }
    }

    public final NavigationBar getDefaultNavigationBar() {
        SparseArray sparseArray = this.mNavigationBars;
        this.mDisplayTracker.getClass();
        return (NavigationBar) sparseArray.get(0);
    }

    public final NavigationBar getNavigationBar(int i) {
        return (NavigationBar) this.mNavigationBars.get(i);
    }

    public final NavigationBarView getNavigationBarView(int i) {
        NavigationBar navigationBar = getNavigationBar(i);
        if (navigationBar == null) {
            return null;
        }
        return (NavigationBarView) navigationBar.mView;
    }

    public final boolean initializeTaskbarIfNecessary() {
        NavBarHelper navBarHelper = this.mNavBarHelper;
        int displayId = this.mContext.getDisplayId();
        int i = 1;
        int i2 = 0;
        boolean z = supportsTaskbar() && canCreateNavBarOrTaskBar(displayId);
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        if (!z) {
            if (!taskbarDelegate.mInitialized) {
                return z;
            }
            taskbarDelegate.mCommandQueue.removeCallback((CommandQueue.Callbacks) taskbarDelegate);
            taskbarDelegate.mLauncherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) taskbarDelegate);
            taskbarDelegate.mNavigationModeController.removeListener(taskbarDelegate);
            taskbarDelegate.mNavBarHelper.removeNavTaskStateUpdater(taskbarDelegate.mNavbarTaskbarStateUpdater);
            taskbarDelegate.mScreenPinningNotify = null;
            ((AutoHideControllerImpl) taskbarDelegate.mAutoHideController).mNavigationBar = null;
            LightBarTransitionsController lightBarTransitionsController = taskbarDelegate.mLightBarTransitionsController;
            CommandQueue commandQueue = lightBarTransitionsController.mCommandQueue;
            LightBarTransitionsController.Callback callback = lightBarTransitionsController.mCallback;
            commandQueue.removeCallback((CommandQueue.Callbacks) callback);
            lightBarTransitionsController.mStatusBarStateController.removeCallback(callback);
            lightBarTransitionsController.mGestureNavigationSettingsObserver.unregister();
            LightBarControllerImpl lightBarControllerImpl = taskbarDelegate.mLightBarController;
            lightBarControllerImpl.mNavigationBarController = null;
            lightBarControllerImpl.updateNavigation();
            Optional optional = taskbarDelegate.mPipOptional;
            TaskbarDelegate$$ExternalSyntheticLambda0 taskbarDelegate$$ExternalSyntheticLambda0 = new TaskbarDelegate$$ExternalSyntheticLambda0(i2);
            taskbarDelegate$$ExternalSyntheticLambda0.f$0 = taskbarDelegate;
            VarHandle.storeStoreFence();
            optional.ifPresent(taskbarDelegate$$ExternalSyntheticLambda0);
            taskbarDelegate.mTaskStackChangeListeners.unregisterTaskStackListener(taskbarDelegate.mTaskStackListener);
            taskbarDelegate.mInitialized = false;
            return z;
        }
        Trace.beginSection("NavigationBarController#initializeTaskbarIfNecessary");
        navBarHelper.mTogglingNavbarTaskbar = this.mNavigationBars.contains(displayId);
        removeNavigationBar(displayId);
        taskbarDelegate.getClass();
        Trace.beginSection("TaskbarDelegate#init");
        try {
            if (!taskbarDelegate.mInitialized) {
                taskbarDelegate.mDefaultDisplayId = displayId;
                NavBarHelper navBarHelper2 = taskbarDelegate.mNavBarHelper;
                int i3 = navBarHelper2.mWindowStateDisplayId;
                int i4 = navBarHelper2.mWindowState;
                if (i3 == displayId) {
                    taskbarDelegate.mTaskBarWindowState = i4;
                }
                taskbarDelegate.mCommandQueue.addCallback((CommandQueue.Callbacks) taskbarDelegate);
                taskbarDelegate.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) taskbarDelegate);
                taskbarDelegate.onNavigationModeChanged(taskbarDelegate.mNavigationModeController.addListener(taskbarDelegate));
                taskbarDelegate.mNavBarHelper.registerNavTaskStateUpdater(taskbarDelegate.mNavbarTaskbarStateUpdater);
                taskbarDelegate.mScreenPinningNotify = new ScreenPinningNotify(taskbarDelegate.mContext.createWindowContext(taskbarDelegate.mDisplayManager.getDisplay(displayId), 2, null));
                taskbarDelegate.updateSysuiFlags();
                ((AutoHideControllerImpl) taskbarDelegate.mAutoHideController).mNavigationBar = taskbarDelegate.mAutoHideUiElement;
                LightBarControllerImpl lightBarControllerImpl2 = taskbarDelegate.mLightBarController;
                lightBarControllerImpl2.mNavigationBarController = taskbarDelegate.mLightBarTransitionsController;
                lightBarControllerImpl2.updateNavigation();
                Optional optional2 = taskbarDelegate.mPipOptional;
                TaskbarDelegate$$ExternalSyntheticLambda0 taskbarDelegate$$ExternalSyntheticLambda02 = new TaskbarDelegate$$ExternalSyntheticLambda0(i);
                taskbarDelegate$$ExternalSyntheticLambda02.f$0 = taskbarDelegate;
                VarHandle.storeStoreFence();
                optional2.ifPresent(taskbarDelegate$$ExternalSyntheticLambda02);
                taskbarDelegate.mEdgeBackGestureHandler.setBackAnimation(taskbarDelegate.mBackAnimation);
                taskbarDelegate.mTaskStackChangeListeners.registerTaskStackListener(taskbarDelegate.mTaskStackListener);
                taskbarDelegate.mInitialized = true;
            }
            Trace.endSection();
            navBarHelper.mTogglingNavbarTaskbar = false;
            return z;
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        boolean z = this.mIsLargeScreen;
        this.mIsLargeScreen = Utilities.isLargeScreen(this.mContext);
        boolean zApplyNewConfig = this.mConfigChanges.applyNewConfig(this.mContext.getResources());
        int i = 0;
        boolean z2 = this.mIsLargeScreen != z;
        StringBuilder sb = new StringBuilder("NavbarController: newConfig=");
        sb.append(configuration);
        sb.append(" mTaskbarDelegate initialized=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" willApplyConfigToNavbars=", " navBarCount=", sb, this.mTaskbarDelegate.mInitialized, zApplyNewConfig);
        sb.append(this.mNavigationBars.size());
        Log.i("NoBackGesture", sb.toString());
        if (z2) {
            boolean zInitializeTaskbarIfNecessary = initializeTaskbarIfNecessary();
            if (!zInitializeTaskbarIfNecessary && this.mNavigationBars.get(this.mContext.getDisplayId()) == null) {
                createNavigationBar(this.mContext.getDisplay(), null, null);
            }
            if (zInitializeTaskbarIfNecessary) {
                return;
            }
        }
        if (zApplyNewConfig) {
            while (i < this.mNavigationBars.size()) {
                int iKeyAt = this.mNavigationBars.keyAt(i);
                Bundle bundle = new Bundle();
                NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(iKeyAt);
                if (navigationBar != null) {
                    bundle.putInt("disabled_state", navigationBar.mDisabledFlags1);
                    bundle.putInt("disabled2_state", navigationBar.mDisabledFlags2);
                    bundle.putInt("appearance", navigationBar.mAppearance);
                    bundle.putInt("behavior", navigationBar.mBehavior);
                    bundle.putBoolean("transient_state", navigationBar.mTransientShown);
                    LightBarTransitionsController lightBarTransitionsController = navigationBar.mNavigationBarTransitions.mLightTransitionsController;
                    ValueAnimator valueAnimator = lightBarTransitionsController.mTintAnimator;
                    bundle.putFloat("dark_intensity", (valueAnimator == null || !valueAnimator.isRunning()) ? lightBarTransitionsController.mDarkIntensity : lightBarTransitionsController.mNextDarkIntensity);
                }
                removeNavigationBar(iKeyAt);
                createNavigationBar(this.mDisplayManager.getDisplay(iKeyAt), bundle, null);
                i++;
            }
            return;
        }
        while (i < this.mNavigationBars.size()) {
            NavigationBar navigationBar2 = (NavigationBar) this.mNavigationBars.valueAt(i);
            navigationBar2.getClass();
            int rotation = configuration.windowConfiguration.getRotation();
            Locale locale = navigationBar2.mContext.getResources().getConfiguration().locale;
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(locale);
            if (!locale.equals(navigationBar2.mLocale) || layoutDirectionFromLocale != navigationBar2.mLayoutDirection) {
                navigationBar2.mLocale = locale;
                navigationBar2.mLayoutDirection = layoutDirectionFromLocale;
                ((NavigationBarView) navigationBar2.mView).setLayoutDirection(layoutDirectionFromLocale);
            }
            navigationBar2.repositionNavigationBar(rotation);
            if (navigationBar2.mNavBarMode == 2 && navigationBar2.mOrientationHandle != null && rotation != navigationBar2.mCurrentRotation) {
                navigationBar2.mCurrentRotation = rotation;
                navigationBar2.orientSecondaryHomeHandle();
            }
            i++;
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        int i2 = this.mNavMode;
        if (i2 == i) {
            return;
        }
        this.mNavMode = i;
        Executor executor = this.mExecutor;
        NavigationBarControllerImpl$$ExternalSyntheticLambda0 navigationBarControllerImpl$$ExternalSyntheticLambda0 = new NavigationBarControllerImpl$$ExternalSyntheticLambda0();
        navigationBarControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        navigationBarControllerImpl$$ExternalSyntheticLambda0.f$1 = i2;
        VarHandle.storeStoreFence();
        executor.execute(navigationBarControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void removeNavigationBar(int i) {
        NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(i);
        if (navigationBar != null) {
            Trace.beginSection("NavigationBar#destroyView");
            try {
                navigationBar.mAutoHideController = null;
                ((NavigationBarView) navigationBar.mView).mAutoHideController = null;
                navigationBar.mCommandQueue.removeCallback((CommandQueue.Callbacks) navigationBar);
                Trace.beginSection("NavigationBar#removeViewImmediate");
                try {
                    try {
                        navigationBar.mWindowManager.removeViewImmediate(((NavigationBarView) navigationBar.mView).getRootView());
                    } catch (IllegalArgumentException e) {
                        Log.e("NavigationBar", "Failed to removed view from WindowManager. The View wasn't attached.", e);
                    }
                    navigationBar.mNavigationModeController.removeListener(navigationBar.mModeChangedListener);
                    navigationBar.mEdgeBackGestureHandler.mStateChangeCallback = null;
                    navigationBar.mNavBarHelper.removeNavTaskStateUpdater(navigationBar.mNavbarTaskbarStateUpdater);
                    NotificationShadeDepthController notificationShadeDepthController = navigationBar.mNotificationShadeDepthController;
                    notificationShadeDepthController.listeners.remove(navigationBar.mDepthListener);
                    DeviceConfigProxy deviceConfigProxy = navigationBar.mDeviceConfigProxy;
                    NavigationBar.AnonymousClass5 anonymousClass5 = navigationBar.mOnPropertiesChangedListener;
                    deviceConfigProxy.getClass();
                    DeviceConfig.removeOnPropertiesChangedListener(anonymousClass5);
                    navigationBar.mTaskStackChangeListeners.unregisterTaskStackListener(navigationBar.mTaskStackListener);
                    Trace.endSection();
                    this.mNavigationBars.remove(i);
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean supportsTaskbar() {
        return true;
    }

    public final void touchAutoDim(int i) {
        NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(i);
        boolean z = false;
        if (navigationBar != null) {
            NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = navigationBar.mAutoDim;
            navigationBar.mNavigationBarTransitions.setAutoDim(false);
            Handler handler = navigationBar.mHandler;
            handler.removeCallbacks(navigationBar$$ExternalSyntheticLambda0);
            int state = navigationBar.mStatusBarStateController.getState();
            if (state == 1 || state == 2) {
                return;
            }
            handler.postDelayed(navigationBar$$ExternalSyntheticLambda0, 2250L);
            return;
        }
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        if (taskbarDelegate.mLauncherProxyService.mLauncherProxy == null) {
            return;
        }
        try {
            int state2 = taskbarDelegate.mStatusBarStateController.getState();
            if (state2 != 1 && state2 != 2) {
                z = true;
            }
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) taskbarDelegate.mLauncherProxyService.mLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                parcelObtain.writeBoolean(z);
                proxy.mRemote.transact(33, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "touchAutoDim() failed", e);
        }
    }

    public final void transitionTo(int i, int i2) {
        NavigationBar navigationBar = (NavigationBar) this.mNavigationBars.get(i);
        if (navigationBar != null) {
            navigationBar.mNavigationBarTransitions.transitionTo(i2, true);
            return;
        }
        ILauncherProxy iLauncherProxy = this.mTaskbarDelegate.mLauncherProxyService.mLauncherProxy;
        if (iLauncherProxy == null) {
            return;
        }
        try {
            ILauncherProxy.Stub.Proxy proxy = (ILauncherProxy.Stub.Proxy) iLauncherProxy;
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.shared.recents.ILauncherProxy");
                parcelObtain.writeInt(i);
                parcelObtain.writeInt(i2);
                parcelObtain.writeBoolean(true);
                proxy.mRemote.transact(34, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "transitionTo() failed, barMode: " + i2, e);
        }
    }
}
