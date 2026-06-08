package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.ToAodFoldTransitionInteractor;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.ShadeFoldAnimator;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.ScreenOffAnimation;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldAodAnimationController implements CallbackController, ScreenOffAnimation, WakefulnessLifecycle.Observer {
    public boolean alwaysOnEnabled;
    public ExecutorImpl.ExecutionToken cancelAnimation;
    public Context context;
    public DeviceStateManager deviceStateManager;
    public FoldToAodLatencyTracker foldToAodLatencyTracker;
    public Lazy foldTransitionInteractor;
    public GlobalSettings globalSettings;
    public boolean isAnimationPlaying;
    public boolean isFoldHandled;
    public boolean isFolded;
    public boolean isScrimOpaque;
    public Lazy keyguardInteractor;
    public LatencyTracker latencyTracker;
    public DelayableExecutor mainExecutor;
    public PendingTasksContainer.AnonymousClass1 pendingScrimReadyCallback;
    public boolean shouldPlayAnimation;
    public FoldAodAnimationController$onScreenTurnedOn$1 startAnimationRunnable;
    public ArrayList statusListeners;
    public WakefulnessLifecycle wakefulnessLifecycle;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface FoldAodAnimationStatus {
        void onFoldToAodAnimationChanged();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FoldListener extends DeviceStateManager.FoldStateListener {

        /* JADX INFO: renamed from: com.android.systemui.unfold.FoldAodAnimationController$FoldListener$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Consumer {
            public /* synthetic */ FoldAodAnimationController this$0;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    this.this$0.isFoldHandled = false;
                }
                this.this$0.isFolded = bool.booleanValue();
                if (bool.booleanValue()) {
                    FoldAodAnimationController foldAodAnimationController = this.this$0.foldToAodLatencyTracker.this$0;
                    if (foldAodAnimationController.shouldStartAnimation()) {
                        foldAodAnimationController.latencyTracker.onActionStart(18);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FoldToAodLatencyTracker {
        public /* synthetic */ FoldAodAnimationController this$0;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.statusListeners.add((FoldAodAnimationStatus) obj);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final void initialize(CentralSurfaces centralSurfaces, ShadeViewController shadeViewController, LightRevealScrim lightRevealScrim) {
        ToAodFoldTransitionInteractor toAodFoldTransitionInteractor = (ToAodFoldTransitionInteractor) this.foldTransitionInteractor.get();
        ShadeFoldAnimator shadeFoldAnimator$1 = shadeViewController.getShadeFoldAnimator$1();
        toAodFoldTransitionInteractor.getClass();
        toAodFoldTransitionInteractor.parentAnimator = shadeFoldAnimator$1 instanceof NotificationPanelViewController.ShadeFoldAnimatorImpl ? (NotificationPanelViewController.ShadeFoldAnimatorImpl) shadeFoldAnimator$1 : null;
        DeviceStateManager deviceStateManager = this.deviceStateManager;
        DelayableExecutor delayableExecutor = this.mainExecutor;
        Context context = this.context;
        FoldListener.AnonymousClass1 anonymousClass1 = new FoldListener.AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(delayableExecutor, new FoldListener(context, anonymousClass1));
        this.wakefulnessLifecycle.mObservers.add(this);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isAnimationPlaying() {
        return this.isAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isKeyguardHideDelayed() {
        return this.isAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final void onAlwaysOnChanged(boolean z) {
        this.alwaysOnEnabled = z;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final void onScrimOpaqueChanged(boolean z) {
        this.isScrimOpaque = z;
        if (z) {
            PendingTasksContainer.AnonymousClass1 anonymousClass1 = this.pendingScrimReadyCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.run();
            }
            this.pendingScrimReadyCallback = null;
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        if (this.isAnimationPlaying) {
            this.foldToAodLatencyTracker.this$0.latencyTracker.onActionCancel(18);
            ExecutorImpl.ExecutionToken executionToken = this.cancelAnimation;
            if (executionToken != null) {
                executionToken.run();
            }
            NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = ((ToAodFoldTransitionInteractor) this.foldTransitionInteractor.get()).foldAnimator.this$0.parentAnimator;
            if (shadeFoldAnimatorImpl != null) {
                NotificationPanelViewController notificationPanelViewController = shadeFoldAnimatorImpl.this$0;
                notificationPanelViewController.cancelAnimation();
                notificationPanelViewController.resetAlpha();
                notificationPanelViewController.resetTranslation();
            }
        }
        setAnimationState(false);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.statusListeners.remove((FoldAodAnimationStatus) obj);
    }

    public final void setAnimationState(boolean z) {
        this.shouldPlayAnimation = z;
        this.isAnimationPlaying = z;
        ArrayList arrayList = this.statusListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((FoldAodAnimationStatus) obj).onFoldToAodAnimationChanged();
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldAnimateDozingChange() {
        return !this.shouldPlayAnimation;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldDelayDisplayDozeTransition() {
        return this.shouldPlayAnimation;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldPlayAnimation() {
        return this.shouldPlayAnimation;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldShowAodIconsWhenShade() {
        return this.shouldPlayAnimation;
    }

    public final boolean shouldStartAnimation() {
        if (!this.alwaysOnEnabled || this.wakefulnessLifecycle.mLastSleepReason != 13) {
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
        return f != 0.0f;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean startAnimation() {
        if (!shouldStartAnimation()) {
            setAnimationState(false);
            return false;
        }
        setAnimationState(true);
        NotificationPanelViewController.ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = ((ToAodFoldTransitionInteractor) this.foldTransitionInteractor.get()).foldAnimator.this$0.parentAnimator;
        if (shadeFoldAnimatorImpl != null) {
            NotificationPanelViewController notificationPanelViewController = shadeFoldAnimatorImpl.this$0;
            NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
            notificationPanelViewController.setDozing(true, false);
            notificationPanelView.setTranslationX(-notificationPanelView.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start));
            notificationPanelView.setAlpha(0.0f);
        }
        return true;
    }
}
