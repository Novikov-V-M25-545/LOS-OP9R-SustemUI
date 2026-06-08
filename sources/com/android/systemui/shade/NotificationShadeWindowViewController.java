package com.android.systemui.shade;

import android.util.Log;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.ui.binder.BouncerViewBinder;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.scene.ui.view.WindowRootViewKeyEventHandler;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shared.animation.DisableSubpixelTextTransitionListener;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.statusbar.DragDownHelper;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationInsetsImpl;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.statusbar.phone.DozeScrimController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.window.ui.WindowRootViewBinder;
import com.android.systemui.window.ui.viewmodel.WindowRootViewModel;
import com.android.wm.shell.R;
import dagger.internal.Provider;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeWindowViewController implements Dumpable {
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final AmbientState mAmbientState;
    public View mBrightnessMirror;
    public final SystemClock mClock;
    public final NotificationShadeDepthController mDepthController;
    public final DisableSubpixelTextTransitionListener mDisableSubpixelTextTransitionListener;
    public final DockManager mDockManager;
    public MotionEvent mDownEvent;
    public final DozeScrimController mDozeScrimController;
    public final DozeServiceHost mDozeServiceHost;
    public DragDownHelper mDragDownHelper;
    public boolean mExpandAnimationRunning;
    public boolean mExpandingBelowNotch;
    public final FalsingCollector mFalsingCollector;
    public final GlanceableHubContainerController mGlanceableHubContainerController;
    public final KeyguardUnlockAnimationController mKeyguardUnlockAnimationController;
    public long mLaunchAnimationTimeout;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final NotificationShadeWindowViewController$$ExternalSyntheticLambda6 mLockscreenToDreamingTransition;
    public final NotificationInsetsImpl mNotificationInsetsController;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final PerDisplayRepository mPerDisplaySubcomponentRepository;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public final PulsingGestureListener mPulsingGestureListener;
    public GestureDetector mPulsingWakeupGestureHandler;
    public GestureDetector mQQSGestureHandler;
    public final QQSGestureListener mQQSGestureListener;
    public final QuickSettingsController mQuickSettingsController;
    public final CentralSurfaces mService;
    public final ShadeExpansionStateManager mShadeExpansionStateManager;
    public final ShadeLogger mShadeLogger;
    public final ShadeStatusBarComponentsInteractor mShadeStatusBarComponentsInteractor;
    public final ShadeViewController mShadeViewController;
    public NotificationStackScrollLayout mStackScrollLayout;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    public PhoneStatusBarViewController mStatusBarViewController;
    public boolean mTouchActive;
    public boolean mTouchCancelled;
    public final NotificationShadeWindowView mView;
    public final WindowRootViewKeyEventHandler mWindowRootViewKeyEventHandler;
    public boolean mExternalTouchIntercepted = false;
    public boolean mHandlingExternalTouch = false;
    public boolean mUseDragDownHelperForTouch = false;
    public final StateFlowImpl mAodInterceptingTouches = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public boolean mIsTrackingBarGesture = false;
    public boolean mIsOcclusionTransitionRunning = false;

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationShadeWindowViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public boolean mLastInterceptWasDragDownHelper;
        public /* synthetic */ NotificationShadeWindowViewController this$0;
    }

    /* JADX INFO: renamed from: -$$Nest$mdidNotificationPanelInterceptEvent, reason: not valid java name */
    public static boolean m2564$$Nest$mdidNotificationPanelInterceptEvent(NotificationShadeWindowViewController notificationShadeWindowViewController, MotionEvent motionEvent) {
        if (!notificationShadeWindowViewController.mShadeViewController.handleExternalInterceptTouch(motionEvent)) {
            return false;
        }
        notificationShadeWindowViewController.mShadeLogger.d("NSWVC: NPVC intercepted");
        return true;
    }

    /* JADX INFO: renamed from: -$$Nest$mlogDownOrFalseResultDispatch, reason: not valid java name */
    public static void m2565$$Nest$mlogDownOrFalseResultDispatch(NotificationShadeWindowViewController notificationShadeWindowViewController, MotionEvent motionEvent, String str, Boolean bool) {
        notificationShadeWindowViewController.getClass();
        if (motionEvent.getAction() == 0 || Boolean.FALSE.equals(bool)) {
            LogBuffer logBuffer = notificationShadeWindowViewController.mShadeLogger.buffer;
            LogLevel logLevel = LogLevel.VERBOSE;
            ShadeLogger$$ExternalSyntheticLambda21 shadeLogger$$ExternalSyntheticLambda21 = new ShadeLogger$$ExternalSyntheticLambda21();
            shadeLogger$$ExternalSyntheticLambda21.f$0 = bool;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", logLevel, shadeLogger$$ExternalSyntheticLambda21, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.long1 = motionEvent.getEventTime();
            logMessageImpl.long2 = motionEvent.getDownTime();
            logBuffer.commit(logMessageObtain);
        }
    }

    public NotificationShadeWindowViewController(BlurUtils blurUtils, WindowRootViewModel.Factory factory, Choreographer choreographer, LockscreenShadeTransitionController lockscreenShadeTransitionController, FalsingCollector falsingCollector, StatusBarStateControllerImpl statusBarStateControllerImpl, DockManager dockManager, NotificationShadeDepthController notificationShadeDepthController, NotificationShadeWindowView notificationShadeWindowView, ShadeViewController shadeViewController, ShadeAnimationInteractor shadeAnimationInteractor, PanelExpansionInteractor panelExpansionInteractor, ShadeExpansionStateManager shadeExpansionStateManager, NotificationStackScrollLayoutController notificationStackScrollLayoutController, PerDisplayRepository perDisplayRepository, CentralSurfaces centralSurfaces, DozeServiceHost dozeServiceHost, DozeScrimController dozeScrimController, NotificationShadeWindowController notificationShadeWindowController, Optional optional, Optional optional2, KeyguardUnlockAnimationController keyguardUnlockAnimationController, NotificationInsetsImpl notificationInsetsImpl, AmbientState ambientState, ShadeLogger shadeLogger, DumpManager dumpManager, PulsingGestureListener pulsingGestureListener, KeyguardTransitionInteractor keyguardTransitionInteractor, GlanceableHubContainerController glanceableHubContainerController, NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, FeatureFlagsClassicDebug featureFlagsClassicDebug, SystemClock systemClock, WindowRootViewKeyEventHandler windowRootViewKeyEventHandler, QuickSettingsController quickSettingsController, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, BouncerViewBinder bouncerViewBinder, Provider provider, BrightnessMirrorShowingInteractor brightnessMirrorShowingInteractor, CoroutineDispatcher coroutineDispatcher, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor, QQSGestureListener qQSGestureListener) {
        int i = 0;
        NotificationShadeWindowViewController$$ExternalSyntheticLambda6 notificationShadeWindowViewController$$ExternalSyntheticLambda6 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda6(2);
        notificationShadeWindowViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLockscreenToDreamingTransition = notificationShadeWindowViewController$$ExternalSyntheticLambda6;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mFalsingCollector = falsingCollector;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        this.mView = notificationShadeWindowView;
        this.mDockManager = dockManager;
        this.mShadeViewController = shadeViewController;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mShadeExpansionStateManager = shadeExpansionStateManager;
        this.mDepthController = notificationShadeDepthController;
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mPerDisplaySubcomponentRepository = perDisplayRepository;
        this.mShadeLogger = shadeLogger;
        this.mService = centralSurfaces;
        this.mDozeServiceHost = dozeServiceHost;
        this.mDozeScrimController = dozeScrimController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mKeyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.mAmbientState = ambientState;
        this.mPulsingGestureListener = pulsingGestureListener;
        this.mNotificationInsetsController = notificationInsetsImpl;
        this.mGlanceableHubContainerController = glanceableHubContainerController;
        this.mWindowRootViewKeyEventHandler = windowRootViewKeyEventHandler;
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mQuickSettingsController = quickSettingsController;
        this.mShadeStatusBarComponentsInteractor = shadeStatusBarComponentsInteractor;
        this.mQQSGestureListener = qQSGestureListener;
        this.mBrightnessMirror = notificationShadeWindowView.findViewById(R.id.brightness_mirror_container);
        DisableSubpixelTextTransitionListener disableSubpixelTextTransitionListener = new DisableSubpixelTextTransitionListener();
        disableSubpixelTextTransitionListener.rootView = notificationShadeWindowView;
        disableSubpixelTextTransitionListener.childrenTextViews = new ArrayList();
        VarHandle.storeStoreFence();
        this.mDisableSubpixelTextTransitionListener = disableSubpixelTextTransitionListener;
        bouncerViewBinder.bind((ViewGroup) notificationShadeWindowView.findViewById(R.id.keyguard_bouncer_container));
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardState keyguardState2 = KeyguardState.DREAMING;
        Edge.Companion companion = Edge.Companion;
        JavaAdapterKt.collectFlow(notificationShadeWindowView, keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState, keyguardState2)), notificationShadeWindowViewController$$ExternalSyntheticLambda6);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1CombineFlows = JavaAdapterKt.combineFlows(notificationLaunchAnimationInteractor.repository.isLaunchAnimationRunning, shadeAnimationInteractor.isLaunchingActivity, new NotificationShadeWindowViewController$$ExternalSyntheticLambda1());
        NotificationShadeWindowViewController$$ExternalSyntheticLambda6 notificationShadeWindowViewController$$ExternalSyntheticLambda62 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda6(3);
        notificationShadeWindowViewController$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationShadeWindowView, flowKt__ZipKt$combine$$inlined$unsafeFlow$1CombineFlows, notificationShadeWindowViewController$$ExternalSyntheticLambda62);
        StateFlow stateFlowIsShowing = brightnessMirrorShowingInteractor.isShowing();
        NotificationShadeWindowViewController$$ExternalSyntheticLambda6 notificationShadeWindowViewController$$ExternalSyntheticLambda63 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda6(4);
        notificationShadeWindowViewController$$ExternalSyntheticLambda63.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationShadeWindowView, stateFlowIsShowing, notificationShadeWindowViewController$$ExternalSyntheticLambda63);
        Optional map = optional2.map(new NotificationPanelViewController$$ExternalSyntheticLambda8(i));
        Optional map2 = optional2.map(new NotificationShadeWindowViewController$$ExternalSyntheticLambda4());
        map.ifPresent(new NotificationShadeWindowViewController$$ExternalSyntheticLambda5());
        NotificationShadeWindowViewController$$ExternalSyntheticLambda6 notificationShadeWindowViewController$$ExternalSyntheticLambda64 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda6(i);
        notificationShadeWindowViewController$$ExternalSyntheticLambda64.f$0 = this;
        VarHandle.storeStoreFence();
        map2.ifPresent(notificationShadeWindowViewController$$ExternalSyntheticLambda64);
        this.mClock = systemClock;
        if (featureFlagsClassicDebug.isEnabledInternal(Flags.SPLIT_SHADE_SUBPIXEL_OPTIMIZATION)) {
            NotificationShadeWindowViewController$$ExternalSyntheticLambda6 notificationShadeWindowViewController$$ExternalSyntheticLambda65 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda6(5);
            notificationShadeWindowViewController$$ExternalSyntheticLambda65.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(notificationShadeWindowViewController$$ExternalSyntheticLambda65);
        }
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            ConfigurationForwarder configurationForwarder = (ConfigurationForwarder) provider.get();
            ShadeWindowGoesAround.isUnexpectedlyInLegacyMode();
            notificationShadeWindowView.mConfigurationForwarder = configurationForwarder;
        }
        WindowRootViewBinder.bind(notificationShadeWindowView, factory, blurUtils, choreographer, coroutineDispatcher);
        dumpManager.registerDumpable(this);
    }

    public final void cancelCurrentTouch() {
        this.mShadeLogger.d("NSWVC: cancelling current touch");
        if (this.mTouchActive) {
            ((SystemClockImpl) this.mClock).getClass();
            long jUptimeMillis = android.os.SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(this.mDownEvent);
            motionEventObtain.setDownTime(jUptimeMillis);
            motionEventObtain.setAction(3);
            motionEventObtain.setLocation(0.0f, 0.0f);
            Log.w("NotifShadeWindowVC", "Canceling current touch event (should be very rare)");
            this.mView.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.mTouchCancelled = true;
        }
        AmbientState ambientState = this.mAmbientState;
        if (ambientState.mIsSwipingUp) {
            ambientState.mIsFlingRequiredAfterLockScreenSwipeUp = true;
        }
        ambientState.mIsSwipingUp = false;
        this.mDragDownHelper.stopDragging();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("  mExpandingBelowNotch=");
        printWriter.println(this.mExpandingBelowNotch);
        printWriter.print("  mExpandAnimationRunning=");
        printWriter.println(this.mExpandAnimationRunning);
        printWriter.print("  mExternalTouchIntercepted=");
        printWriter.println(this.mExternalTouchIntercepted);
        printWriter.print("  mIsOcclusionTransitionRunning=");
        printWriter.println(this.mIsOcclusionTransitionRunning);
        printWriter.print("  mIsTrackingBarGesture=");
        printWriter.println(this.mIsTrackingBarGesture);
        printWriter.print("  mLaunchAnimationTimeout=");
        printWriter.println(this.mLaunchAnimationTimeout);
        printWriter.print("  mTouchActive=");
        printWriter.println(this.mTouchActive);
        printWriter.print("  mTouchCancelled=");
        printWriter.println(this.mTouchCancelled);
    }

    public void setDragDownHelper(DragDownHelper dragDownHelper) {
        this.mDragDownHelper = dragDownHelper;
    }

    public void setExpandAnimationRunning(boolean z) {
        if (this.mExpandAnimationRunning != z) {
            if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("Setting mExpandAnimationRunning=", "NotifShadeWindowVC", z);
            }
            if (z) {
                ((SystemClockImpl) this.mClock).getClass();
                this.mLaunchAnimationTimeout = android.os.SystemClock.uptimeMillis() + 5000;
            }
            this.mView.mAnimatingContentLaunch = z;
            this.mExpandAnimationRunning = z;
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.launchingActivityFromNotification = z;
            notificationShadeWindowState.forceHideAfterActivityLaunch = false;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationShadeWindowViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ViewGroup.OnHierarchyChangeListener {
        public /* synthetic */ NotificationShadeWindowViewController this$0;

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            if (view2.getId() == R.id.brightness_mirror_container) {
                this.this$0.mBrightnessMirror = view2;
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
        }
    }
}
