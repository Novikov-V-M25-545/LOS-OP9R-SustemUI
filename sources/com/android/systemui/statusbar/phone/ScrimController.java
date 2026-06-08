package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Handler;
import android.util.Log;
import android.util.MathUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.util.ContrastColorUtil;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.ShadeInterpolation;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dock.DockManager;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.shade.ui.ShadeColors;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.wakelock.DelayedWakeLock;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrimController implements ViewTreeObserver.OnPreDrawListener, Dumpable {
    public final AlternateBouncerToGoneTransitionViewModel mAlternateBouncerToGoneTransitionViewModel;
    public boolean mAnimateChange;
    public boolean mAnimatingPanelExpansionOnUnlock;
    public long mAnimationDelay;
    public Animator.AnimatorListener mAnimatorListener;
    public int mBehindTint;
    public boolean mBlankScreen;
    public ScrimController$$ExternalSyntheticLambda0 mBlankingTransitionRunnable;
    public final BlurConfig mBlurConfig;
    public final ScrimController$$ExternalSyntheticLambda3 mBouncerToDreamTransition;
    public final ScrimController$$ExternalSyntheticLambda3 mBouncerToGoneScrimAlphaConsumer;
    Consumer mBouncerToGoneTransition;
    public Callback mCallback;
    public final ColorExtractor.GradientColors mColors;
    public final Context mContext;
    public boolean mDarkenWhileDragging;
    public final DockManager mDockManager;
    public final DozeParameters mDozeParameters;
    public final ScrimController$$ExternalSyntheticLambda3 mDreamBehindScrimAlphaConsumer;
    public final ScrimController$$ExternalSyntheticLambda3 mGlanceableHubConsumer;
    public final Handler mHandler;
    public int mInFrontTint;
    public final KeyguardInteractor mKeyguardInteractor;
    public boolean mKeyguardOccluded;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final KeyguardUnlockAnimationController mKeyguardUnlockAnimationController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardVisibilityCallback mKeyguardVisibilityCallback;
    public final LargeScreenShadeInterpolator mLargeScreenShadeInterpolator;
    public final LockscreenToDreamingTransitionViewModel mLockscreenToDreamingTransitionViewModel;
    public final CoroutineDispatcher mMainDispatcher;
    public boolean mNeedsDrawableColorUpdate;
    public ScrimView mNotificationsScrim;
    public int mNotificationsTint;
    public float mPanelScrimMinFraction;
    public ScrimController$$ExternalSyntheticLambda0 mPendingFrameCallback;
    public final PrimaryBouncerToDreamingTransitionViewModel mPrimaryBouncerToDreamingTransitionViewModel;
    public final PrimaryBouncerToGoneTransitionViewModel mPrimaryBouncerToGoneTransitionViewModel;
    public boolean mQsBottomVisible;
    public float mQsExpansion;
    public float mRawPanelExpansionFraction;
    public boolean mScreenBlankingCallbackCalled;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public boolean mScreenOn;
    public ScrimView mScrimBehind;
    public ScrimView mScrimInFront;
    public final ScrimController$$ExternalSyntheticLambda6 mScrimStateListener;
    public CentralSurfacesImpl$$ExternalSyntheticLambda1 mScrimVisibleListener;
    public int mScrimsVisibility;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public float mTransitionToFullShadeProgress;
    public float mTransitionToLockScreenFullShadeNotificationsProgress;
    public boolean mTransitioningToFullShade;
    public boolean mTransparentScrimBackground;
    public boolean mUpdatePending;
    public final DelayedWakeLock mWakeLock;
    public boolean mWakeLockHeld;
    public final Lazy mWindowRootViewBlurInteractor;
    public static final boolean DEBUG = Log.isLoggable("ScrimController", 3);
    public static final int TAG_KEY_ANIM = R.id.scrim;
    public static final int TAG_START_ALPHA = R.id.scrim_alpha_start;
    public static final int TAG_END_ALPHA = R.id.scrim_alpha_end;
    public boolean mOccludeAnimationPlaying = false;
    public float mBouncerHiddenFraction = 1.0f;
    public ScrimState mState = ScrimState.UNINITIALIZED;
    public float mScrimBehindAlphaKeyguard = 0.2f;
    public float mPanelExpansionFraction = 1.0f;
    public boolean mExpansionAffectsAlpha = true;
    public long mAnimationDuration = -1;
    public final Interpolator mInterpolator = new DecelerateInterpolator();
    public float mInFrontAlpha = -1.0f;
    public float mBehindAlpha = -1.0f;
    public float mNotificationsAlpha = -1.0f;
    public boolean mIsBouncerToGoneTransitionRunning = false;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ ScrimController this$0;
        public /* synthetic */ KeyguardStateController val$keyguardStateController;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.val$keyguardStateController;
            boolean z = keyguardStateControllerImpl.mKeyguardFadingAway;
            long j = keyguardStateControllerImpl.mKeyguardFadingAwayDuration;
            for (ScrimState scrimState : ScrimState.values()) {
                scrimState.mKeyguardFadingAway = z;
                scrimState.mKeyguardFadingAwayDuration = j;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ ScrimController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            ScrimController scrimController = this.this$0;
            scrimController.updateThemeColors();
            scrimController.scheduleUpdate$1();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            ScrimController scrimController = this.this$0;
            scrimController.updateThemeColors();
            scrimController.scheduleUpdate$1();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class KeyguardVisibilityCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ ScrimController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            ScrimController scrimController = this.this$0;
            scrimController.mNeedsDrawableColorUpdate = true;
            scrimController.scheduleUpdate$1();
        }
    }

    public ScrimController(LightBarControllerImpl lightBarControllerImpl, DozeParameters dozeParameters, KeyguardStateController keyguardStateController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass18 anonymousClass18, Handler handler, KeyguardUpdateMonitor keyguardUpdateMonitor, DockManager dockManager, ConfigurationController configurationController, ScreenOffAnimationController screenOffAnimationController, KeyguardUnlockAnimationController keyguardUnlockAnimationController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, CoroutineDispatcher coroutineDispatcher, LargeScreenShadeInterpolator largeScreenShadeInterpolator, BlurConfig blurConfig, Context context, Lazy lazy) {
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda3 = new ScrimController$$ExternalSyntheticLambda3(2);
        scrimController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerToGoneScrimAlphaConsumer = scrimController$$ExternalSyntheticLambda3;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda32 = new ScrimController$$ExternalSyntheticLambda3(0);
        scrimController$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mGlanceableHubConsumer = scrimController$$ExternalSyntheticLambda32;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda33 = new ScrimController$$ExternalSyntheticLambda3(3);
        scrimController$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerToDreamTransition = scrimController$$ExternalSyntheticLambda33;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda34 = new ScrimController$$ExternalSyntheticLambda3(4);
        scrimController$$ExternalSyntheticLambda34.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamBehindScrimAlphaConsumer = scrimController$$ExternalSyntheticLambda34;
        this.mContext = context;
        Objects.requireNonNull(lightBarControllerImpl);
        ScrimController$$ExternalSyntheticLambda6 scrimController$$ExternalSyntheticLambda6 = new ScrimController$$ExternalSyntheticLambda6();
        scrimController$$ExternalSyntheticLambda6.f$0 = lightBarControllerImpl;
        VarHandle.storeStoreFence();
        this.mScrimStateListener = scrimController$$ExternalSyntheticLambda6;
        this.mLargeScreenShadeInterpolator = largeScreenShadeInterpolator;
        this.mBlurConfig = blurConfig;
        this.mWindowRootViewBlurInteractor = lazy;
        this.mKeyguardStateController = keyguardStateController;
        this.mDarkenWhileDragging = !r5.mCanDismissLockScreen;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        KeyguardVisibilityCallback keyguardVisibilityCallback = new KeyguardVisibilityCallback();
        keyguardVisibilityCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardVisibilityCallback = keyguardVisibilityCallback;
        this.mHandler = handler;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mWakeLock = anonymousClass18.create("Scrims");
        this.mDozeParameters = dozeParameters;
        this.mDockManager = dockManager;
        this.mKeyguardUnlockAnimationController = keyguardUnlockAnimationController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$keyguardStateController = keyguardStateController;
        VarHandle.storeStoreFence();
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(anonymousClass1);
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass2);
        this.mColors = new ColorExtractor.GradientColors();
        this.mPrimaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
        this.mPrimaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.mAlternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.mLockscreenToDreamingTransitionViewModel = lockscreenToDreamingTransitionViewModel;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mMainDispatcher = coroutineDispatcher;
    }

    public static void debugLog$1(String str) {
        if (DEBUG) {
            Log.d("ScrimController", str);
        }
    }

    public final void applyAndDispatchState() {
        applyState$1();
        if (this.mUpdatePending) {
            debugLog$1("Skipping update because update is already pending");
            return;
        }
        setOrAdaptCurrentAnimation(this.mScrimBehind);
        setOrAdaptCurrentAnimation(this.mNotificationsScrim);
        setOrAdaptCurrentAnimation(this.mScrimInFront);
        dispatchBackScrimState(this.mScrimBehind.mViewAlpha);
    }

    public final void applyState$1() {
        debugLog$1("Applying state: " + this.mState.name());
        ScrimState scrimState = this.mState;
        this.mInFrontTint = scrimState.mFrontTint;
        this.mBehindTint = scrimState.mBehindTint;
        this.mNotificationsTint = scrimState.mNotifTint;
        this.mInFrontAlpha = scrimState.mFrontAlpha;
        this.mBehindAlpha = scrimState.mBehindAlpha;
        this.mNotificationsAlpha = scrimState.mNotifAlpha;
        assertAlphasValid();
        boolean z = this.mExpansionAffectsAlpha;
        ScrimState scrimState2 = ScrimState.UNLOCKED;
        if (!z) {
            debugLog$1("Early return in applyState");
            if (this.mState == scrimState2) {
                this.mBehindAlpha = 0.0f;
                this.mNotificationsAlpha = 0.0f;
                return;
            }
            return;
        }
        ScrimState scrimState3 = this.mState;
        ScrimState scrimState4 = ScrimState.GLANCEABLE_HUB_OVER_DREAM;
        ScrimState scrimState5 = ScrimState.DREAMING;
        if (scrimState3 == scrimState2 || scrimState3 == scrimState5 || scrimState3 == scrimState4) {
            boolean z2 = this.mOccludeAnimationPlaying;
            if (!this.mScreenOffAnimationController.shouldExpandNotifications() && !this.mAnimatingPanelExpansionOnUnlock && !z2) {
                if (this.mTransparentScrimBackground) {
                    this.mBehindAlpha = 0.0f;
                    this.mNotificationsAlpha = 0.0f;
                } else if (isBlurCurrentlySupported()) {
                    ScrimState scrimState6 = this.mState;
                    float f = scrimState6.mBehindAlpha;
                    float f2 = this.mPanelExpansionFraction;
                    this.mBehindAlpha = f * f2;
                    this.mBehindTint = scrimState6.mBehindTint;
                    this.mNotificationsAlpha = scrimState6.mNotifAlpha * f2;
                    this.mNotificationsTint = scrimState6.mNotifTint;
                } else {
                    this.mBehindAlpha = this.mLargeScreenShadeInterpolator.getBehindScrimAlpha(getDefaultScrimAlpha() * this.mPanelExpansionFraction);
                    this.mNotificationsAlpha = this.mLargeScreenShadeInterpolator.getNotificationScrimAlpha(this.mPanelExpansionFraction);
                }
                this.mBehindTint = this.mState.mBehindTint;
                this.mInFrontAlpha = 0.0f;
            }
            ScrimState scrimState7 = this.mState;
            if (scrimState7 == scrimState5 || scrimState7 == scrimState4) {
                float f3 = this.mBouncerHiddenFraction;
                if (f3 != 1.0f) {
                    float fAboutToShowBouncerProgress = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(f3);
                    this.mBehindAlpha = MathUtils.lerp(getDefaultScrimAlpha(), this.mBehindAlpha, fAboutToShowBouncerProgress);
                    this.mBehindTint = ColorUtils.blendARGB(ScrimState.BOUNCER.mBehindTint, this.mBehindTint, fAboutToShowBouncerProgress);
                }
            }
        } else {
            ScrimState scrimState8 = ScrimState.GLANCEABLE_HUB;
            ScrimState scrimState9 = ScrimState.SHADE_LOCKED;
            ScrimState scrimState10 = ScrimState.KEYGUARD;
            if (scrimState3 == scrimState10 || scrimState3 == scrimState9 || scrimState3 == ScrimState.PULSING || scrimState3 == scrimState8) {
                Pair pairCalculateBackStateForState = calculateBackStateForState(scrimState3);
                int iIntValue = ((Integer) pairCalculateBackStateForState.first).intValue();
                float fFloatValue = ((Float) pairCalculateBackStateForState.second).floatValue();
                float f4 = this.mTransitionToFullShadeProgress;
                if (f4 > 0.0f) {
                    Pair pairCalculateBackStateForState2 = calculateBackStateForState(scrimState9);
                    fFloatValue = MathUtils.lerp(fFloatValue, ((Float) pairCalculateBackStateForState2.second).floatValue(), this.mTransitionToFullShadeProgress);
                    iIntValue = ColorUtils.blendARGB(iIntValue, ((Integer) pairCalculateBackStateForState2.first).intValue(), this.mTransitionToFullShadeProgress);
                } else if (this.mState == scrimState8 && f4 == 0.0f && this.mBouncerHiddenFraction == 1.0f) {
                    fFloatValue = 0.0f;
                }
                ScrimState scrimState11 = this.mState;
                this.mInFrontAlpha = scrimState11.mFrontAlpha;
                this.mBehindAlpha = fFloatValue;
                if (scrimState11 == scrimState10 && this.mTransitionToFullShadeProgress > 0.0f) {
                    this.mNotificationsAlpha = MathUtils.saturate(this.mTransitionToLockScreenFullShadeNotificationsProgress);
                } else if (scrimState11 == scrimState9) {
                    this.mNotificationsAlpha = getInterpolatedFraction() * scrimState11.mNotifAlpha;
                } else if (scrimState11 == scrimState8 && this.mTransitionToFullShadeProgress == 0.0f) {
                    this.mNotificationsAlpha = 0.0f;
                } else {
                    this.mNotificationsAlpha = Math.max(1.0f - getInterpolatedFraction(), this.mQsExpansion);
                }
                ScrimState scrimState12 = this.mState;
                this.mNotificationsTint = scrimState12.mNotifTint;
                this.mBehindTint = iIntValue;
                boolean z3 = scrimState12 == scrimState10 && this.mTransitionToFullShadeProgress == 0.0f && this.mQsExpansion == 0.0f;
                if (this.mKeyguardOccluded || z3) {
                    this.mNotificationsAlpha = 0.0f;
                }
            }
        }
        if (this.mState != scrimState2) {
            this.mAnimatingPanelExpansionOnUnlock = false;
        }
        assertAlphasValid();
    }

    public final void assertAlphasValid() {
        if (Float.isNaN(this.mBehindAlpha) || Float.isNaN(this.mInFrontAlpha) || Float.isNaN(this.mNotificationsAlpha)) {
            throw new IllegalStateException("Scrim opacity is NaN for state: " + this.mState + ", front: " + this.mInFrontAlpha + ", back: " + this.mBehindAlpha + ", notif: " + this.mNotificationsAlpha);
        }
    }

    public final void calculateAndUpdatePanelExpansion() {
        float fMax = this.mRawPanelExpansionFraction;
        float f = this.mPanelScrimMinFraction;
        if (f < 1.0f) {
            fMax = Math.max((fMax - f) / (1.0f - f), 0.0f);
        }
        if (this.mPanelExpansionFraction != fMax) {
            ScrimState scrimState = ScrimState.UNLOCKED;
            if (fMax != 0.0f && this.mKeyguardUnlockAnimationController.playingCannedUnlockAnimation && this.mState != scrimState) {
                this.mAnimatingPanelExpansionOnUnlock = true;
            } else if (fMax == 0.0f) {
                this.mAnimatingPanelExpansionOnUnlock = false;
            }
            this.mPanelExpansionFraction = fMax;
            ScrimState scrimState2 = this.mState;
            if ((scrimState2 == scrimState || scrimState2 == ScrimState.KEYGUARD || scrimState2 == ScrimState.DREAMING || scrimState2 == ScrimState.GLANCEABLE_HUB_OVER_DREAM || scrimState2 == ScrimState.SHADE_LOCKED || scrimState2 == ScrimState.PULSING) && this.mExpansionAffectsAlpha && !this.mAnimatingPanelExpansionOnUnlock) {
                applyAndDispatchState();
            }
        }
    }

    public final Pair calculateBackStateForState(ScrimState scrimState) {
        float interpolatedFraction = getInterpolatedFraction();
        float f = scrimState.mBehindAlpha;
        int iBlendARGB = scrimState.mBehindTint;
        float fLerp = this.mDarkenWhileDragging ? MathUtils.lerp(getDefaultScrimAlpha(), f, interpolatedFraction) : MathUtils.lerp(0.0f, f, interpolatedFraction);
        if (this.mStatusBarKeyguardViewManager.isPrimaryBouncerInTransit()) {
            iBlendARGB = ColorUtils.blendARGB(ScrimState.BOUNCER.mBehindTint, scrimState.mBehindTint, interpolatedFraction);
        }
        if (this.mQsExpansion > 0.0f) {
            fLerp = MathUtils.lerp(fLerp, getDefaultScrimAlpha(), this.mQsExpansion);
            float f2 = this.mQsExpansion;
            if (this.mStatusBarKeyguardViewManager.isPrimaryBouncerInTransit()) {
                float f3 = this.mPanelExpansionFraction;
                f2 = f3 >= 0.9f ? 1.0f : ((double) f3) < 0.6d ? 0.0f : (f3 - 0.6f) / 0.3f;
            }
            iBlendARGB = ColorUtils.blendARGB(iBlendARGB, ScrimState.SHADE_LOCKED.mBehindTint, f2);
        }
        return new Pair(Integer.valueOf(iBlendARGB), Float.valueOf(((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway ? 0.0f : fLerp));
    }

    public final void dispatchBackScrimState(float f) {
        this.mScrimStateListener.accept(this.mState, Float.valueOf(f), this.mColors);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchScrimsVisible() {
        /*
            r4 = this;
            com.android.systemui.scrim.ScrimView r0 = r4.mScrimBehind
            com.android.systemui.scrim.ScrimView r1 = r4.mScrimInFront
            float r1 = r1.mViewAlpha
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 == 0) goto L20
            float r0 = r0.mViewAlpha
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L13
            goto L20
        L13:
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L1e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1e
            r0 = 0
            goto L21
        L1e:
            r0 = 1
            goto L21
        L20:
            r0 = 2
        L21:
            int r1 = r4.mScrimsVisibility
            if (r1 == r0) goto L30
            r4.mScrimsVisibility = r0
            com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda1 r4 = r4.mScrimVisibleListener
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.accept(r0)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.ScrimController.dispatchScrimsVisible():void");
    }

    public void doOnTheNextFrame(Runnable runnable) {
        this.mScrimBehind.postOnAnimationDelayed(runnable, 32L);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(" ScrimController: ");
        printWriter.print("  state: ");
        printWriter.println(this.mState);
        printWriter.println("    mClipQsScrim = " + this.mState.mClipQsScrim);
        printWriter.print("  frontScrim:");
        printWriter.print(" viewAlpha=");
        printWriter.print(this.mScrimInFront.mViewAlpha);
        printWriter.print(" alpha=");
        printWriter.print(this.mInFrontAlpha);
        printWriter.print(" tint=0x");
        printWriter.println(Integer.toHexString(this.mScrimInFront.mTintColor));
        printWriter.print("  behindScrim:");
        printWriter.print(" viewAlpha=");
        printWriter.print(this.mScrimBehind.mViewAlpha);
        printWriter.print(" alpha=");
        printWriter.print(this.mBehindAlpha);
        printWriter.print(" tint=0x");
        printWriter.println(Integer.toHexString(this.mScrimBehind.mTintColor));
        printWriter.print("  notificationsScrim:");
        printWriter.print(" viewAlpha=");
        printWriter.print(this.mNotificationsScrim.mViewAlpha);
        printWriter.print(" alpha=");
        printWriter.print(this.mNotificationsAlpha);
        printWriter.print(" tint=0x");
        printWriter.println(Integer.toHexString(this.mNotificationsScrim.mTintColor));
        printWriter.print(" expansionProgress=");
        printWriter.println(this.mTransitionToLockScreenFullShadeNotificationsProgress);
        printWriter.print("  mDefaultScrimAlpha=");
        printWriter.println(getDefaultScrimAlpha());
        printWriter.print("  mPanelExpansionFraction=");
        printWriter.println(this.mPanelExpansionFraction);
        printWriter.print("  mExpansionAffectsAlpha=");
        printWriter.println(this.mExpansionAffectsAlpha);
    }

    public boolean getClipQsScrim() {
        return false;
    }

    public final float getCurrentScrimAlpha(ScrimView scrimView) {
        if (scrimView == this.mScrimInFront) {
            return this.mInFrontAlpha;
        }
        if (scrimView == this.mScrimBehind) {
            return this.mBehindAlpha;
        }
        if (scrimView == this.mNotificationsScrim) {
            return this.mNotificationsAlpha;
        }
        throw new IllegalArgumentException("Unknown scrim view");
    }

    public final int getCurrentScrimTint(ScrimView scrimView) {
        if (scrimView == this.mScrimInFront) {
            return this.mInFrontTint;
        }
        if (scrimView == this.mScrimBehind) {
            return this.mBehindTint;
        }
        if (scrimView == this.mNotificationsScrim) {
            return this.mNotificationsTint;
        }
        throw new IllegalArgumentException("Unknown scrim view");
    }

    public final float getDefaultScrimAlpha() {
        if (isBlurCurrentlySupported()) {
            return Color.alpha(ShadeColors.shadePanel(this.mContext, true, true)) / 255.0f;
        }
        return 1.0f;
    }

    public final float getInterpolatedFraction() {
        return this.mStatusBarKeyguardViewManager.isPrimaryBouncerInTransit() ? BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(this.mPanelExpansionFraction) : ShadeInterpolation.getNotificationScrimAlpha(this.mPanelExpansionFraction);
    }

    public final String getScrimName(ScrimView scrimView) {
        return scrimView == this.mScrimInFront ? "front_scrim" : scrimView == this.mScrimBehind ? "behind_scrim" : scrimView == this.mNotificationsScrim ? "notifications_scrim" : "unknown_scrim";
    }

    public final void internalTransitionTo(Callback callback, ScrimState scrimState) {
        debugLog$1("internalTransitionTo to state " + scrimState.name());
        if (this.mIsBouncerToGoneTransitionRunning) {
            Log.i("ScrimController", "Skipping transition to: " + scrimState + " while mIsBouncerToGoneTransitionRunning");
            return;
        }
        if (scrimState == this.mState) {
            if (callback == null || this.mCallback == callback) {
                return;
            }
            callback.onFinished();
            return;
        }
        debugLog$1("State changed to: " + scrimState);
        if (scrimState == ScrimState.UNINITIALIZED) {
            throw new IllegalArgumentException("Cannot change to UNINITIALIZED.");
        }
        ScrimState scrimState2 = this.mState;
        this.mState = scrimState;
        TrackTracer.instantForGroup(scrimState.ordinal(), "scrim", WeatherData.STATE_KEY);
        Callback callback2 = this.mCallback;
        if (callback2 != null) {
            callback2.onCancelled();
        }
        this.mCallback = callback;
        scrimState.prepare(scrimState2);
        this.mScreenBlankingCallbackCalled = false;
        this.mAnimationDelay = 0L;
        this.mBlankScreen = scrimState.mBlankScreen;
        this.mAnimateChange = scrimState.mAnimateChange;
        this.mAnimationDuration = scrimState.mAnimationDuration;
        if (this.mState == ScrimState.GLANCEABLE_HUB_OVER_DREAM) {
            this.mPanelExpansionFraction = 0.0f;
        }
        applyState$1();
        this.mScrimInFront.mBlendWithMainColor = scrimState.shouldBlendWithMainColor();
        ScrimController$$ExternalSyntheticLambda0 scrimController$$ExternalSyntheticLambda0 = this.mPendingFrameCallback;
        if (scrimController$$ExternalSyntheticLambda0 != null) {
            this.mScrimBehind.removeCallbacks(scrimController$$ExternalSyntheticLambda0);
            this.mPendingFrameCallback = null;
        }
        if (this.mHandler.hasCallbacks(this.mBlankingTransitionRunnable)) {
            this.mHandler.removeCallbacks(this.mBlankingTransitionRunnable);
            this.mBlankingTransitionRunnable = null;
        }
        this.mNeedsDrawableColorUpdate = scrimState != ScrimState.BRIGHTNESS_MIRROR;
        if (this.mState.isLowPowerState() && !this.mWakeLockHeld) {
            DelayedWakeLock delayedWakeLock = this.mWakeLock;
            if (delayedWakeLock != null) {
                this.mWakeLockHeld = true;
                delayedWakeLock.acquire("ScrimController");
            } else {
                Log.w("ScrimController", "Cannot hold wake lock, it has not been set yet");
            }
        }
        boolean z = this.mKeyguardUpdateMonitor.mNeedsSlowUnlockTransition;
        ScrimState scrimState3 = ScrimState.UNLOCKED;
        if (z && this.mState == scrimState3) {
            this.mAnimationDelay = 100L;
            scheduleUpdate$1();
        } else {
            ScrimState scrimState4 = ScrimState.AOD;
            if (((scrimState2 == scrimState4 || scrimState2 == ScrimState.PULSING) && (!this.mDozeParameters.getAlwaysOn() || this.mState == scrimState3)) || (this.mState == scrimState4 && !this.mDozeParameters.getDisplayNeedsBlanking())) {
                onPreDraw();
            } else {
                scheduleUpdate$1();
            }
        }
        dispatchBackScrimState(this.mScrimBehind.mViewAlpha);
    }

    public final boolean isBlurCurrentlySupported() {
        return ((Boolean) ((WindowRootViewBlurInteractor) this.mWindowRootViewBlurInteractor.get()).isBlurCurrentlySupported.getValue()).booleanValue();
    }

    public final void onFinished(Callback callback, ScrimState scrimState) {
        ScrimView scrimView;
        ScrimView scrimView2;
        if (this.mPendingFrameCallback != null) {
            return;
        }
        ScrimView scrimView3 = this.mScrimBehind;
        if ((scrimView3 != null && scrimView3.getTag(TAG_KEY_ANIM) != null) || (((scrimView = this.mNotificationsScrim) != null && scrimView.getTag(TAG_KEY_ANIM) != null) || ((scrimView2 = this.mScrimInFront) != null && scrimView2.getTag(TAG_KEY_ANIM) != null))) {
            if (callback == null || callback == this.mCallback) {
                return;
            }
            callback.onFinished();
            return;
        }
        if (this.mWakeLockHeld) {
            this.mWakeLock.release("ScrimController");
            this.mWakeLockHeld = false;
        }
        if (callback != null) {
            callback.onFinished();
            if (callback == this.mCallback) {
                this.mCallback = null;
            }
        }
        if (scrimState == ScrimState.UNLOCKED) {
            this.mInFrontTint = 0;
            ScrimState scrimState2 = this.mState;
            this.mBehindTint = scrimState2.mBehindTint;
            this.mNotificationsTint = scrimState2.mNotifTint;
            updateScrimColor(this.mScrimInFront, 0, this.mInFrontAlpha);
            updateScrimColor(this.mScrimBehind, this.mBehindTint, this.mBehindAlpha);
            updateScrimColor(this.mNotificationsScrim, this.mNotificationsTint, this.mNotificationsAlpha);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.mScrimBehind.getViewTreeObserver().removeOnPreDrawListener(this);
        this.mUpdatePending = false;
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.getClass();
        }
        updateScrims();
        return true;
    }

    public final void scheduleUpdate$1() {
        ScrimView scrimView;
        if (this.mUpdatePending || (scrimView = this.mScrimBehind) == null) {
            return;
        }
        scrimView.invalidate();
        this.mScrimBehind.getViewTreeObserver().addOnPreDrawListener(this);
        this.mUpdatePending = true;
    }

    public void setAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.mAnimatorListener = animatorListener;
    }

    public final void setOccludeAnimationPlaying(boolean z) {
        this.mOccludeAnimationPlaying = z;
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.mOccludeAnimationPlaying = z;
        }
        applyAndDispatchState();
    }

    public final void setOrAdaptCurrentAnimation(ScrimView scrimView) {
        if (scrimView == null) {
            return;
        }
        float currentScrimAlpha = getCurrentScrimAlpha(scrimView);
        boolean z = scrimView == this.mScrimBehind && this.mQsBottomVisible;
        int i = TAG_KEY_ANIM;
        if (scrimView.getTag(i) == null || z) {
            updateScrimColor(scrimView, getCurrentScrimTint(scrimView), currentScrimAlpha);
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) scrimView.getTag(i);
        int i2 = TAG_END_ALPHA;
        float fFloatValue = ((Float) scrimView.getTag(i2)).floatValue();
        int i3 = TAG_START_ALPHA;
        float fFloatValue2 = (currentScrimAlpha - fFloatValue) + ((Float) scrimView.getTag(i3)).floatValue();
        debugLog$1("Adapting alpha anim for " + getScrimName(scrimView) + " newStartValue " + fFloatValue2 + " end alpha = " + currentScrimAlpha);
        scrimView.setTag(i3, Float.valueOf(fFloatValue2));
        scrimView.setTag(i2, Float.valueOf(currentScrimAlpha));
        valueAnimator.setCurrentPlayTime(valueAnimator.getCurrentPlayTime());
    }

    public final void setScrimAlpha(final ScrimView scrimView, float f) {
        Callback callback;
        int i = 0;
        if (f == 0.0f) {
            scrimView.setClickable(false);
        } else {
            scrimView.setClickable(this.mState != ScrimState.AOD);
        }
        float f2 = scrimView.mViewAlpha;
        int i2 = TAG_KEY_ANIM;
        ViewState.AnonymousClass1 anonymousClass1 = ViewState.NO_NEW_ANIMATIONS;
        ValueAnimator valueAnimator = (ValueAnimator) scrimView.getTag(i2);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.mPendingFrameCallback != null) {
            return;
        }
        if (this.mBlankScreen) {
            updateScrimColor(this.mScrimInFront, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT, 1.0f);
            ScrimController$$ExternalSyntheticLambda0 scrimController$$ExternalSyntheticLambda0 = new ScrimController$$ExternalSyntheticLambda0(i);
            scrimController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mPendingFrameCallback = scrimController$$ExternalSyntheticLambda0;
            doOnTheNextFrame(scrimController$$ExternalSyntheticLambda0);
            return;
        }
        if (!this.mScreenBlankingCallbackCalled && (callback = this.mCallback) != null) {
            callback.onDisplayBlanked();
            this.mScreenBlankingCallbackCalled = true;
        }
        if (scrimView == this.mScrimBehind) {
            dispatchBackScrimState(f);
        }
        boolean z = f != f2;
        boolean z2 = scrimView.mTintColor != getCurrentScrimTint(scrimView);
        if (z || z2) {
            if (!this.mAnimateChange) {
                updateScrimColor(scrimView, getCurrentScrimTint(scrimView), f);
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            Animator.AnimatorListener animatorListener = this.mAnimatorListener;
            if (animatorListener != null) {
                valueAnimatorOfFloat.addListener(animatorListener);
            }
            int i3 = scrimView.mTintColor;
            ScrimController$$ExternalSyntheticLambda1 scrimController$$ExternalSyntheticLambda1 = new ScrimController$$ExternalSyntheticLambda1();
            scrimController$$ExternalSyntheticLambda1.f$0 = this;
            scrimController$$ExternalSyntheticLambda1.f$1 = scrimView;
            scrimController$$ExternalSyntheticLambda1.f$2 = i3;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(scrimController$$ExternalSyntheticLambda1);
            valueAnimatorOfFloat.setInterpolator(this.mInterpolator);
            valueAnimatorOfFloat.setStartDelay(this.mAnimationDelay);
            valueAnimatorOfFloat.setDuration(this.mAnimationDuration);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.ScrimController.3
                public final Callback mLastCallback;
                public final ScrimState mLastState;

                {
                    this.mLastState = ScrimController.this.mState;
                    this.mLastCallback = ScrimController.this.mCallback;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    scrimView.setTag(ScrimController.TAG_KEY_ANIM, null);
                    ScrimController.this.onFinished(this.mLastCallback, this.mLastState);
                    ScrimController.this.dispatchScrimsVisible();
                }
            });
            scrimView.setTag(TAG_START_ALPHA, Float.valueOf(f2));
            scrimView.setTag(TAG_END_ALPHA, Float.valueOf(getCurrentScrimAlpha(scrimView)));
            scrimView.setTag(i2, valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
        }
    }

    public final void setWakeLockScreenSensorActive(boolean z) {
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.mWakeLockScreenSensorActive = z;
        }
        ScrimState scrimState2 = this.mState;
        if (scrimState2 == ScrimState.PULSING) {
            float f = scrimState2.mBehindAlpha;
            if (this.mBehindAlpha != f) {
                this.mBehindAlpha = f;
                if (!Float.isNaN(f)) {
                    updateScrims();
                    return;
                }
                throw new IllegalStateException("Scrim opacity is NaN for state: " + this.mState + ", back: " + this.mBehindAlpha);
            }
        }
    }

    public final void updateScrimColor(View view, int i, float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (view instanceof ScrimView) {
            ScrimView scrimView = (ScrimView) view;
            TrackTracer.instantForGroup((int) (255.0f * fMax), "scrim", getScrimName(scrimView).concat("_alpha"));
            TrackTracer.instantForGroup(Color.alpha(i), "scrim", getScrimName(scrimView).concat("_tint"));
            debugLog$1("updating scrim " + getScrimName(scrimView) + " color: " + i);
            scrimView.setTint(i);
            if (!this.mIsBouncerToGoneTransitionRunning) {
                debugLog$1("updating scrim " + getScrimName(scrimView) + " alpha: " + fMax);
                scrimView.setViewAlpha(fMax);
            }
        } else {
            debugLog$1("updating non scrimView " + view + " view alpha to " + fMax);
            view.setAlpha(fMax);
        }
        dispatchScrimsVisible();
    }

    public final void updateScrims() {
        if (this.mNeedsDrawableColorUpdate) {
            boolean z = false;
            this.mNeedsDrawableColorUpdate = false;
            ScrimView scrimView = this.mScrimInFront;
            boolean z2 = (scrimView.mViewAlpha == 0.0f || this.mBlankScreen) ? false : true;
            boolean z3 = (this.mScrimBehind.mViewAlpha == 0.0f || this.mBlankScreen) ? false : true;
            if (this.mNotificationsScrim.mViewAlpha != 0.0f && !this.mBlankScreen) {
                z = true;
            }
            scrimView.setColors(this.mColors, z2);
            this.mScrimBehind.setColors(this.mColors, z3);
            this.mNotificationsScrim.setColors(this.mColors, z);
            dispatchBackScrimState(this.mScrimBehind.mViewAlpha);
        }
        ScrimView scrimView2 = this.mNotificationsScrim;
        float f = this.mState.mNotifBlurRadius;
        if (f > 0.0f) {
            String str = "Apply blur RenderEffect to ScrimView " + scrimView2.mScrimName + " for radius " + f;
            if (ScrimView.isDebugLoggable) {
                Log.d("ScrimView", str);
            }
            scrimView2.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
        } else {
            String str2 = "Resetting blur RenderEffect to ScrimView " + scrimView2.mScrimName;
            if (ScrimView.isDebugLoggable) {
                Log.d("ScrimView", str2);
            }
            scrimView2.setRenderEffect(null);
        }
        ScrimState scrimState = this.mState;
        if (scrimState == ScrimState.PULSING || scrimState == ScrimState.AOD) {
            if (this.mKeyguardOccluded) {
                this.mBehindAlpha = 1.0f;
            } else {
                this.mBehindAlpha = 0.0f;
            }
        }
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway) {
            this.mNotificationsAlpha = 0.0f;
        }
        if (this.mKeyguardOccluded && (scrimState == ScrimState.KEYGUARD || scrimState == ScrimState.SHADE_LOCKED)) {
            this.mBehindAlpha = 0.0f;
            this.mNotificationsAlpha = 0.0f;
        }
        setScrimAlpha(this.mScrimInFront, this.mInFrontAlpha);
        setScrimAlpha(this.mScrimBehind, this.mBehindAlpha);
        setScrimAlpha(this.mNotificationsScrim, this.mNotificationsAlpha);
        onFinished(this.mCallback, this.mState);
        dispatchScrimsVisible();
    }

    public final void updateThemeColors() {
        if (this.mScrimBehind == null) {
            return;
        }
        int color = this.mContext.getColor(android.R.color.materialColorTextPrimaryInverse);
        int color2 = this.mContext.getColor(android.R.color.materialColorSecondary);
        this.mColors.setMainColor(color);
        this.mColors.setSecondaryColor(color2);
        this.mColors.setSupportsDarkText(!ContrastColorUtil.isColorDark(color));
        Context context = this.mContext;
        boolean zIsBlurCurrentlySupported = isBlurCurrentlySupported();
        int iShadePanel = zIsBlurCurrentlySupported ? ShadeColors.shadePanel(context, zIsBlurCurrentlySupported, true) : context.getColor(R.color.bouncer_fallback_bg);
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.setBouncerSurfaceColor(iShadePanel);
            scrimState.setShadePanelColor(ShadeColors.shadePanel(this.mContext, isBlurCurrentlySupported(), true));
            Context context2 = this.mContext;
            scrimState.setNotificationScrimColor(isBlurCurrentlySupported() ? ColorUtils.setAlphaComponent(context2.getColor(R.color.notification_scrim_base), 127) : context2.getColor(R.color.notification_scrim_fallback));
        }
        this.mNeedsDrawableColorUpdate = true;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onFinished();

        default void onCancelled() {
        }

        default void onDisplayBlanked() {
        }
    }
}
