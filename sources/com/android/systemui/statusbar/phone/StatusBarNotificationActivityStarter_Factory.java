package com.android.systemui.statusbar.phone;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Handler;
import android.service.dreams.IDreamManager;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.LaunchFullScreenIntentProvider;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarNotificationActivityStarter_Factory implements Provider {
    public static StatusBarNotificationActivityStarter newInstance(Context context, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, Handler handler, Executor executor, CoroutineScope coroutineScope, NotificationVisibilityProvider notificationVisibilityProvider, HeadsUpManager headsUpManager, ActivityStarter activityStarter, CommandQueue commandQueue, NotificationClickNotifier notificationClickNotifier, StatusBarKeyguardViewManager statusBarKeyguardViewManager, KeyguardManager keyguardManager, IDreamManager iDreamManager, Optional optional, Lazy lazy, NotificationRemoteInputManager notificationRemoteInputManager, NotificationLockscreenUserManager notificationLockscreenUserManager, ShadeController shadeController, KeyguardStateController keyguardStateController, LockPatternUtils lockPatternUtils, StatusBarRemoteInputCallback statusBarRemoteInputCallback, ActivityIntentHelper activityIntentHelper, MetricsLogger metricsLogger, StatusBarNotificationActivityStarterLogger statusBarNotificationActivityStarterLogger, OnUserInteractionCallbackImpl onUserInteractionCallbackImpl, StatusBarNotificationPresenter statusBarNotificationPresenter, PanelExpansionInteractor panelExpansionInteractor, NotificationShadeWindowController notificationShadeWindowController, ActivityTransitionAnimator activityTransitionAnimator, ShadeAnimationInteractor shadeAnimationInteractor, NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider, LaunchFullScreenIntentProvider launchFullScreenIntentProvider, PowerInteractor powerInteractor, UserTracker userTracker) {
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = new StatusBarNotificationActivityStarter();
        statusBarNotificationActivityStarter.mContext = context;
        statusBarNotificationActivityStarter.mContextInteractor = shadeDialogContextInteractorImpl;
        statusBarNotificationActivityStarter.mMainThreadHandler = handler;
        statusBarNotificationActivityStarter.mUiBgExecutor = executor;
        statusBarNotificationActivityStarter.mVisibilityProvider = notificationVisibilityProvider;
        statusBarNotificationActivityStarter.mHeadsUpManager = headsUpManager;
        statusBarNotificationActivityStarter.mActivityStarter = activityStarter;
        statusBarNotificationActivityStarter.mCommandQueue = commandQueue;
        statusBarNotificationActivityStarter.mClickNotifier = notificationClickNotifier;
        statusBarNotificationActivityStarter.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        statusBarNotificationActivityStarter.mKeyguardManager = keyguardManager;
        statusBarNotificationActivityStarter.mDreamManager = iDreamManager;
        statusBarNotificationActivityStarter.mBubblesManagerOptional = optional;
        statusBarNotificationActivityStarter.mAssistManagerLazy = lazy;
        statusBarNotificationActivityStarter.mRemoteInputManager = notificationRemoteInputManager;
        statusBarNotificationActivityStarter.mLockscreenUserManager = notificationLockscreenUserManager;
        statusBarNotificationActivityStarter.mShadeController = shadeController;
        statusBarNotificationActivityStarter.mKeyguardStateController = keyguardStateController;
        statusBarNotificationActivityStarter.mLockPatternUtils = lockPatternUtils;
        statusBarNotificationActivityStarter.mStatusBarRemoteInputCallback = statusBarRemoteInputCallback;
        statusBarNotificationActivityStarter.mActivityIntentHelper = activityIntentHelper;
        statusBarNotificationActivityStarter.mPanelExpansionInteractor = panelExpansionInteractor;
        statusBarNotificationActivityStarter.mNotificationShadeWindowController = notificationShadeWindowController;
        statusBarNotificationActivityStarter.mShadeAnimationInteractor = shadeAnimationInteractor;
        statusBarNotificationActivityStarter.mMetricsLogger = metricsLogger;
        statusBarNotificationActivityStarter.mLogger = statusBarNotificationActivityStarterLogger;
        statusBarNotificationActivityStarter.mOnUserInteractionCallback = onUserInteractionCallbackImpl;
        statusBarNotificationActivityStarter.mPresenter = statusBarNotificationPresenter;
        statusBarNotificationActivityStarter.mActivityTransitionAnimator = activityTransitionAnimator;
        statusBarNotificationActivityStarter.mNotificationAnimationProvider = notificationLaunchAnimatorControllerProvider;
        statusBarNotificationActivityStarter.mPowerInteractor = powerInteractor;
        statusBarNotificationActivityStarter.mUserTracker = userTracker;
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda1.f$0 = statusBarNotificationActivityStarter;
        VarHandle.storeStoreFence();
        launchFullScreenIntentProvider.listeners.addIfAbsent(statusBarNotificationActivityStarter$$ExternalSyntheticLambda1);
        VarHandle.storeStoreFence();
        return statusBarNotificationActivityStarter;
    }
}
