package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.WindowManager;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.DejankUtils;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnlockedScreenOffAnimationController implements WakefulnessLifecycle.Observer, ScreenOffAnimation {
    public float animatorDurationScale = 1.0f;
    public final UnlockedScreenOffAnimationController$animatorDurationScaleObserver$1 animatorDurationScaleObserver;
    public CentralSurfacesImpl centralSurfaces;
    public Boolean decidedToAnimateGoingToSleep;
    public final Lazy displayStateInteractorLazy;
    public final Lazy dozeParameters;
    public final GlobalSettings globalSettings;
    public final Handler handler;
    public boolean initialized;
    public final InteractionJankMonitor interactionJankMonitor;
    public boolean lightRevealAnimationPlaying;
    public final ValueAnimator lightRevealAnimator;
    public LightRevealScrim lightRevealScrim;
    public final Lazy notifShadeWindowControllerLazy;
    public final PowerManager powerManager;
    public LightRevealEffect revealEffect;
    public final Lazy shadeLockscreenInteractorLazy;
    public boolean shouldAnimateInKeyguard;
    public final UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 startLightRevealCallback;
    public final StatusBarStateControllerImpl statusBarStateControllerImpl;
    public final WakefulnessLifecycle wakefulnessLifecycle;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$startAnimation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ UnlockedScreenOffAnimationController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.powerManager.isInteractive(0)) {
                return;
            }
            UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
            if (unlockedScreenOffAnimationController.shouldAnimateInKeyguard) {
                ((ShadeLockscreenInteractor) unlockedScreenOffAnimationController.shadeLockscreenInteractorLazy.get()).showAodUi();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$animatorDurationScaleObserver$1] */
    public UnlockedScreenOffAnimationController(WakefulnessLifecycle wakefulnessLifecycle, StatusBarStateControllerImpl statusBarStateControllerImpl, Lazy lazy, GlobalSettings globalSettings, Lazy lazy2, InteractionJankMonitor interactionJankMonitor, PowerManager powerManager, Lazy lazy3, Lazy lazy4, Handler handler) {
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.statusBarStateControllerImpl = statusBarStateControllerImpl;
        this.dozeParameters = lazy;
        this.globalSettings = globalSettings;
        this.notifShadeWindowControllerLazy = lazy2;
        this.interactionJankMonitor = interactionJankMonitor;
        this.powerManager = powerManager;
        this.shadeLockscreenInteractorLazy = lazy3;
        this.displayStateInteractorLazy = lazy4;
        this.handler = handler;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        UnlockedScreenOffAnimationController$lightRevealAnimator$1$1 unlockedScreenOffAnimationController$lightRevealAnimator$1$1 = new UnlockedScreenOffAnimationController$lightRevealAnimator$1$1();
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(unlockedScreenOffAnimationController$lightRevealAnimator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$lightRevealAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
                unlockedScreenOffAnimationController.lightRevealAnimationPlaying = false;
                unlockedScreenOffAnimationController.interactionJankMonitor.end(40);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                ((DozeParameters) this.this$0.dozeParameters.get()).isMinModeActive();
                UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
                LightRevealScrim lightRevealScrim = unlockedScreenOffAnimationController.lightRevealScrim;
                if (lightRevealScrim == null) {
                    lightRevealScrim = null;
                }
                LightRevealEffect lightRevealEffect = unlockedScreenOffAnimationController.revealEffect;
                lightRevealScrim.setRevealEffect(lightRevealEffect != null ? lightRevealEffect : null);
                UnlockedScreenOffAnimationController unlockedScreenOffAnimationController2 = this.this$0;
                unlockedScreenOffAnimationController2.interactionJankMonitor.begin(((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) unlockedScreenOffAnimationController2.notifShadeWindowControllerLazy.get())).mWindowRootView, 40);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }
        });
        this.lightRevealAnimator = valueAnimatorOfFloat;
        UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 = new UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1();
        unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startLightRevealCallback = unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1;
        this.animatorDurationScaleObserver = new ContentObserver() { // from class: com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$animatorDurationScaleObserver$1
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
                String string = ((GlobalSettingsImpl) unlockedScreenOffAnimationController.globalSettings).getString("animator_duration_scale");
                float f = 1.0f;
                if (string != null) {
                    try {
                        f = Float.parseFloat(string);
                    } catch (NumberFormatException unused) {
                    }
                }
                unlockedScreenOffAnimationController.animatorDurationScale = WindowManager.fixScale(f);
            }
        };
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final void initialize(CentralSurfaces centralSurfaces, ShadeViewController shadeViewController, LightRevealScrim lightRevealScrim) {
        this.initialized = true;
        this.lightRevealScrim = lightRevealScrim;
        this.revealEffect = lightRevealScrim.revealEffect;
        this.centralSurfaces = (CentralSurfacesImpl) centralSurfaces;
        GlobalSettings globalSettings = this.globalSettings;
        String string = ((GlobalSettingsImpl) globalSettings).getString("animator_duration_scale");
        float f = 1.0f;
        if (string != null) {
            try {
                f = Float.parseFloat(string);
            } catch (NumberFormatException unused) {
            }
        }
        this.animatorDurationScale = WindowManager.fixScale(f);
        globalSettings.registerContentObserverSync(Settings.Global.getUriFor("animator_duration_scale"), false, this.animatorDurationScaleObserver);
        this.wakefulnessLifecycle.mObservers.add(this);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isAnimationPlaying() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isKeyguardShowDelayed() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        if (((DozeParameters) this.dozeParameters.get()).canControlUnlockedScreenOff()) {
            CentralSurfacesImpl centralSurfacesImpl = this.centralSurfaces;
            if (centralSurfacesImpl == null) {
                centralSurfacesImpl = null;
            }
            centralSurfacesImpl.updateIsKeyguard(true);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        this.decidedToAnimateGoingToSleep = null;
        this.shouldAnimateInKeyguard = false;
        boolean z = DejankUtils.STRICT_MODE_ENABLED;
        Assert.isMainThread();
        ArrayList arrayList = DejankUtils.sPendingRunnables;
        UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 = this.startLightRevealCallback;
        arrayList.remove(unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1);
        DejankUtils.sHandler.removeCallbacks(unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1);
        this.lightRevealAnimator.cancel();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean overrideNotificationsDozeAmount() {
        return shouldPlayUnlockedScreenOffAnimation() && this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldDelayDisplayDozeTransition() {
        return shouldPlayUnlockedScreenOffAnimation();
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldDelayKeyguardShow() {
        return shouldPlayUnlockedScreenOffAnimation();
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldHideScrimOnWakeUp() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldPlayAnimation() {
        return shouldPlayUnlockedScreenOffAnimation();
    }

    public final boolean shouldPlayUnlockedScreenOffAnimation() {
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.statusBarStateControllerImpl;
        if (!this.initialized || !((DozeParameters) this.dozeParameters.get()).canControlUnlockedScreenOff() || Intrinsics.areEqual(this.decidedToAnimateGoingToSleep, Boolean.FALSE)) {
            return false;
        }
        String string = ((GlobalSettingsImpl) this.globalSettings).getString("animator_duration_scale");
        float f = 1.0f;
        if (string != null) {
            try {
                f = Float.parseFloat(string);
            } catch (NumberFormatException unused) {
            }
        }
        if (f == 0.0f) {
            return false;
        }
        CentralSurfacesImpl centralSurfacesImpl = this.centralSurfaces;
        return (!(centralSurfacesImpl == null || statusBarStateControllerImpl.mIsExpanded) || this.lightRevealAnimationPlaying) && statusBarStateControllerImpl.mState == 0 && centralSurfacesImpl != null && !((Boolean) ((DisplayStateInteractorImpl) ((DisplayStateInteractor) this.displayStateInteractorLazy.get())).isDefaultDisplayOff.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldShowAodIconsWhenShade() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean startAnimation() {
        if (!shouldPlayUnlockedScreenOffAnimation()) {
            this.decidedToAnimateGoingToSleep = Boolean.FALSE;
            return false;
        }
        this.decidedToAnimateGoingToSleep = Boolean.TRUE;
        ((DozeParameters) this.dozeParameters.get()).isMinModeActive();
        this.shouldAnimateInKeyguard = true;
        this.lightRevealAnimator.setDuration(500L);
        DejankUtils.postAfterTraversal(this.startLightRevealCallback);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.handler.postDelayed(anonymousClass1, (long) (600 * this.animatorDurationScale));
        return true;
    }
}
