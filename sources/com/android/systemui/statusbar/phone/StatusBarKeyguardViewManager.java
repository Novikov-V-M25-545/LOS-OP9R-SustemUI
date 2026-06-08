package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.ColorStateList;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.TrustGrantFlags;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1;
import com.android.systemui.DejankUtils;
import com.android.systemui.animation.back.FlingOnBackAnimationCallback;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.shared.model.BouncerShowMessageModel;
import com.android.systemui.bouncer.ui.BouncerViewImpl;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.keyguard.shared.model.DismissAction$None;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.TaskbarDelegate;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.kotlin.JavaAdapter;
import dagger.Lazy;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import kotlin.Unit;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarKeyguardViewManager implements RemoteInputController.Callback, StatusBarStateController.StateListener, ConfigurationController.ConfigurationListener, ShadeExpansionListener, NavigationModeController.ModeChangedListener, FoldAodAnimationController.FoldAodAnimationStatus {
    public final ActivityStarter mActivityStarter;
    public ActivityStarter.OnDismissAction mAfterKeyguardGoneAction;
    public final ArrayList mAfterKeyguardGoneRunnables;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public BiometricUnlockController mBiometricUnlockController;
    public boolean mBouncerShowingOverDream;
    public final Set mCallbacks;
    public CentralSurfacesImpl mCentralSurfaces;
    public boolean mCentralSurfacesRegistered;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public final ConfigurationController mConfigurationController;
    public boolean mDismissActionWillAnimateOnKeyguard;
    public final DismissCallbackRegistry mDismissCallbackRegistry;
    public final AnonymousClass3 mDockEventListener;
    public final DockManager mDockManager;
    public boolean mDozing;
    public final DreamOverlayStateController mDreamOverlayStateController;
    public final DelayableExecutor mExecutor;
    public final AnonymousClass1 mExpansionCallback;
    public boolean mFirstUpdate;
    public final FoldAodAnimationController mFoldAodAnimationController;
    public boolean mGesturalNav;
    public boolean mGlobalActionsVisible;
    public boolean mIsBackCallbackRegistered;
    public final JavaAdapter mJavaAdapter;
    public final Lazy mKeyguardDismissActionInteractor;
    public final KeyguardDismissTransitionInteractor mKeyguardDismissTransitionInteractor;
    public Runnable mKeyguardGoneCancelAction;
    public final KeyguardSecurityModel mKeyguardSecurityModel;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateManager;
    public int mLastBiometricMode;
    public boolean mLastBouncerDismissible;
    public boolean mLastDozing;
    public boolean mLastGesturalNav;
    public boolean mLastGlobalActionsVisible;
    public boolean mLastOccluded;
    public boolean mLastPrimaryBouncerIsOrWillBeShowing;
    public boolean mLastPrimaryBouncerShowing;
    public boolean mLastPulsing;
    public boolean mLastRemoteInputActive;
    public boolean mLastScreenOffAnimationPlaying;
    public boolean mLastShowing;
    public final LatencyTracker mLatencyTracker;
    public final AnonymousClass8 mMakeNavigationBarVisibleRunnable;
    public final NavigationModeController mNavigationModeController;
    public View mNotificationContainer;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final AnonymousClass2 mOnBackInvokedCallback;
    public DismissWithActionRequest mPendingWakeupAction;
    public final PrimaryBouncerCallbackInteractor mPrimaryBouncerCallbackInteractor;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public final BouncerViewImpl mPrimaryBouncerView;
    public boolean mPulsing;
    public boolean mRemoteInputActive;
    public boolean mScreenOffAnimationPlaying;
    public boolean mSecureLockDeviceBiometricAuthVisible;
    public boolean mSecureLockDeviceEnabled;
    public final Lazy mSecureLockDeviceInteractor;
    public boolean mSecureLockDeviceUnlockComplete;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final Lazy mShadeController;
    public ShadeLockscreenInteractor mShadeLockscreenInteractor;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    public TaskbarDelegate mTaskbarDelegate;
    public final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public final KeyguardViewMediator.AnonymousClass5 mViewMediatorCallback;
    public Job mListenForCanShowAlternateBouncer = null;
    public float mFraction = -1.0f;
    public boolean mTracking = false;
    public int mAttemptsToShowBouncer = 0;
    public boolean mIsSleeping = false;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback {
        public boolean mPrimaryBouncerAnimating;
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onExpansionChanged(float f) {
            if (this.mPrimaryBouncerAnimating) {
                this.this$0.mCentralSurfaces.setPrimaryBouncerHiddenFraction(f);
            }
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyHidden() {
            this.mPrimaryBouncerAnimating = false;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyShown() {
            this.mPrimaryBouncerAnimating = false;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToHide() {
            this.mPrimaryBouncerAnimating = true;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToShow() {
            this.mPrimaryBouncerAnimating = true;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onVisibilityChanged(boolean z) {
            ViewRootImpl viewRootImpl;
            ViewRootImpl viewRootImpl2;
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            AnonymousClass2 anonymousClass2 = statusBarKeyguardViewManager.mOnBackInvokedCallback;
            statusBarKeyguardViewManager.mBouncerShowingOverDream = z && statusBarKeyguardViewManager.mDreamOverlayStateController.containsState(1);
            if (!z) {
                statusBarKeyguardViewManager.mCentralSurfaces.setPrimaryBouncerHiddenFraction(1.0f);
            }
            if (z) {
                if (statusBarKeyguardViewManager.mIsBackCallbackRegistered || (viewRootImpl2 = statusBarKeyguardViewManager.getViewRootImpl()) == null) {
                    return;
                }
                viewRootImpl2.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, anonymousClass2);
                statusBarKeyguardViewManager.mIsBackCallbackRegistered = true;
                return;
            }
            if (!statusBarKeyguardViewManager.mIsBackCallbackRegistered || (viewRootImpl = statusBarKeyguardViewManager.getViewRootImpl()) == null) {
                return;
            }
            viewRootImpl.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(anonymousClass2);
            statusBarKeyguardViewManager.mIsBackCallbackRegistered = false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements DockManager.DockEventListener {
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onEmergencyCallAction() {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            if (((KeyguardStateControllerImpl) statusBarKeyguardViewManager.mKeyguardStateController).mOccluded) {
                statusBarKeyguardViewManager.reset(true, false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
            statusBarKeyguardViewManager.updateAlternateBouncerShowing((!alternateBouncerInteractor.isVisibleState() || ((Boolean) alternateBouncerInteractor.canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue()) ? false : alternateBouncerInteractor.hide());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ StatusBarKeyguardViewManager this$0;
        public /* synthetic */ boolean val$wasFlingingToDismissKeyguard;

        public /* synthetic */ AnonymousClass6(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    CentralSurfacesImpl centralSurfacesImpl = this.this$0.mCentralSurfaces;
                    centralSurfacesImpl.mStatusBarStateController.mKeyguardRequested = false;
                    centralSurfacesImpl.updateIsKeyguard(false);
                    ((NotificationShadeWindowControllerImpl) this.this$0.mNotificationShadeWindowController).setKeyguardFadingAway(false);
                    if (this.val$wasFlingingToDismissKeyguard) {
                        this.this$0.mCentralSurfaces.finishKeyguardFadingAway();
                    }
                    this.this$0.mViewMediatorCallback.keyguardGone();
                    this.this$0.executeAfterKeyguardGoneAction();
                    break;
                default:
                    ((NotificationShadeWindowControllerImpl) this.this$0.mNotificationShadeWindowController).setKeyguardFadingAway(false);
                    if (this.val$wasFlingingToDismissKeyguard) {
                        this.this$0.mCentralSurfaces.finishKeyguardFadingAway();
                    }
                    StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
                    if (!statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing()) {
                        statusBarKeyguardViewManager.mAfterKeyguardGoneAction = null;
                        statusBarKeyguardViewManager.mDismissActionWillAnimateOnKeyguard = false;
                        Runnable runnable = statusBarKeyguardViewManager.mKeyguardGoneCancelAction;
                        if (runnable != null) {
                            runnable.run();
                            statusBarKeyguardViewManager.mKeyguardGoneCancelAction = null;
                        }
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements Runnable {
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NavigationBarView navigationBarView = this.this$0.mCentralSurfaces.getNavigationBarView();
            if (navigationBarView != null) {
                navigationBarView.setVisibility(0);
            }
            ((NotificationShadeWindowControllerImpl) this.this$0.mNotificationShadeWindowController).mWindowRootView.getWindowInsetsController().show(WindowInsets.Type.navigationBars());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissWithActionRequest {
        public boolean afterKeyguardGone;
        public Runnable cancelAction;
        public ActivityStarter.OnDismissAction dismissAction;
        public String message;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$2] */
    public StatusBarKeyguardViewManager(Context context, KeyguardViewMediator.AnonymousClass5 anonymousClass5, StatusBarStateControllerImpl statusBarStateControllerImpl, ConfigurationController configurationController, KeyguardUpdateMonitor keyguardUpdateMonitor, DreamOverlayStateController dreamOverlayStateController, NavigationModeController navigationModeController, DockManager dockManager, NotificationShadeWindowController notificationShadeWindowController, KeyguardStateController keyguardStateController, Optional optional, Lazy lazy, LatencyTracker latencyTracker, KeyguardSecurityModel keyguardSecurityModel, PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, BouncerViewImpl bouncerViewImpl, AlternateBouncerInteractor alternateBouncerInteractor, ActivityStarter activityStarter, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, Lazy lazy2, SelectedUserInteractor selectedUserInteractor, JavaAdapter javaAdapter, Lazy lazy3, StatusBarKeyguardViewManagerInteractor statusBarKeyguardViewManagerInteractor, DelayableExecutor delayableExecutor, Lazy lazy4, DismissCallbackRegistry dismissCallbackRegistry, CommunalSceneInteractor communalSceneInteractor, Lazy lazy5) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExpansionCallback = anonymousClass1;
        this.mOnBackInvokedCallback = new FlingOnBackAnimationCallback() { // from class: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.2
            {
                Interpolator interpolator = Interpolators.BACK_GESTURE;
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackCancelledCompat() {
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardSecurityContainer) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate().$securityContainerController.mView).mBackCallback.onBackCancelled();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackInvokedCompat() {
                StatusBarKeyguardViewManager.this.onBackPressed();
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardSecurityContainer) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate().$securityContainerController.mView).mBackCallback.getClass();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackProgressedCompat(BackEvent backEvent) {
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardSecurityContainer) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate().$securityContainerController.mView).mBackCallback.onBackProgressed(backEvent);
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackStartedCompat(BackEvent backEvent) {
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardSecurityContainer) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate().$securityContainerController.mView).mBackCallback.onBackStarted(backEvent);
            }
        };
        this.mIsBackCallbackRegistered = false;
        this.mDockEventListener = new AnonymousClass3();
        this.mGlobalActionsVisible = false;
        this.mLastGlobalActionsVisible = false;
        this.mFirstUpdate = true;
        this.mCallbacks = new HashSet();
        this.mSecureLockDeviceBiometricAuthVisible = false;
        this.mSecureLockDeviceEnabled = false;
        this.mSecureLockDeviceUnlockComplete = false;
        this.mAfterKeyguardGoneRunnables = new ArrayList();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = anonymousClass4;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMakeNavigationBarVisibleRunnable = anonymousClass8;
        this.mExecutor = delayableExecutor;
        this.mViewMediatorCallback = anonymousClass5;
        this.mConfigurationController = configurationController;
        this.mNavigationModeController = navigationModeController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mDreamOverlayStateController = dreamOverlayStateController;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardUpdateManager = keyguardUpdateMonitor;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        this.mDockManager = dockManager;
        this.mShadeController = lazy;
        this.mLatencyTracker = latencyTracker;
        this.mKeyguardSecurityModel = keyguardSecurityModel;
        this.mPrimaryBouncerCallbackInteractor = primaryBouncerCallbackInteractor;
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mPrimaryBouncerView = bouncerViewImpl;
        this.mFoldAodAnimationController = (FoldAodAnimationController) optional.map(new DozeParameters$$ExternalSyntheticLambda0()).orElse(null);
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mActivityStarter = activityStarter;
        this.mKeyguardDismissTransitionInteractor = keyguardDismissTransitionInteractor;
        this.mKeyguardDismissActionInteractor = lazy2;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mDismissCallbackRegistry = dismissCallbackRegistry;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        this.mSecureLockDeviceInteractor = lazy5;
    }

    public void consumeFromAlternateBouncerTransitionSteps(TransitionStep transitionStep) {
        hideAlternateBouncer(false);
    }

    public void consumeKeyguardAuthenticatedBiometricsHandled(Unit unit) {
        if (this.mAlternateBouncerInteractor.isVisibleState()) {
            hideAlternateBouncer(false);
        }
    }

    public final void dismissWithAction(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        int i;
        Runnable runnable2;
        AlternateBouncerInteractor alternateBouncerInteractor = this.mAlternateBouncerInteractor;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        if (keyguardStateControllerImpl.mShowing) {
            try {
                Trace.beginSection("StatusBarKeyguardViewManager#dismissWithAction");
                DismissWithActionRequest dismissWithActionRequest = this.mPendingWakeupAction;
                this.mPendingWakeupAction = null;
                if (dismissWithActionRequest != null && (runnable2 = dismissWithActionRequest.cancelAction) != null) {
                    runnable2.run();
                }
                if (this.mDozing && (i = this.mBiometricUnlockController.mMode) != 1 && i != 2) {
                    DismissWithActionRequest dismissWithActionRequest2 = new DismissWithActionRequest();
                    dismissWithActionRequest2.dismissAction = onDismissAction;
                    dismissWithActionRequest2.cancelAction = runnable;
                    dismissWithActionRequest2.afterKeyguardGone = z;
                    dismissWithActionRequest2.message = str;
                    VarHandle.storeStoreFence();
                    this.mPendingWakeupAction = dismissWithActionRequest2;
                    return;
                }
                this.mAfterKeyguardGoneAction = onDismissAction;
                this.mKeyguardGoneCancelAction = runnable;
                this.mDismissActionWillAnimateOnKeyguard = onDismissAction != null && onDismissAction.willRunAnimationOnKeyguard();
                boolean zBooleanValue = ((Boolean) alternateBouncerInteractor.canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue();
                PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
                if (zBooleanValue) {
                    if (!z) {
                        primaryBouncerInteractor.setDismissAction(this.mAfterKeyguardGoneAction, this.mKeyguardGoneCancelAction);
                        this.mAfterKeyguardGoneAction = null;
                        this.mKeyguardGoneCancelAction = null;
                    }
                    Log.d("StatusBarKeyguardViewManager", "dismissWithAction:alternateBouncer.forceShow()");
                    alternateBouncerInteractor.bouncerRepository.setAlternateVisible(true);
                    updateAlternateBouncerShowing(alternateBouncerInteractor.isVisibleState());
                    setKeyguardMessage(str, null);
                    return;
                }
                this.mViewMediatorCallback.this$0.mCustomMessage = str;
                if (z) {
                    primaryBouncerInteractor.show("StatusBarKeyguardViewManager#dismissWithAction, afterKeyguardGone", true);
                } else {
                    primaryBouncerInteractor.setDismissAction(this.mAfterKeyguardGoneAction, this.mKeyguardGoneCancelAction);
                    primaryBouncerInteractor.show("StatusBarKeyguardViewManager#dismissWithAction", true);
                    this.mAfterKeyguardGoneAction = null;
                    this.mKeyguardGoneCancelAction = null;
                }
            } finally {
                Trace.endSection();
            }
        } else {
            Log.w("StatusBarKeyguardViewManager", "Ignoring request to dismiss, dumping state: ");
            StringWriter stringWriter = new StringWriter();
            keyguardStateControllerImpl.dump(new PrintWriter(stringWriter), null);
            Log.w("StatusBarKeyguardViewManager", stringWriter.toString());
        }
        updateStates();
    }

    public final void executeAfterKeyguardGoneAction() {
        ActivityStarter.OnDismissAction onDismissAction = this.mAfterKeyguardGoneAction;
        if (onDismissAction != null) {
            onDismissAction.onDismiss();
            this.mAfterKeyguardGoneAction = null;
        }
        this.mKeyguardGoneCancelAction = null;
        this.mDismissActionWillAnimateOnKeyguard = false;
        for (int i = 0; i < this.mAfterKeyguardGoneRunnables.size(); i++) {
            ((Runnable) this.mAfterKeyguardGoneRunnables.get(i)).run();
        }
        this.mAfterKeyguardGoneRunnables.clear();
    }

    public final ViewRootImpl getViewRootImpl() {
        WindowRootView windowRootView = ((NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController).mWindowRootView;
        if (windowRootView != null) {
            return windowRootView.getViewRootImpl();
        }
        return null;
    }

    public final void hide(long j, long j2) {
        Trace.beginSection("StatusBarKeyguardViewManager#hide");
        NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
        DejankUtils.notifyRendererOfExpensiveFrame(notificationShadeWindowControllerImpl.mWindowRootView, "StatusBarKeyguardViewManager#hide");
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        int i = 0;
        keyguardStateControllerImpl.notifyKeyguardState(false, keyguardStateControllerImpl.mOccluded);
        launchPendingWakeupAction();
        long j3 = this.mKeyguardUpdateManager.mNeedsSlowUnlockTransition ? 2000L : j2;
        long jMax = Math.max(0L, (j - 48) - SystemClock.uptimeMillis());
        boolean z = keyguardStateControllerImpl.mFlingingToDismissKeyguard;
        int i2 = 1;
        if (z) {
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(i);
            anonymousClass6.this$0 = this;
            anonymousClass6.val$wasFlingingToDismissKeyguard = z;
            VarHandle.storeStoreFence();
            AnonymousClass6 anonymousClass62 = new AnonymousClass6(i2);
            anonymousClass62.this$0 = this;
            anonymousClass62.val$wasFlingingToDismissKeyguard = z;
            VarHandle.storeStoreFence();
            centralSurfacesImpl.mMessageRouter.cancelMessages(1003);
            centralSurfacesImpl.mLaunchTransitionEndRunnable = anonymousClass6;
            centralSurfacesImpl.mLaunchTransitionCancelRunnable = anonymousClass62;
            KeyguardStateControllerImpl keyguardStateControllerImpl2 = (KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController;
            keyguardStateControllerImpl2.mLaunchTransitionFadingAway = true;
            keyguardStateControllerImpl2.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(6));
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl2 = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl2.mCurrentState;
            notificationShadeWindowState.keyguardShowing = false;
            notificationShadeWindowControllerImpl2.apply(notificationShadeWindowState);
            ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).setKeyguardFadingAway(true);
            hideBouncer(true);
            updateStates();
            centralSurfacesImpl.updateScrimController();
            ShadeSurface shadeSurface = centralSurfacesImpl.mShadeSurface;
            shadeSurface.resetAlpha();
            CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4 = new CentralSurfacesImpl$$ExternalSyntheticLambda4(i2);
            centralSurfacesImpl$$ExternalSyntheticLambda4.f$0 = centralSurfacesImpl;
            VarHandle.storeStoreFence();
            shadeSurface.fadeOut(centralSurfacesImpl$$ExternalSyntheticLambda4);
            centralSurfacesImpl.mCommandQueue.appTransitionStarting(centralSurfacesImpl.mDisplayId, SystemClock.uptimeMillis(), 120L, true);
        } else {
            executeAfterKeyguardGoneAction();
            CentralSurfacesImpl centralSurfacesImpl2 = this.mCentralSurfaces;
            centralSurfacesImpl2.mCommandQueue.appTransitionStarting(centralSurfacesImpl2.mDisplayId, (j + j3) - 120, 120L, true);
            centralSurfacesImpl2.mCommandQueue.recomputeDisableFlags(centralSurfacesImpl2.mDisplayId, j3 > 0);
            centralSurfacesImpl2.mCommandQueue.appTransitionStarting(centralSurfacesImpl2.mDisplayId, j - 120, 120L, true);
            KeyguardStateControllerImpl keyguardStateControllerImpl3 = (KeyguardStateControllerImpl) centralSurfacesImpl2.mKeyguardStateController;
            keyguardStateControllerImpl3.mKeyguardFadingAwayDelay = jMax;
            keyguardStateControllerImpl3.mKeyguardFadingAwayDuration = j3;
            if (!keyguardStateControllerImpl3.mKeyguardFadingAway) {
                TrackTracer.instantForGroup(1, "keyguard", "FadingAway");
                keyguardStateControllerImpl3.mKeyguardFadingAway = true;
                keyguardStateControllerImpl3.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(0));
            }
            BiometricUnlockController biometricUnlockController = this.mBiometricUnlockController;
            Handler handler = biometricUnlockController.mHandler;
            BiometricUnlockController.AnonymousClass1 anonymousClass1 = new BiometricUnlockController.AnonymousClass1(i2);
            anonymousClass1.this$0 = biometricUnlockController;
            VarHandle.storeStoreFence();
            handler.postDelayed(anonymousClass1, 96L);
            hideBouncer(true);
            if (this.mStatusBarStateController.mLeaveOpenOnKeyguardHide) {
                CentralSurfacesImpl centralSurfacesImpl3 = this.mCentralSurfaces;
                centralSurfacesImpl3.mStatusBarStateController.mKeyguardRequested = false;
                centralSurfacesImpl3.updateIsKeyguard(false);
                this.mCentralSurfaces.finishKeyguardFadingAway();
                BiometricUnlockController biometricUnlockController2 = this.mBiometricUnlockController;
                if (biometricUnlockController2.isWakeAndUnlock()) {
                    biometricUnlockController2.mFadedAwayAfterWakeAndUnlock = true;
                }
                biometricUnlockController2.resetMode();
            } else {
                notificationShadeWindowControllerImpl.setKeyguardFadingAway(true);
                if (this.mBiometricUnlockController.isWakeAndUnlock() && this.mLatencyTracker.isEnabled()) {
                    this.mLatencyTracker.onActionEnd(this.mBiometricUnlockController.mBiometricType == BiometricSourceType.FACE ? 7 : 2);
                }
                CentralSurfacesImpl centralSurfacesImpl4 = this.mCentralSurfaces;
                centralSurfacesImpl4.mStatusBarStateController.mKeyguardRequested = false;
                centralSurfacesImpl4.updateIsKeyguard(false);
                this.mCentralSurfaces.updateScrimController();
            }
            updateStates();
            NotificationShadeWindowState notificationShadeWindowState2 = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState2.keyguardShowing = false;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState2);
            this.mViewMediatorCallback.keyguardGone();
        }
        SysUiStatsLog.write(62, 1);
        Trace.endSection();
    }

    public final void hideAlternateBouncer(boolean z) {
        KeyguardRepositoryImpl keyguardRepositoryImpl = ((KeyguardDismissActionInteractor) this.mKeyguardDismissActionInteractor.get()).repository;
        DismissAction$None dismissAction$None = DismissAction$None.INSTANCE;
        keyguardRepositoryImpl.getClass();
        DismissAction$None dismissAction$None2 = DismissAction$None.INSTANCE;
        StateFlowImpl stateFlowImpl = keyguardRepositoryImpl._dismissAction;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, dismissAction$None2);
        updateAlternateBouncerShowing(this.mAlternateBouncerInteractor.hide() && z);
    }

    public void hideBouncer(boolean z) {
        Runnable runnable;
        this.mPrimaryBouncerInteractor.hide();
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && !primaryBouncerIsOrWillBeShowing()) {
            this.mAfterKeyguardGoneAction = null;
            this.mDismissActionWillAnimateOnKeyguard = false;
            Runnable runnable2 = this.mKeyguardGoneCancelAction;
            if (runnable2 != null) {
                runnable2.run();
                this.mKeyguardGoneCancelAction = null;
            }
        }
        DismissWithActionRequest dismissWithActionRequest = this.mPendingWakeupAction;
        this.mPendingWakeupAction = null;
        if (dismissWithActionRequest == null || (runnable = dismissWithActionRequest.cancelAction) == null) {
            return;
        }
        runnable.run();
    }

    public final boolean isBouncerShowing() {
        return this.mPrimaryBouncerInteractor.isFullyShowing() || this.mAlternateBouncerInteractor.isVisibleState();
    }

    public final boolean isNavBarVisible() {
        BiometricUnlockController biometricUnlockController = this.mBiometricUnlockController;
        boolean z = biometricUnlockController != null && biometricUnlockController.mMode == 2;
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        keyguardStateController.getClass();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        boolean z2 = keyguardStateControllerImpl.mShowing && !keyguardStateControllerImpl.mOccluded;
        boolean z3 = this.mDozing;
        return !(z2 || (z3 && !z) || this.mScreenOffAnimationPlaying) || this.mPrimaryBouncerInteractor.isFullyShowing() || this.mRemoteInputActive || (((z2 && !z3 && !this.mScreenOffAnimationPlaying) || this.mPulsing) && this.mGesturalNav) || this.mGlobalActionsVisible;
    }

    public final boolean isPrimaryBouncerInTransit() {
        KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.mPrimaryBouncerInteractor.repository;
        ReadonlyStateFlow readonlyStateFlow = keyguardBouncerRepositoryImpl.primaryBouncerShowingSoon;
        ReadonlyStateFlow readonlyStateFlow2 = keyguardBouncerRepositoryImpl.panelExpansionAmount;
        if (((Boolean) readonlyStateFlow.$$delegate_0.getValue()).booleanValue()) {
            return true;
        }
        return (((Number) readonlyStateFlow2.$$delegate_0.getValue()).floatValue() == 1.0f || ((Number) readonlyStateFlow2.$$delegate_0.getValue()).floatValue() == 0.0f) ? false : true;
    }

    public final void launchPendingWakeupAction() {
        DismissWithActionRequest dismissWithActionRequest = this.mPendingWakeupAction;
        this.mPendingWakeupAction = null;
        if (dismissWithActionRequest != null) {
            ActivityStarter.OnDismissAction onDismissAction = dismissWithActionRequest.dismissAction;
            if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
                dismissWithAction(onDismissAction, dismissWithActionRequest.cancelAction, dismissWithActionRequest.afterKeyguardGone, dismissWithActionRequest.message);
            } else if (onDismissAction != null) {
                onDismissAction.onDismiss();
            }
        }
    }

    public final boolean needsFullscreenBouncer() {
        KeyguardSecurityModel.SecurityMode securityMode = this.mKeyguardSecurityModel.getSecurityMode(this.mSelectedUserInteractor.getSelectedUserId());
        return securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk;
    }

    public final void notifyKeyguardAuthenticated(boolean z) {
        if (this.mSecureLockDeviceEnabled) {
            return;
        }
        KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.mPrimaryBouncerInteractor.repository;
        keyguardBouncerRepositoryImpl._keyguardAuthenticatedBiometrics.setValue(Boolean.valueOf(z));
        if (this.mAlternateBouncerInteractor.isVisibleState()) {
            executeAfterKeyguardGoneAction();
        }
    }

    public void notifySecureLockDeviceBiometricAuthVisibilityChange(boolean z) {
        if (!this.mSecureLockDeviceUnlockComplete && this.mSecureLockDeviceBiometricAuthVisible && !z) {
            reset(true, false);
        }
        this.mSecureLockDeviceBiometricAuthVisible = z;
    }

    public void notifySecureLockDeviceEnabledChange(boolean z) {
        this.mSecureLockDeviceEnabled = z;
    }

    public final void onBackPressed() {
        PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
        if (primaryBouncerInteractor.isFullyShowing()) {
            if (this.mSecureLockDeviceEnabled && this.mSecureLockDeviceBiometricAuthVisible) {
                ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).onBiometricAuthUiHidden();
            }
            StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
            statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = false;
            boolean z = isBouncerShowing() && (this.mDreamOverlayStateController.containsState(1) || ((Boolean) this.mCommunalSceneInteractor.isIdleOnCommunal.$$delegate_0.getValue()).booleanValue());
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            centralSurfacesImpl.releaseGestureWakeLock();
            ((CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get()).mKeyguardBypassController.launchingAffordance = false;
            if (z || (((Boolean) primaryBouncerInteractor.repository.primaryBouncerScrimmed.$$delegate_0.getValue()).booleanValue() && !needsFullscreenBouncer())) {
                hideBouncer(false);
                updateStates();
                return;
            }
            boolean z2 = this.mCentralSurfaces.mScrimController.mState == ScrimState.BOUNCER_SCRIMMED;
            reset(z2, false);
            if (z2) {
                statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = false;
            } else {
                this.mShadeLockscreenInteractor.expandToNotifications();
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        hideBouncer(true);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        if (this.mDozing != z) {
            this.mDozing = z;
            if (z || needsFullscreenBouncer() || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded) {
                reset(z, false);
            }
            updateStates();
            if (z) {
                return;
            }
            launchPendingWakeupAction();
        }
    }

    @Override // com.android.systemui.unfold.FoldAodAnimationController.FoldAodAnimationStatus
    public final void onFoldToAodAnimationChanged() {
        FoldAodAnimationController foldAodAnimationController = this.mFoldAodAnimationController;
        if (foldAodAnimationController != null) {
            this.mScreenOffAnimationPlaying = foldAodAnimationController.shouldPlayAnimation;
        }
    }

    public void onFullyUnlockedAndReadyToDismissInSecureLockDevice(boolean z) {
        this.mSecureLockDeviceUnlockComplete = z;
        if (z) {
            KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.mPrimaryBouncerInteractor.repository;
            keyguardBouncerRepositoryImpl._keyguardAuthenticatedBiometrics.setValue(Boolean.TRUE);
            KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor = this.mKeyguardDismissTransitionInteractor;
            keyguardDismissTransitionInteractor.getClass();
            KeyguardDismissTransitionInteractor.startDismissKeyguardTransition$default(keyguardDismissTransitionInteractor, "SBKVM#onSecureLockDeviceBiometricAuthComplete");
        }
    }

    public final void onKeyguardFadedAway() {
        View view = this.mNotificationContainer;
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda1 statusBarKeyguardViewManager$$ExternalSyntheticLambda1 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda1(1);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.postDelayed(statusBarKeyguardViewManager$$ExternalSyntheticLambda1, 100L);
        this.mShadeLockscreenInteractor.resetViewGroupFade();
        this.mCentralSurfaces.finishKeyguardFadingAway();
        BiometricUnlockController biometricUnlockController = this.mBiometricUnlockController;
        if (biometricUnlockController.isWakeAndUnlock()) {
            biometricUnlockController.mFadedAwayAfterWakeAndUnlock = true;
        }
        biometricUnlockController.resetMode();
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        boolean zIsGesturalMode = QuickStepContract.isGesturalMode(i);
        if (zIsGesturalMode != this.mGesturalNav) {
            this.mGesturalNav = zIsGesturalMode;
            updateStates();
        }
    }

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        float f = shadeExpansionChangeEvent.fraction;
        boolean z = shadeExpansionChangeEvent.tracking;
        if (this.mFraction == f && this.mTracking == z) {
            return;
        }
        this.mFraction = f;
        this.mTracking = z;
        boolean z2 = this.mDreamOverlayStateController.containsState(1) && (this.mShadeLockscreenInteractor.isExpanded() || ((ShadeController) this.mShadeController.get()).isExpandingOrCollapsing());
        boolean z3 = f != 1.0f && z;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        boolean z4 = keyguardStateControllerImpl.mShowing;
        PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
        if (z4 && !primaryBouncerIsOrWillBeShowing() && !keyguardStateControllerImpl.mKeyguardGoingAway && z3 && !z2 && !keyguardStateControllerImpl.mOccluded && !keyguardStateControllerImpl.mCanDismissLockScreen && !primaryBouncerInteractor.repository.isPrimaryBouncerStartingDisappearAnimation() && this.mStatusBarStateController.mState != 2) {
            primaryBouncerInteractor.show("StatusBarKeyguardViewManager#onPanelExpansionChanged", false);
        }
        if (primaryBouncerIsOrWillBeShowing()) {
            if (keyguardStateControllerImpl.mShowing) {
                primaryBouncerInteractor.setPanelExpansion(f);
            } else {
                primaryBouncerInteractor.setPanelExpansion(1.0f);
            }
        }
    }

    @Override // com.android.systemui.statusbar.RemoteInputController.Callback
    public final void onRemoteInputActive(boolean z) {
        this.mRemoteInputActive = z;
        updateStates();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        StateFlowImpl stateFlowImpl = this.mPrimaryBouncerInteractor.repository._resourceUpdateRequests;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    public final boolean primaryBouncerIsOrWillBeShowing() {
        return isBouncerShowing() || isPrimaryBouncerInTransit();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean primaryBouncerNeedsScrimming() {
        /*
            r4 = this;
            com.android.systemui.statusbar.policy.KeyguardStateController r0 = r4.mKeyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r0 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r0
            boolean r0 = r0.mOccluded
            r1 = 1
            if (r0 == 0) goto L11
            com.android.systemui.dreams.DreamOverlayStateController r0 = r4.mDreamOverlayStateController
            boolean r0 = r0.containsState(r1)
            if (r0 == 0) goto L3f
        L11:
            com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r0 = r4.mPrimaryBouncerInteractor
            com.android.systemui.bouncer.ui.BouncerViewImpl r2 = r0.primaryBouncerView
            com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1 r2 = r2.getDelegate()
            if (r2 == 0) goto L26
            com.android.keyguard.KeyguardSecurityContainerController r2 = r2.$securityContainerController
            com.android.systemui.plugins.ActivityStarter$OnDismissAction r3 = r2.mDismissAction
            if (r3 != 0) goto L3f
            java.lang.Runnable r2 = r2.mCancelAction
            if (r2 == 0) goto L26
            goto L3f
        L26:
            boolean r2 = r0.isFullyShowing()
            if (r2 == 0) goto L40
            com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl r0 = r0.repository
            kotlinx.coroutines.flow.ReadonlyStateFlow r0 = r0.primaryBouncerScrimmed
            kotlinx.coroutines.flow.StateFlow r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3f
            goto L40
        L3f:
            return r1
        L40:
            com.android.systemui.bouncer.ui.BouncerViewImpl r4 = r4.mPrimaryBouncerView
            com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1 r0 = r4.getDelegate()
            if (r0 == 0) goto L59
            com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1 r4 = r4.getDelegate()
            com.android.keyguard.KeyguardSecurityContainerController r4 = r4.$securityContainerController
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r4 = r4.mCurrentSecurityMode
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r0 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SimPin
            if (r4 == r0) goto L58
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r0 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SimPuk
            if (r4 != r0) goto L59
        L58:
            return r1
        L59:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.primaryBouncerNeedsScrimming():boolean");
    }

    public final void reset(boolean z, boolean z2) {
        if (z && this.mSecureLockDeviceEnabled) {
            ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).onBiometricAuthUiHidden();
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        if (keyguardStateControllerImpl.mShowing) {
            PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
            if (primaryBouncerInteractor.repository.isPrimaryBouncerStartingDisappearAnimation()) {
                return;
            }
            boolean z3 = keyguardStateControllerImpl.mOccluded;
            this.mShadeLockscreenInteractor.resetViews(!z3);
            if (!z3 || this.mDozing) {
                showBouncerOrKeyguard(z, "reset", z2);
            } else {
                CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
                centralSurfacesImpl.mStatusBarStateController.mKeyguardRequested = false;
                centralSurfacesImpl.updateIsKeyguard(false);
                if (z || needsFullscreenBouncer()) {
                    hideBouncer(false);
                }
            }
            if (z && isBouncerShowing()) {
                hideAlternateBouncer(true);
                this.mDismissCallbackRegistry.notifyDismissCancelled();
                primaryBouncerInteractor.setDismissAction(null, null);
            }
            this.mKeyguardUpdateManager.mHandler.obtainMessage(312).sendToTarget();
            updateStates();
        }
    }

    public void setAttemptsToShowBouncer(int i) {
        this.mAttemptsToShowBouncer = i;
    }

    public final void setKeyguardMessage(String str, ColorStateList colorStateList) {
        if (this.mAlternateBouncerInteractor.isVisibleState()) {
            return;
        }
        KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.mPrimaryBouncerInteractor.repository;
        BouncerShowMessageModel bouncerShowMessageModel = new BouncerShowMessageModel();
        bouncerShowMessageModel.message = str;
        bouncerShowMessageModel.colorStateList = colorStateList;
        VarHandle.storeStoreFence();
        keyguardBouncerRepositoryImpl._showMessage.setValue(bouncerShowMessageModel);
    }

    public final void setOccluded(boolean z, boolean z2) {
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        boolean z3 = keyguardStateControllerImpl.mOccluded;
        int i = 0;
        boolean z4 = !z3 && z;
        boolean z5 = z3 && !z;
        keyguardStateControllerImpl.notifyKeyguardState(keyguardStateControllerImpl.mShowing, z);
        updateStates();
        boolean z6 = keyguardStateControllerImpl.mShowing;
        keyguardStateController.getClass();
        if (z6 && z4) {
            SysUiStatsLog.write(62, 3);
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            if (centralSurfacesImpl.mIsLaunchingActivityOverLockscreen) {
                StatusBarKeyguardViewManager$$ExternalSyntheticLambda1 statusBarKeyguardViewManager$$ExternalSyntheticLambda1 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda1(i);
                statusBarKeyguardViewManager$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                if (centralSurfacesImpl.mDismissingShadeForActivityLaunch) {
                    ((BaseShadeControllerImpl) ((ShadeController) this.mShadeController.get())).postCollapseActions.add(statusBarKeyguardViewManager$$ExternalSyntheticLambda1);
                    return;
                } else {
                    statusBarKeyguardViewManager$$ExternalSyntheticLambda1.run();
                    return;
                }
            }
        } else if (z6 && z5) {
            SysUiStatsLog.write(62, 2);
        }
        if (this.mDozing || ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway) {
            return;
        }
        reset(z4, false);
    }

    public final void show$5() {
        Trace.beginSection("StatusBarKeyguardViewManager#show");
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController;
        NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
        notificationShadeWindowState.keyguardShowing = true;
        notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.notifyKeyguardState(true, keyguardStateControllerImpl.mOccluded);
        reset(true, false);
        SysUiStatsLog.write(62, 2);
        Trace.endSection();
    }

    public final void showBouncerOrKeyguard(boolean z, String str, boolean z2) {
        if (!needsFullscreenBouncer() || this.mDozing || this.mIsSleeping) {
            this.mCentralSurfaces.showKeyguard();
            if (z) {
                hideBouncer(false);
            }
        } else {
            PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
            if (primaryBouncerInteractor.isFullyShowing()) {
                if (!z2) {
                    Log.i("StatusBarKeyguardViewManager", "Sim bouncer is already showing, issuing a refresh");
                    primaryBouncerInteractor.show(str, true);
                }
            } else if (primaryBouncerInteractor.show(str, true)) {
                this.mAttemptsToShowBouncer = 0;
                CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
                centralSurfacesImpl.mStatusBarStateController.mKeyguardRequested = false;
                centralSurfacesImpl.updateIsKeyguard(false);
            } else {
                int i = this.mAttemptsToShowBouncer;
                if (i > 6) {
                    this.mAttemptsToShowBouncer = 0;
                    Log.e("StatusBarKeyguardViewManager", "Too many failed attempts to show bouncer, showing keyguard instead");
                    this.mCentralSurfaces.showKeyguard();
                } else {
                    this.mAttemptsToShowBouncer = i + 1;
                    StatusBarKeyguardViewManager$$ExternalSyntheticLambda0 statusBarKeyguardViewManager$$ExternalSyntheticLambda0 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda0();
                    statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$0 = this;
                    statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$1 = z;
                    statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$2 = z2;
                    statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$3 = str;
                    VarHandle.storeStoreFence();
                    this.mExecutor.executeDelayed(statusBarKeyguardViewManager$$ExternalSyntheticLambda0, 500L);
                }
            }
        }
        updateStates();
    }

    public final void showPrimaryBouncer(String str, boolean z) {
        hideAlternateBouncer(false);
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && !isBouncerShowing()) {
            this.mPrimaryBouncerInteractor.show(str, z);
        }
        updateStates();
    }

    public final void startPreHideAnimation(KeyguardViewMediator.OnHideAnimationFinished onHideAnimationFinished) {
        PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
        if (primaryBouncerInteractor.isFullyShowing()) {
            if (primaryBouncerInteractor.willRunDismissFromKeyguard()) {
                onHideAnimationFinished.run();
            } else {
                primaryBouncerInteractor.repository.primaryBouncerStartingDisappearAnimation.tryEmit(onHideAnimationFinished);
            }
            if (this.mDismissActionWillAnimateOnKeyguard) {
                updateStates();
            }
        } else {
            onHideAnimationFinished.run();
        }
        this.mShadeLockscreenInteractor.blockExpansionForCurrentTouch();
    }

    public final void updateAlternateBouncerShowing(boolean z) {
        if (this.mCentralSurfacesRegistered) {
            boolean zIsVisibleState = this.mAlternateBouncerInteractor.isVisibleState();
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateManager;
            keyguardUpdateMonitor.mAlternateBouncerShowing = zIsVisibleState;
            if (zIsVisibleState) {
                keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT, "alternateBouncer");
            }
            keyguardUpdateMonitor.updateFingerprintListeningState(2);
            if (z) {
                this.mCentralSurfaces.updateScrimController();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void updateStates() {
        long j;
        long j2;
        TaskbarDelegate taskbarDelegate;
        KeyguardSecurityModel.SecurityMode securityMode;
        if (this.mCentralSurfacesRegistered) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
            boolean z = keyguardStateControllerImpl.mShowing;
            boolean z2 = keyguardStateControllerImpl.mOccluded;
            PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
            boolean zIsFullyShowing = primaryBouncerInteractor.isFullyShowing();
            KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = primaryBouncerInteractor.repository;
            boolean zPrimaryBouncerIsOrWillBeShowing = primaryBouncerIsOrWillBeShowing();
            BouncerViewImpl bouncerViewImpl = this.mPrimaryBouncerView;
            boolean z3 = bouncerViewImpl.getDelegate() != null && ((securityMode = bouncerViewImpl.getDelegate().$securityContainerController.mCurrentSecurityMode) == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk);
            boolean z4 = !z3;
            boolean z5 = this.mRemoteInputActive;
            if (((z3 && z && !z5) ? false : true) != (this.mLastBouncerDismissible || !this.mLastShowing || this.mLastRemoteInputActive) || this.mFirstUpdate) {
                if (z3 && z && !z5) {
                    StateFlowImpl stateFlowImpl = keyguardBouncerRepositoryImpl._isBackButtonEnabled;
                    Boolean bool = Boolean.FALSE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                } else {
                    StateFlowImpl stateFlowImpl2 = keyguardBouncerRepositoryImpl._isBackButtonEnabled;
                    Boolean bool2 = Boolean.TRUE;
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, bool2);
                }
            }
            boolean zIsNavBarVisible = isNavBarVisible();
            ?? r7 = this.mLastShowing && !this.mLastOccluded;
            boolean z6 = this.mLastDozing;
            boolean z7 = !(r7 == true || (z6 && this.mLastBiometricMode != 2) == true || this.mLastScreenOffAnimationPlaying) || this.mLastPrimaryBouncerShowing || this.mLastRemoteInputActive || (((r7 != false && !z6 && !this.mLastScreenOffAnimationPlaying) || this.mLastPulsing) && this.mLastGesturalNav) == true || this.mLastGlobalActionsVisible;
            NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
            if ((zIsNavBarVisible != z7 || this.mFirstUpdate) && (this.mCentralSurfaces.getNavigationBarView() != null || ((taskbarDelegate = this.mTaskbarDelegate) != null && taskbarDelegate.mInitialized))) {
                AnonymousClass8 anonymousClass8 = this.mMakeNavigationBarVisibleRunnable;
                if (zIsNavBarVisible) {
                    if (keyguardStateControllerImpl.mKeyguardFadingAway) {
                        j = 0;
                        j2 = keyguardStateControllerImpl.mKeyguardFadingAwayDelay;
                    } else {
                        j = 0;
                        j2 = isBouncerShowing() ? 320L : 0L;
                    }
                    if (j2 == j) {
                        anonymousClass8.run();
                    } else {
                        this.mNotificationContainer.postOnAnimationDelayed(anonymousClass8, j2);
                    }
                } else {
                    this.mNotificationContainer.removeCallbacks(anonymousClass8);
                    ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).mWindowRootView.getWindowInsetsController().hide(WindowInsets.Type.navigationBars());
                }
            }
            ?? r1 = zIsFullyShowing != this.mLastPrimaryBouncerShowing;
            this.mLastPrimaryBouncerShowing = zIsFullyShowing;
            if (r1 != false || this.mFirstUpdate) {
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState.bouncerShowing = zIsFullyShowing;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
                centralSurfacesImpl.mBouncerShowing = zIsFullyShowing;
                centralSurfacesImpl.mKeyguardBypassController.bouncerShowing = zIsFullyShowing;
                centralSurfacesImpl.mPulseExpansionHandler.bouncerShowing = zIsFullyShowing;
                centralSurfacesImpl.setBouncerShowingForStatusBarComponents(zIsFullyShowing);
                StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = centralSurfacesImpl.mStatusBarHideIconsForBouncerManager;
                statusBarHideIconsForBouncerManager.bouncerShowing = zIsFullyShowing;
                statusBarHideIconsForBouncerManager.updateHideIconsForBouncer(true);
                centralSurfacesImpl.mCommandQueue.recomputeDisableFlags(centralSurfacesImpl.mDisplayId, true);
                if (centralSurfacesImpl.mBouncerShowing) {
                    centralSurfacesImpl.mPowerInteractor.wakeUpIfDozing(4, "BOUNCER_VISIBLE");
                }
                centralSurfacesImpl.updateScrimController();
                if (!centralSurfacesImpl.mBouncerShowing) {
                    centralSurfacesImpl.updatePanelExpansionForKeyguard();
                }
            }
            if (zPrimaryBouncerIsOrWillBeShowing != this.mLastPrimaryBouncerIsOrWillBeShowing || this.mFirstUpdate || r1 != false) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateManager;
                LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(15), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.bool1 = zPrimaryBouncerIsOrWillBeShowing;
                logMessageImpl.bool2 = zIsFullyShowing;
                logBuffer.commit(logMessageObtain);
                Message messageObtainMessage = keyguardUpdateMonitor.mHandler.obtainMessage(322);
                messageObtainMessage.arg1 = zPrimaryBouncerIsOrWillBeShowing ? 1 : 0;
                messageObtainMessage.arg2 = zIsFullyShowing ? 1 : 0;
                messageObtainMessage.sendToTarget();
            }
            this.mFirstUpdate = false;
            this.mLastShowing = z;
            this.mLastGlobalActionsVisible = this.mGlobalActionsVisible;
            this.mLastOccluded = z2;
            this.mLastPrimaryBouncerIsOrWillBeShowing = zPrimaryBouncerIsOrWillBeShowing;
            this.mLastBouncerDismissible = z4;
            this.mLastRemoteInputActive = z5;
            this.mLastDozing = this.mDozing;
            this.mLastPulsing = this.mPulsing;
            this.mLastScreenOffAnimationPlaying = this.mScreenOffAnimationPlaying;
            this.mLastBiometricMode = this.mBiometricUnlockController.mMode;
            this.mLastGesturalNav = this.mGesturalNav;
            this.mCentralSurfaces.logStateToEventlog();
        }
    }
}
