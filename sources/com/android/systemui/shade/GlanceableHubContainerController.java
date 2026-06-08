package com.android.systemui.shade;

import android.graphics.Insets;
import android.graphics.Rect;
import android.util.ArraySet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.compose.CommunalContent;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColorsImpl;
import com.android.systemui.communal.util.UserTouchActivityNotifier;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GlanceableHubContainerController implements LifecycleOwner {
    public final AmbientStatusBarSection ambientStatusBarSection;
    public final DaggerReferenceGlobalRootComponent.AmbientTouchComponentFactory ambientTouchComponentFactory;
    public boolean anyBouncerShowing;
    public final CommunalColorsImpl communalColors;
    public View communalContainerView;
    public CommunalWrapper communalContainerWrapper;
    public final CommunalContent communalContent;
    public final CommunalInteractor communalInteractor;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final CommunalViewModel communalViewModel;
    public final SceneDataSourceDelegator dataSourceDelegator;
    public boolean hubShowing;
    public boolean inEditModeTransition;
    public boolean isDreaming;
    public boolean isTrackingHubTouch;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardMediaController keyguardMediaController;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this, true);
    public final LockscreenSmartspaceController lockscreenSmartspaceController;
    public final Logger logger;
    public final NotificationStackScrollLayoutController notificationStackScrollLayoutController;
    public boolean onLockscreen;
    public boolean shadeConsumingTouches;
    public final ShadeInteractor shadeInteractor;
    public boolean shadeShowing;
    public boolean shadeShowingAndConsumingTouches;
    public boolean swipeToHubEnabled;
    public final GlanceableHubContainerController$touchLifecycleLogger$1 touchLifecycleLogger;
    public TouchMonitor touchMonitor;
    public boolean touchTakenByKeyguardGesture;
    public boolean userNotInteractiveAtShadeFullyExpanded;
    public final UserTouchActivityNotifier userTouchActivityNotifier;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CommunalWrapper extends FrameLayout {
        public CommunalSettingsInteractor communalSettingsInteractor;
        public Set consumers;

        @Override // android.view.View
        public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
            if (!this.communalSettingsInteractor.repository.getV2FlagEnabled() || getResources().getConfiguration().orientation != 2) {
                return super.onApplyWindowInsets(windowInsets);
            }
            Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout());
            if (insets.left > 0 || insets.right > 0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
                layoutParams.setMargins(0, layoutParams.topMargin, 0, layoutParams.bottomMargin);
            }
            return WindowInsets.CONSUMED;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public final void requestDisallowInterceptTouchEvent(boolean z) {
            Iterator it = this.consumers.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Boolean.valueOf(z));
            }
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public GlanceableHubContainerController(CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalViewModel communalViewModel, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeInteractor shadeInteractor, CommunalColorsImpl communalColorsImpl, DaggerReferenceGlobalRootComponent.AmbientTouchComponentFactory ambientTouchComponentFactory, CommunalContent communalContent, SceneDataSourceDelegator sceneDataSourceDelegator, NotificationStackScrollLayoutController notificationStackScrollLayoutController, KeyguardMediaController keyguardMediaController, LockscreenSmartspaceController lockscreenSmartspaceController, UserTouchActivityNotifier userTouchActivityNotifier, AmbientStatusBarSection ambientStatusBarSection, LogBuffer logBuffer) {
        this.communalInteractor = communalInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalViewModel = communalViewModel;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.shadeInteractor = shadeInteractor;
        this.communalColors = communalColorsImpl;
        this.ambientTouchComponentFactory = ambientTouchComponentFactory;
        this.communalContent = communalContent;
        this.dataSourceDelegator = sceneDataSourceDelegator;
        this.notificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.keyguardMediaController = keyguardMediaController;
        this.lockscreenSmartspaceController = lockscreenSmartspaceController;
        this.userTouchActivityNotifier = userTouchActivityNotifier;
        this.ambientStatusBarSection = ambientStatusBarSection;
        this.logger = new Logger(logBuffer, "GlanceableHubContainer");
        GlanceableHubContainerController$touchLifecycleLogger$1 glanceableHubContainerController$touchLifecycleLogger$1 = new GlanceableHubContainerController$touchLifecycleLogger$1();
        glanceableHubContainerController$touchLifecycleLogger$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchLifecycleLogger = glanceableHubContainerController$touchLifecycleLogger$1;
    }

    public static final void access$updateTouchHandlingState(GlanceableHubContainerController glanceableHubContainerController) {
        LifecycleRegistry lifecycleRegistry = glanceableHubContainerController.lifecycleRegistry;
        if (!glanceableHubContainerController.hubShowing || glanceableHubContainerController.shadeShowingAndConsumingTouches || glanceableHubContainerController.anyBouncerShowing || glanceableHubContainerController.inEditModeTransition) {
            lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
        } else {
            lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    public final View initView$frameworks__base__packages__SystemUI__android_common__SystemUI_core(View view) {
        if (this.communalContainerView != null) {
            throw new RuntimeException("Communal view has already been initialized");
        }
        TouchMonitor touchMonitor = this.touchMonitor;
        if (touchMonitor != null) {
            touchMonitor.destroy();
            this.touchMonitor = null;
        }
        TouchMonitor touchMonitor2 = ((DaggerReferenceGlobalRootComponent.AmbientTouchComponentImpl) this.ambientTouchComponentFactory.create(this, new HashSet(), "GlanceableHubContainer", 1)).getTouchMonitor();
        touchMonitor2.init();
        this.touchMonitor = touchMonitor2;
        GlanceableHubContainerController$touchLifecycleLogger$1 glanceableHubContainerController$touchLifecycleLogger$1 = this.touchLifecycleLogger;
        LifecycleRegistry lifecycleRegistry = this.lifecycleRegistry;
        lifecycleRegistry.addObserver(glanceableHubContainerController$touchLifecycleLogger$1);
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        this.communalContainerView = view;
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        Flow flowAny = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardInteractor.primaryBouncerShowing, keyguardInteractor.alternateBouncerShowing}));
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$3 = new GlanceableHubContainerController$initView$3(0);
        glanceableHubContainerController$initView$3.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowAny, glanceableHubContainerController$initView$3, null, 24);
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.keyguardTransitionInteractor;
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(keyguardState);
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$32 = new GlanceableHubContainerController$initView$3(5);
        glanceableHubContainerController$initView$32.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowIsFinishedIn, glanceableHubContainerController$initView$32, null, 24);
        CommunalInteractor communalInteractor = this.communalInteractor;
        ReadonlyStateFlow readonlyStateFlow = communalInteractor.isCommunalVisible;
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$33 = new GlanceableHubContainerController$initView$3(6);
        glanceableHubContainerController$initView$33.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, readonlyStateFlow, glanceableHubContainerController$initView$33, null, 24);
        ReadonlyStateFlow readonlyStateFlow2 = communalInteractor.editActivityShowing;
        Edge.Companion companion = Edge.Companion;
        Flow flowAny2 = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{readonlyStateFlow2, keyguardTransitionInteractor.isInTransition(new Edge.StateToState(KeyguardState.GONE, KeyguardState.GLANCEABLE_HUB), null)}));
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$34 = new GlanceableHubContainerController$initView$3(7);
        glanceableHubContainerController$initView$34.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowAny2, glanceableHubContainerController$initView$34, null, 24);
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) this.shadeInteractor;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(shadeInteractorImpl.isAnyFullyExpanded, shadeInteractorImpl.isUserInteracting, shadeInteractorImpl.isShadeFullyCollapsed, shadeInteractorImpl.baseShadeInteractor.isQsExpanded(), GlanceableHubContainerController$initView$9.INSTANCE);
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$35 = new GlanceableHubContainerController$initView$3(1);
        glanceableHubContainerController$initView$35.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, glanceableHubContainerController$initView$35, null, 24);
        ReadonlyStateFlow readonlyStateFlow3 = keyguardInteractor.isDreaming;
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$36 = new GlanceableHubContainerController$initView$3(2);
        glanceableHubContainerController$initView$36.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, readonlyStateFlow3, glanceableHubContainerController$initView$36, null, 24);
        Flow flow = (Flow) this.communalViewModel.swipeToHubEnabled$delegate.getValue();
        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$37 = new GlanceableHubContainerController$initView$3(3);
        glanceableHubContainerController$initView$37.this$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow$default(view, flow, glanceableHubContainerController$initView$37, null, 24);
        CommunalWrapper communalWrapper = new CommunalWrapper(view.getContext());
        communalWrapper.communalSettingsInteractor = this.communalSettingsInteractor;
        communalWrapper.consumers = new ArraySet();
        VarHandle.storeStoreFence();
        this.communalContainerWrapper = communalWrapper;
        communalWrapper.addView(this.communalContainerView);
        CommunalWrapper communalWrapper2 = this.communalContainerWrapper;
        if (communalWrapper2 != null) {
            Flow flow2 = this.communalSceneInteractor.isCommunalSceneTransitioning;
            GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$38 = new GlanceableHubContainerController$initView$3(4);
            glanceableHubContainerController$initView$38.this$0 = this;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow$default(communalWrapper2, flow2, glanceableHubContainerController$initView$38, null, 24);
        }
        Logger.d$default(this.logger, "Hub container initialized", null, 2, null);
        CommunalWrapper communalWrapper3 = this.communalContainerWrapper;
        communalWrapper3.getClass();
        return communalWrapper3;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        CommunalWrapper communalWrapper;
        if (this.communalContainerView != null) {
            boolean zIsBelowLastNotification = this.notificationStackScrollLayoutController.mView.isBelowLastNotification(motionEvent.getX(), motionEvent.getY());
            boolean z2 = !zIsBelowLastNotification;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            KeyguardMediaController keyguardMediaController = this.keyguardMediaController;
            keyguardMediaController.getClass();
            Rect rect = new Rect();
            UniqueObjectHostView uniqueObjectHostView = keyguardMediaController.mediaHost.hostView;
            if (uniqueObjectHostView == null) {
                uniqueObjectHostView = null;
            }
            uniqueObjectHostView.getBoundsOnScreen(rect);
            boolean zContains = rect.contains(x, y);
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            Iterator it = this.lockscreenSmartspaceController.smartspaceViews.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object obj = (BcSmartspaceDataPlugin.SmartspaceView) it.next();
                Rect rect2 = new Rect();
                ((View) obj).getBoundsOnScreen(rect2);
                if (rect2.contains(x2, y2)) {
                    z = true;
                    break;
                }
            }
            boolean v2FlagEnabled = this.communalSettingsInteractor.repository.getV2FlagEnabled();
            boolean z3 = this.hubShowing;
            Logger logger = this.logger;
            if (!z3 && (!zIsBelowLastNotification || zContains || z || !this.swipeToHubEnabled)) {
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(0), null);
                logMessageObtain.setBool1(z2);
                logMessageObtain.setBool2(zContains);
                logMessageObtain.setBool3(z);
                logMessageObtain.setBool4(v2FlagEnabled);
                logger.getBuffer().commit(logMessageObtain);
                return false;
            }
            boolean z4 = motionEvent.getActionMasked() == 0;
            boolean z5 = motionEvent.getActionMasked() == 1;
            boolean z6 = motionEvent.getActionMasked() == 2;
            boolean z7 = motionEvent.getActionMasked() == 3;
            boolean z8 = this.anyBouncerShowing || this.shadeConsumingTouches || this.shadeShowing;
            if ((z4 || z6) && !z8) {
                if (z4) {
                    LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(1), null);
                    logMessageObtain2.setInt1((int) motionEvent.getX());
                    logMessageObtain2.setInt2((int) motionEvent.getY());
                    logMessageObtain2.setBool1(this.hubShowing);
                    logMessageObtain2.setBool2(this.isDreaming);
                    logMessageObtain2.setBool3(this.onLockscreen);
                    logger.getBuffer().commit(logMessageObtain2);
                }
                this.isTrackingHubTouch = true;
            }
            if (this.isTrackingHubTouch) {
                boolean z9 = this.onLockscreen && (this.shadeConsumingTouches || this.anyBouncerShowing);
                if (z9 != this.touchTakenByKeyguardGesture && z9) {
                    Logger.d$default(logger, "Lock screen touch consumed by shade or bouncer, ignoring subsequent touches", null, 2, null);
                }
                this.touchTakenByKeyguardGesture = z9;
                if (z5 || z7) {
                    LogMessage logMessageObtain3 = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(2), null);
                    logMessageObtain3.setInt1((int) motionEvent.getX());
                    logMessageObtain3.setInt2((int) motionEvent.getY());
                    logMessageObtain3.setBool1(z5);
                    logMessageObtain3.setBool2(this.shadeConsumingTouches);
                    logMessageObtain3.setBool3(this.anyBouncerShowing);
                    logger.getBuffer().commit(logMessageObtain3);
                    this.isTrackingHubTouch = false;
                    this.touchTakenByKeyguardGesture = false;
                }
                UserTouchActivityNotifier userTouchActivityNotifier = this.userTouchActivityNotifier;
                if (this.inEditModeTransition) {
                    return true;
                }
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ref$BooleanRef.element = this.hubShowing;
                try {
                    if (!this.touchTakenByKeyguardGesture && (communalWrapper = this.communalContainerWrapper) != null) {
                        GlanceableHubContainerController$initView$3 glanceableHubContainerController$initView$3 = new GlanceableHubContainerController$initView$3(8);
                        glanceableHubContainerController$initView$3.this$0 = ref$BooleanRef;
                        VarHandle.storeStoreFence();
                        ((ArraySet) communalWrapper.consumers).add(glanceableHubContainerController$initView$3);
                        try {
                            communalWrapper.dispatchTouchEvent(motionEvent);
                            ((ArraySet) communalWrapper.consumers).clear();
                        } catch (Throwable th) {
                            ((ArraySet) communalWrapper.consumers).clear();
                            throw th;
                        }
                    }
                    boolean z10 = ref$BooleanRef.element;
                    if (z10) {
                        userTouchActivityNotifier.notifyActivity(motionEvent);
                    }
                    return z10;
                } catch (Throwable th2) {
                    if (ref$BooleanRef.element) {
                        userTouchActivityNotifier.notifyActivity(motionEvent);
                    }
                    throw th2;
                }
            }
        }
        return false;
    }
}
