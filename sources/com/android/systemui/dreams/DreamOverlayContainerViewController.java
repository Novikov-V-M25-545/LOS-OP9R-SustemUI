package com.android.systemui.dreams;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.DreamManager;
import android.graphics.Region;
import android.os.Handler;
import android.util.MathUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import com.android.compose.animation.scene.OverlayKey;
import com.android.dream.lowlight.LowLightTransitionCoordinator;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.ambient.touch.scrim.BouncerlessScrimController;
import com.android.systemui.ambient.touch.scrim.BouncerlessScrimController$$ExternalSyntheticLambda2;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.log.core.Logger;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.touch.TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayContainerViewController extends ViewController {
    public boolean mAnyBouncerShowing;
    public CoroutineDispatcher mBackgroundDispatcher;
    public boolean mBouncerAnimating;
    public AnonymousClass2 mBouncerExpansionCallback;
    public AnonymousClass1 mBouncerlessExpansionCallback;
    public BouncerlessScrimController mBouncerlessScrimController;
    public long mBurnInProtectionUpdateInterval;
    public CommunalInteractor mCommunalInteractor;
    public ComplicationHostViewController mComplicationHostViewController;
    public DreamManager mDreamManager;
    public DreamOverlayAnimationsController mDreamOverlayAnimationsController;
    public int mDreamOverlayMaxTranslationY;
    public DreamOverlayStateController.Callback mDreamOverlayStateCallback;
    public boolean mExitingLowLight;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 mFlowHandle;
    public Handler mHandler;
    public long mJitterStartTimeMillis;
    public KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public LowLightTransitionCoordinator mLowLightTransitionCoordinator;
    public int mMaxBurnInOffset;
    public long mMillisUntilFullJitter;
    public PrimaryBouncerCallbackInteractor mPrimaryBouncerCallbackInteractor;
    public ShadeInteractor mShadeInteractor;
    public DreamOverlayStateController mStateController;
    public AmbientStatusBarViewController mStatusBarViewController;
    public TouchInsetManager.TouchInsetSession mTouchInsetSession;
    public boolean mWakingUpFromSwipe;

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayContainerViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ DreamOverlayContainerViewController this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayContainerViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback {
        public /* synthetic */ DreamOverlayContainerViewController this$0;

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onExpansionChanged(float f) {
            DreamOverlayContainerViewController dreamOverlayContainerViewController = this.this$0;
            if (dreamOverlayContainerViewController.mBouncerAnimating) {
                DreamOverlayContainerViewController.m2288$$Nest$mupdateTransitionState(dreamOverlayContainerViewController, f);
            }
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyHidden() {
            this.this$0.mBouncerAnimating = false;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyShown() {
            this.this$0.mBouncerAnimating = false;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToHide() {
            this.this$0.mBouncerAnimating = true;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToShow() {
            this.this$0.mBouncerAnimating = true;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onVisibilityChanged(boolean z) {
            if (z) {
                return;
            }
            DreamOverlayContainerViewController.m2288$$Nest$mupdateTransitionState(this.this$0, 1.0f);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayContainerViewController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements DreamOverlayStateController.Callback {
        public /* synthetic */ DreamOverlayContainerViewController this$0;

        @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
        public final void onExitLowLight() {
            this.this$0.mExitingLowLight = true;
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mupdateTransitionState, reason: not valid java name */
    public static void m2288$$Nest$mupdateTransitionState(DreamOverlayContainerViewController dreamOverlayContainerViewController, float f) {
        Iterator it = Arrays.asList(1, 2).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            float fAboutToShowBouncerProgress = 1.0f;
            PathInterpolator pathInterpolator = (PathInterpolator) Interpolators.LINEAR_OUT_SLOW_IN;
            float interpolation = pathInterpolator.getInterpolation(iIntValue == 1 ? MathUtils.constrain((f - 0.94f) / 0.06f, 0.0f, 1.0f) : BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(f + 0.03f));
            if (iIntValue != 1) {
                fAboutToShowBouncerProgress = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(0.03f + f);
            } else if (f < 0.98f) {
                fAboutToShowBouncerProgress = ((double) f) < 0.93d ? 0.0f : (f - 0.93f) / 0.05f;
            }
            float fLerp = MathUtils.lerp(-dreamOverlayContainerViewController.mDreamOverlayMaxTranslationY, 0, pathInterpolator.getInterpolation(fAboutToShowBouncerProgress));
            List viewsAtPosition = dreamOverlayContainerViewController.mComplicationHostViewController.getViewsAtPosition(iIntValue);
            DreamOverlayContainerViewController$$ExternalSyntheticLambda3 dreamOverlayContainerViewController$$ExternalSyntheticLambda3 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda3();
            dreamOverlayContainerViewController$$ExternalSyntheticLambda3.f$0 = interpolation;
            dreamOverlayContainerViewController$$ExternalSyntheticLambda3.f$1 = fLerp;
            VarHandle.storeStoreFence();
            viewsAtPosition.forEach(dreamOverlayContainerViewController$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mStateController.addCallback(this.mDreamOverlayStateCallback);
        this.mStatusBarViewController.init();
        this.mComplicationHostViewController.init();
        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.mDreamOverlayAnimationsController;
        View view = this.mView;
        dreamOverlayAnimationsController.view = view;
        dreamOverlayAnimationsController.mLifecycleFlowHandle = RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new DreamOverlayAnimationsController$init$1(dreamOverlayAnimationsController, null), 3);
        this.mLowLightTransitionCoordinator.mLowLightEnterListener = this;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mWakingUpFromSwipe = false;
        this.mJitterStartTimeMillis = System.currentTimeMillis();
        Handler handler = this.mHandler;
        DreamOverlayContainerViewController$$ExternalSyntheticLambda0 dreamOverlayContainerViewController$$ExternalSyntheticLambda0 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda0();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(dreamOverlayContainerViewController$$ExternalSyntheticLambda0, this.mBurnInProtectionUpdateInterval);
        PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor = this.mPrimaryBouncerCallbackInteractor;
        AnonymousClass2 anonymousClass2 = this.mBouncerExpansionCallback;
        if (!primaryBouncerCallbackInteractor.expansionCallbacks.contains(anonymousClass2)) {
            primaryBouncerCallbackInteractor.expansionCallbacks.add(anonymousClass2);
        }
        BouncerlessScrimController bouncerlessScrimController = this.mBouncerlessScrimController;
        AnonymousClass1 anonymousClass1 = this.mBouncerlessExpansionCallback;
        Executor executor = bouncerlessScrimController.mExecutor;
        int i = 1;
        BouncerlessScrimController$$ExternalSyntheticLambda2 bouncerlessScrimController$$ExternalSyntheticLambda2 = new BouncerlessScrimController$$ExternalSyntheticLambda2(i);
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$0 = bouncerlessScrimController;
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$1 = anonymousClass1;
        VarHandle.storeStoreFence();
        executor.execute(bouncerlessScrimController$$ExternalSyntheticLambda2);
        Region regionObtain = Region.obtain();
        ((DreamOverlayContainerView) this.mView).getRootSurfaceControl().setTouchableRegion(regionObtain);
        regionObtain.recycle();
        View view = this.mView;
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.mKeyguardTransitionInteractor;
        OverlayKey overlayKey = Overlays.Bouncer;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.PRIMARY_BOUNCER));
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(KeyguardState.ALTERNATE_BOUNCER);
        StateFlow stateFlowIsAnyExpanded = ((ShadeInteractorImpl) this.mShadeInteractor).baseShadeInteractor.isAnyExpanded();
        ReadonlySharedFlow readonlySharedFlow = this.mCommunalInteractor.isCommunalShowing;
        DreamOverlayContainerViewController$$ExternalSyntheticLambda1 dreamOverlayContainerViewController$$ExternalSyntheticLambda1 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda1();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(JavaAdapterKt.combineFlows(flowDistinctUntilChanged, flowIsFinishedIn, stateFlowIsAnyExpanded, readonlySharedFlow, dreamOverlayContainerViewController$$ExternalSyntheticLambda1));
        DreamManager dreamManager = this.mDreamManager;
        Objects.requireNonNull(dreamManager);
        DreamOverlayContainerViewController$$ExternalSyntheticLambda2 dreamOverlayContainerViewController$$ExternalSyntheticLambda2 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda2();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda2.f$0 = dreamManager;
        VarHandle.storeStoreFence();
        this.mFlowHandle = JavaAdapterKt.collectFlow$default(view, flowDistinctUntilChanged2, dreamOverlayContainerViewController$$ExternalSyntheticLambda2, this.mBackgroundDispatcher, 16);
        int i2 = 2;
        if (this.mStateController.containsState(2)) {
            return;
        }
        DreamOverlayAnimationsController dreamOverlayAnimationsController = this.mDreamOverlayAnimationsController;
        boolean z = this.mExitingLowLight;
        dreamOverlayAnimationsController.cancelAnimations();
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[3];
        View view2 = dreamOverlayAnimationsController.view;
        if (view2 == null) {
            view2 = null;
        }
        float f = dreamOverlayAnimationsController.mDreamBlurRadius;
        long j = dreamOverlayAnimationsController.mDreamInBlurAnimDurationMs;
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        DreamOverlayAnimationsController$blurAnimator$1$1 dreamOverlayAnimationsController$blurAnimator$1$1 = new DreamOverlayAnimationsController$blurAnimator$1$1();
        dreamOverlayAnimationsController$blurAnimator$1$1.this$0 = dreamOverlayAnimationsController;
        dreamOverlayAnimationsController$blurAnimator$1$1.$view = view2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dreamOverlayAnimationsController$blurAnimator$1$1);
        animatorArr[0] = valueAnimatorOfFloat;
        animatorArr[1] = DreamOverlayAnimationsController.alphaAnimator$default(dreamOverlayAnimationsController, 0.0f, 1.0f, dreamOverlayAnimationsController.mDreamInComplicationsAnimDurationMs, 0, Interpolators.LINEAR, 24);
        animatorArr[2] = DreamOverlayAnimationsController.translationYAnimator$default(dreamOverlayAnimationsController, dreamOverlayAnimationsController.mDreamInTranslationYDistance * (z ? -1 : 1), 0.0f, dreamOverlayAnimationsController.mDreamInTranslationYDurationMs, interpolator, 24);
        animatorSet.playTogether(animatorArr);
        DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(i2);
        dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1.this$0 = dreamOverlayAnimationsController;
        VarHandle.storeStoreFence();
        animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1);
        DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12 = new DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(i);
        dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12.this$0 = dreamOverlayAnimationsController;
        VarHandle.storeStoreFence();
        animatorSet.addListener(dreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$12);
        animatorSet.start();
        Logger.d$default(dreamOverlayAnimationsController.logger, "Dream overlay entry animations started.", null, 2, null);
        dreamOverlayAnimationsController.mAnimator = animatorSet;
        this.mExitingLowLight = false;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.mFlowHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
            this.mFlowHandle = null;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor = this.mPrimaryBouncerCallbackInteractor;
        primaryBouncerCallbackInteractor.expansionCallbacks.remove(this.mBouncerExpansionCallback);
        BouncerlessScrimController bouncerlessScrimController = this.mBouncerlessScrimController;
        AnonymousClass1 anonymousClass1 = this.mBouncerlessExpansionCallback;
        Executor executor = bouncerlessScrimController.mExecutor;
        BouncerlessScrimController$$ExternalSyntheticLambda2 bouncerlessScrimController$$ExternalSyntheticLambda2 = new BouncerlessScrimController$$ExternalSyntheticLambda2(0);
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$0 = bouncerlessScrimController;
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$1 = anonymousClass1;
        VarHandle.storeStoreFence();
        executor.execute(bouncerlessScrimController$$ExternalSyntheticLambda2);
        TouchInsetManager.TouchInsetSession touchInsetSession = this.mTouchInsetSession;
        Executor executor2 = touchInsetSession.mExecutor;
        TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 = new TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1(0);
        touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1.f$0 = touchInsetSession;
        VarHandle.storeStoreFence();
        executor2.execute(touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1);
        this.mDreamOverlayAnimationsController.cancelAnimations();
    }
}
