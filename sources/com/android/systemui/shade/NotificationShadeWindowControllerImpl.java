package com.android.systemui.shade;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.IBinder;
import android.os.Trace;
import android.view.Display;
import android.view.WindowManager;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda17;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.topui.TopUiController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeWindowControllerImpl implements NotificationShadeWindowController, Dumpable, ConfigurationController.ConfigurationListener {
    public final AuthController mAuthController;
    public final Executor mBackgroundExecutor;
    public final SysuiColorExtractor mColorExtractor;
    public final Lazy mCommunalInteractor;
    public final Context mContext;
    public int mDeferWindowLayoutParams;
    public final DozeParameters mDozeParameters;
    public ShadeTouchableRegionManager$$ExternalSyntheticLambda1 mForcePluginOpenListener;
    public boolean mHasTopUi;
    public final KeyguardBypassController mKeyguardBypassController;
    public final float mKeyguardMaxRefreshRate;
    public final float mKeyguardPreferredRefreshRate;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public boolean mLastKeyguardRotationAllowed;
    public CentralSurfacesImpl$$ExternalSyntheticLambda17 mListener;
    public final long mLockScreenDisplayTimeout;
    public final ShadeWindowLogger mLogger;
    public WindowManager.LayoutParams mLp;
    public final WindowManager.LayoutParams mLpChanged;
    public final NotificationShadeWindowModel mNotificationShadeWindowModel;
    public float mScreenBrightnessDoze;
    public NotificationShadeDepthController.AnonymousClass1 mScrimsVisibilityListener;
    public final Lazy mShadeInteractorLazy;
    public final WindowManager.LayoutParams mShadeWindowLayoutParams;
    public final NotificationShadeWindowState.Buffer mStateBuffer;
    public final AnonymousClass1 mStateListener;
    public final TopUiController mTopUiController;
    public final Lazy mUserInteractor;
    public final UserTracker.Callback mUserTrackerCallback;
    public final WindowManager mWindowManager;
    public WindowRootView mWindowRootView;
    public final DaggerReferenceGlobalRootComponent.WindowRootViewComponentFactory mWindowRootViewComponentFactory;
    public final NotificationShadeWindowState mCurrentState = new NotificationShadeWindowState();
    public final ArrayList mCallbacks = new ArrayList();

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationShadeWindowControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ NotificationShadeWindowControllerImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.this$0;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.dozing = z;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDreamingChanged(boolean z) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.this$0;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.dreaming = z;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.this$0;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.statusBarState = i;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationShadeWindowControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ NotificationShadeWindowControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching() {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.this$0;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            if (notificationShadeWindowState.isSwitchingUsers) {
                return;
            }
            notificationShadeWindowState.isSwitchingUsers = true;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.this$0;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            if (notificationShadeWindowState.isSwitchingUsers) {
                notificationShadeWindowState.isSwitchingUsers = false;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsObserver extends ContentObserver {
        public SettingsObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = NotificationShadeWindowControllerImpl.this;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowControllerImpl.mCurrentState);
        }
    }

    public NotificationShadeWindowControllerImpl(Context context, DaggerReferenceGlobalRootComponent.WindowRootViewComponentFactory windowRootViewComponentFactory, WindowManager windowManager, DozeParameters dozeParameters, StatusBarStateController statusBarStateController, ConfigurationController configurationController, KeyguardViewMediator keyguardViewMediator, KeyguardBypassController keyguardBypassController, Executor executor, Executor executor2, SysuiColorExtractor sysuiColorExtractor, DumpManager dumpManager, KeyguardStateController keyguardStateController, AuthController authController, Lazy lazy, ShadeWindowLogger shadeWindowLogger, Lazy lazy2, UserTracker userTracker, NotificationShadeWindowModel notificationShadeWindowModel, Lazy lazy3, WindowManager.LayoutParams layoutParams, TopUiController topUiController) {
        NotificationShadeWindowState.Buffer buffer = new NotificationShadeWindowState.Buffer();
        buffer.buffer = new RingBuffer(100, new NotificationShadeWindowState$Buffer$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        this.mStateBuffer = buffer;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = anonymousClass2;
        this.mContext = context;
        this.mWindowRootViewComponentFactory = windowRootViewComponentFactory;
        this.mWindowManager = windowManager;
        this.mDozeParameters = dozeParameters;
        this.mKeyguardStateController = keyguardStateController;
        this.mLogger = shadeWindowLogger;
        this.mShadeWindowLayoutParams = layoutParams;
        this.mScreenBrightnessDoze = dozeParameters.mResources.getInteger(R.integer.config_sidefpsKeyguardPowerPressWindow) / 255.0f;
        this.mLpChanged = new WindowManager.LayoutParams();
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mBackgroundExecutor = executor2;
        this.mColorExtractor = sysuiColorExtractor;
        this.mNotificationShadeWindowModel = notificationShadeWindowModel;
        dumpManager.registerCriticalDumpable("{slow}NotificationShadeWindowControllerImpl", this);
        this.mAuthController = authController;
        this.mUserInteractor = lazy2;
        this.mCommunalInteractor = lazy3;
        this.mLastKeyguardRotationAllowed = ((KeyguardStateControllerImpl) keyguardStateController).isKeyguardScreenRotationAllowed();
        this.mLockScreenDisplayTimeout = context.getResources().getInteger(com.android.wm.shell.R.integer.config_lockScreenDisplayTimeout);
        this.mShadeInteractorLazy = lazy;
        StatusBarStateControllerImpl statusBarStateControllerImpl = (StatusBarStateControllerImpl) statusBarStateController;
        synchronized (statusBarStateControllerImpl.mListeners) {
            statusBarStateControllerImpl.addListenerInternalLocked(anonymousClass1, 1);
        }
        configurationController.addCallback(this);
        ((UserTrackerImpl) userTracker).addCallback(anonymousClass2, executor);
        float refreshRate = -1.0f;
        if (context.getResources().getInteger(com.android.wm.shell.R.integer.config_keyguardRefreshRate) > -1.0f) {
            Display.Mode[] systemSupportedModes = context.getDisplay().getSystemSupportedModes();
            int length = systemSupportedModes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Display.Mode mode = systemSupportedModes[i];
                if (Math.abs(mode.getRefreshRate() - r10) <= 0.1d) {
                    refreshRate = mode.getRefreshRate();
                    break;
                }
                i++;
            }
        }
        this.mKeyguardPreferredRefreshRate = refreshRate;
        this.mKeyguardMaxRefreshRate = context.getResources().getInteger(com.android.wm.shell.R.integer.config_keyguardMaxRefreshRate);
        this.mTopUiController = topUiController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c9  */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void apply(com.android.systemui.shade.NotificationShadeWindowState r29) {
        /*
            Method dump skipped, instruction units count: 986
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationShadeWindowControllerImpl.apply(com.android.systemui.shade.NotificationShadeWindowState):void");
    }

    public final void applyWindowLayoutParams() {
        WindowManager.LayoutParams layoutParams;
        if (this.mDeferWindowLayoutParams != 0 || (layoutParams = this.mLp) == null || layoutParams.copyFrom(this.mLpChanged) == 0) {
            return;
        }
        Trace.beginSection("updateViewLayout");
        this.mWindowManager.updateViewLayout(this.mWindowRootView, this.mLp);
        Trace.endSection();
    }

    public final void batchApplyWindowLayoutParams(Runnable runnable) {
        this.mDeferWindowLayoutParams++;
        runnable.run();
        this.mDeferWindowLayoutParams--;
        applyWindowLayoutParams();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "NotificationShadeWindowController:", "  mKeyguardMaxRefreshRate="), this.mKeyguardMaxRefreshRate, printWriter, "  mKeyguardPreferredRefreshRate="), this.mKeyguardPreferredRefreshRate, printWriter, "  preferredMinDisplayRefreshRate="), this.mLpChanged.preferredMinDisplayRefreshRate, printWriter, "  preferredMaxDisplayRefreshRate="), this.mLpChanged.preferredMaxDisplayRefreshRate, printWriter, "  mDeferWindowLayoutParams=");
        sbM.append(this.mDeferWindowLayoutParams);
        printWriter.println(sbM.toString());
        printWriter.println(this.mCurrentState);
        WindowRootView windowRootView = this.mWindowRootView;
        if (windowRootView != null && windowRootView.getViewRootImpl() != null) {
            Trace.beginSection("mWindowRootView.dump()");
            this.mWindowRootView.getViewRootImpl().dump("  ", printWriter);
            Trace.endSection();
        }
        Trace.beginSection("Table<State>");
        List list = NotificationShadeWindowState.TABLE_HEADERS;
        RingBuffer ringBuffer = this.mStateBuffer.buffer;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ringBuffer, 10));
        Iterator it = ringBuffer.iterator();
        while (true) {
            RingBuffer.AnonymousClass1 anonymousClass1 = (RingBuffer.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                new DumpsysTableLogger("NotificationShadeWindowController", list, arrayList).printTableData(printWriter);
                Trace.endSection();
                return;
            }
            arrayList.add((List) ((NotificationShadeWindowState) anonymousClass1.next()).asStringList$delegate.getValue());
        }
    }

    public final boolean isExpanded(NotificationShadeWindowState notificationShadeWindowState) {
        int i = notificationShadeWindowState.scrimsVisibility;
        boolean z = (!notificationShadeWindowState.forceWindowCollapsed && (notificationShadeWindowState.isKeyguardShowingAndNotOccluded() || notificationShadeWindowState.panelVisible || notificationShadeWindowState.keyguardFadingAway || notificationShadeWindowState.bouncerShowing || notificationShadeWindowState.headsUpNotificationShowing)) || notificationShadeWindowState.launchingActivityFromNotification;
        if (notificationShadeWindowState.launchingActivityFromNotification && notificationShadeWindowState.forceHideAfterActivityLaunch) {
            z = false;
        }
        boolean z2 = notificationShadeWindowState.forceWindowCollapsed;
        boolean zIsKeyguardShowingAndNotOccluded = notificationShadeWindowState.isKeyguardShowingAndNotOccluded();
        boolean z3 = notificationShadeWindowState.panelVisible;
        boolean z4 = notificationShadeWindowState.keyguardFadingAway;
        boolean z5 = notificationShadeWindowState.bouncerShowing;
        boolean z6 = notificationShadeWindowState.headsUpNotificationShowing;
        boolean z7 = notificationShadeWindowState.scrimsVisibility != 0;
        boolean z8 = notificationShadeWindowState.launchingActivityFromNotification;
        boolean z9 = notificationShadeWindowState.forceHideAfterActivityLaunch;
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", LogLevel.DEBUG, new ShadeWindowLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = String.valueOf(z);
        logMessageImpl.bool1 = z2;
        logMessageImpl.bool2 = zIsKeyguardShowingAndNotOccluded;
        logMessageImpl.bool3 = z3;
        logMessageImpl.bool4 = z4;
        logMessageImpl.int1 = z5 ? 1 : 0;
        logMessageImpl.int2 = z6 ? 1 : 0;
        logMessageImpl.long1 = z7 ? 1L : 0L;
        logMessageImpl.long2 = z8 ? 1L : 0L;
        logMessageImpl.double1 = z9 ? 1.0d : 0.0d;
        logBuffer.commit(logMessageObtain);
        return z;
    }

    public final void notifyStateChangedCallbacks() {
        for (StatusBarWindowCallback statusBarWindowCallback : (List) this.mCallbacks.stream().map(new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda1()).filter(new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda2()).collect(Collectors.toList())) {
            NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
            statusBarWindowCallback.onStateChanged(notificationShadeWindowState.keyguardShowing, notificationShadeWindowState.keyguardOccluded, notificationShadeWindowState.keyguardGoingAway, notificationShadeWindowState.bouncerShowing, notificationShadeWindowState.dozing, notificationShadeWindowState.shadeOrQsExpanded, notificationShadeWindowState.dreaming, notificationShadeWindowState.communalVisible);
        }
    }

    public void onCommunalVisibleChanged(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.communalVisible = zBooleanValue;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        boolean zIsKeyguardScreenRotationAllowed = ((KeyguardStateControllerImpl) this.mKeyguardStateController).isKeyguardScreenRotationAllowed();
        if (this.mLastKeyguardRotationAllowed != zIsKeyguardScreenRotationAllowed) {
            apply(this.mCurrentState);
            this.mLastKeyguardRotationAllowed = zIsKeyguardScreenRotationAllowed;
        }
    }

    public void onIsOnOrGoingToDreamChanged(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.isOnOrGoingToDream = zBooleanValue;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.RemoteInputController.Callback
    public final void onRemoteInputActive(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.remoteInputActive = z;
        apply(notificationShadeWindowState);
    }

    public void onShadeOrQsExpanded(Boolean bool) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.shadeOrQsExpanded != bool.booleanValue()) {
            notificationShadeWindowState.shadeOrQsExpanded = bool.booleanValue();
            apply(notificationShadeWindowState);
            IBinder windowToken = this.mWindowRootView.getWindowToken();
            if (windowToken != null) {
                Executor executor = this.mBackgroundExecutor;
                NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda0 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda0();
                notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = windowToken;
                notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0.f$1 = bool;
                VarHandle.storeStoreFence();
                executor.execute(notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        if (this.mWindowRootView == null) {
            return;
        }
        boolean zSupportsDarkText = this.mColorExtractor.mNeutralColorsLock.supportsDarkText();
        int systemUiVisibility = this.mWindowRootView.getSystemUiVisibility();
        this.mWindowRootView.setSystemUiVisibility(zSupportsDarkText ? systemUiVisibility | 8208 : systemUiVisibility & (-8209));
    }

    public final void registerCallback(StatusBarWindowCallback statusBarWindowCallback) {
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            if (((WeakReference) this.mCallbacks.get(i)).get() == statusBarWindowCallback) {
                return;
            }
        }
        this.mCallbacks.add(new WeakReference(statusBarWindowCallback));
    }

    public final void setForcePluginOpen(Object obj, boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (z) {
            notificationShadeWindowState.forceOpenTokens.add(obj);
        } else {
            notificationShadeWindowState.forceOpenTokens.remove(obj);
        }
        boolean z2 = notificationShadeWindowState.forcePluginOpen;
        boolean z3 = !notificationShadeWindowState.forceOpenTokens.isEmpty();
        notificationShadeWindowState.forcePluginOpen = z3;
        if (z2 != z3) {
            apply(notificationShadeWindowState);
            ShadeTouchableRegionManager$$ExternalSyntheticLambda1 shadeTouchableRegionManager$$ExternalSyntheticLambda1 = this.mForcePluginOpenListener;
            if (shadeTouchableRegionManager$$ExternalSyntheticLambda1 != null) {
                shadeTouchableRegionManager$$ExternalSyntheticLambda1.f$0.updateTouchableRegion();
            }
        }
    }

    public final void setKeyguardFadingAway(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (z && notificationShadeWindowState.forceHideAfterActivityLaunch) {
            return;
        }
        notificationShadeWindowState.keyguardFadingAway = z;
        apply(notificationShadeWindowState);
    }

    public final void setNotificationShadeFocusable(boolean z) {
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", LogLevel.DEBUG, new ShadeWindowLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.notificationShadeFocusable = z;
        apply(notificationShadeWindowState);
    }

    public final void setPanelVisible(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.panelVisible == z && notificationShadeWindowState.notificationShadeFocusable == z) {
            return;
        }
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", LogLevel.DEBUG, new ShadeWindowLogger$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        notificationShadeWindowState.panelVisible = z;
        notificationShadeWindowState.notificationShadeFocusable = z;
        apply(notificationShadeWindowState);
    }
}
