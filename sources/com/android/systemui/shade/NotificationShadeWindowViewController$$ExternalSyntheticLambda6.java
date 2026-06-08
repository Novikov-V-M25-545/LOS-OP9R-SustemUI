package com.android.systemui.shade;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.window.DesktopExperienceFlags;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.core.Logger;
import com.android.systemui.shade.GlanceableHubContainerController;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.wm.shell.R;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationShadeWindowViewController$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationShadeWindowViewController f$0;

    public /* synthetic */ NotificationShadeWindowViewController$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        NotificationShadeWindowViewController notificationShadeWindowViewController = this.f$0;
        switch (i) {
            case 0:
                NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController = (NotificationPanelUnfoldAnimationController) obj;
                NotificationShadeWindowView notificationShadeWindowView = notificationShadeWindowViewController.mView;
                float dimensionPixelSize = notificationPanelUnfoldAnimationController.context.getResources().getDimensionPixelSize(R.dimen.notification_side_paddings);
                ((UnfoldConstantTranslateAnimator) notificationPanelUnfoldAnimationController.translateAnimator$delegate.getValue()).init(notificationShadeWindowView, dimensionPixelSize);
                ViewGroup viewGroup = (ViewGroup) notificationShadeWindowView.findViewById(R.id.split_shade_status_bar);
                if (viewGroup != null) {
                    ((UnfoldConstantTranslateAnimator) notificationPanelUnfoldAnimationController.translateAnimatorStatusBar$delegate.getValue()).init(viewGroup, dimensionPixelSize);
                }
                DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ShadeWindowGoesAround.FLAG;
                if (desktopExperienceFlag.isTrue()) {
                    if (!desktopExperienceFlag.isTrue()) {
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.shade_window_goes_around to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.");
                        }
                    }
                    CoroutineTracingKt.launchTraced$default(notificationPanelUnfoldAnimationController.backgroundScope, "NotificationPanelUnfoldAnimationController", null, null, new NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1(notificationPanelUnfoldAnimationController, null), 6);
                }
                break;
            case 1:
                GlanceableHubContainerController glanceableHubContainerController = notificationShadeWindowViewController.mGlanceableHubContainerController;
                NotificationShadeWindowView notificationShadeWindowView2 = notificationShadeWindowViewController.mView;
                if (!((Boolean) obj).booleanValue()) {
                    LifecycleRegistry lifecycleRegistry = glanceableHubContainerController.lifecycleRegistry;
                    View view = glanceableHubContainerController.communalContainerView;
                    if (view != null) {
                        ((ViewGroup) view.getParent()).removeView(view);
                        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
                        glanceableHubContainerController.communalContainerView = null;
                    }
                    GlanceableHubContainerController.CommunalWrapper communalWrapper = glanceableHubContainerController.communalContainerWrapper;
                    if (communalWrapper != null) {
                        ((ViewGroup) communalWrapper.getParent()).removeView(communalWrapper);
                        glanceableHubContainerController.communalContainerWrapper = null;
                    }
                    lifecycleRegistry.removeObserver(glanceableHubContainerController.touchLifecycleLogger);
                    TouchMonitor touchMonitor = glanceableHubContainerController.touchMonitor;
                    if (touchMonitor != null) {
                        touchMonitor.destroy();
                        glanceableHubContainerController.touchMonitor = null;
                    }
                    Logger.d$default(glanceableHubContainerController.logger, "Hub container disposed", null, 2, null);
                } else {
                    int iIndexOfChild = notificationShadeWindowView2.indexOfChild(notificationShadeWindowView2.findViewById(R.id.communal_ui_stub));
                    Context context = notificationShadeWindowView2.getContext();
                    glanceableHubContainerController.getClass();
                    ComposeView composeView = new ComposeView(context, null, 0, 6, null);
                    RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new GlanceableHubContainerController$initView$1$1(composeView, glanceableHubContainerController, null), 3);
                    notificationShadeWindowView2.addView(glanceableHubContainerController.initView$frameworks__base__packages__SystemUI__android_common__SystemUI_core(composeView), iIndexOfChild);
                }
                break;
            case 2:
                notificationShadeWindowViewController.getClass();
                notificationShadeWindowViewController.mIsOcclusionTransitionRunning = ((TransitionStep) obj).transitionState == TransitionState.RUNNING;
                break;
            case 3:
                notificationShadeWindowViewController.setExpandAnimationRunning(((Boolean) obj).booleanValue());
                break;
            case 4:
                notificationShadeWindowViewController.mDepthController.setBrightnessMirrorVisible(((Boolean) obj).booleanValue());
                break;
            default:
                ((UnfoldTransitionProgressProvider) obj).addCallback(notificationShadeWindowViewController.mDisableSubpixelTextTransitionListener);
                break;
        }
    }
}
