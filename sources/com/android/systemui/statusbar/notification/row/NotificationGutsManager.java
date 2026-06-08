package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.SnoozeCriterion;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.IconDrawableFactory;
import android.util.Log;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.settingslib.notification.ConversationIconFactory;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.AssistantFeedbackController;
import com.android.systemui.statusbar.notification.FeedbackIcon;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mGutsListener$1;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinatorLogger;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinatorLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.notification.row.NotificationSnooze;
import com.android.systemui.statusbar.notification.row.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationGutsManager implements CoreStartable {
    public final AccessibilityManager mAccessibilityManager;
    public final ActivityManagerWrapper mActivityManagerWrapper;
    public final ActivityStarter mActivityStarter;
    public final AppIconProvider mAppIconProvider;
    public final AssistantFeedbackController mAssistantFeedbackController;
    public final Handler mBgHandler;
    public final Optional mBubblesManagerOptional;
    public final ChannelEditorDialogController mChannelEditorDialogController;
    public final Context mContext;
    public final UserContextProvider mContextTracker;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public GutsCoordinator$mGutsListener$1 mGutsListener;
    public NotificationMenuRowPlugin.MenuItem mGutsMenuItem;
    public final NotificationIconStyleProvider mIconStyleProvider;
    public final JavaAdapter mJavaAdapter;
    public final LauncherApps mLauncherApps;
    public NotificationListContainer mListContainer;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final Handler mMainHandler;
    public final MetricsLogger mMetricsLogger;
    public NotificationActivityStarter mNotificationActivityStarter;
    public NotificationGuts mNotificationGutsExposed;
    public final INotificationManager mNotificationManager;
    public StatusBarNotificationPresenter.AnonymousClass2 mOnSettingsClickListener;
    public final OnUserInteractionCallbackImpl mOnUserInteractionCallback;
    public AnonymousClass1 mOpenRunnable;
    public final PackageDemotionInteractor mPackageDemotionInteractor;
    public final PeopleSpaceWidgetManager mPeopleSpaceWidgetManager;
    public StatusBarNotificationPresenter mPresenter;
    public final ShadeController mShadeController;
    public final ShortcutManager mShortcutManager;
    public final IStatusBarService mStatusBarService;
    public final StatusBarStateController mStatusBarStateController;
    public final UiEventLogger mUiEventLogger;
    public final UserManager mUserManager;
    public final WindowRootViewVisibilityInteractor mWindowRootViewVisibilityInteractor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationGutsManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotificationGutsManager this$0;
        public /* synthetic */ NotificationGuts val$guts;
        public /* synthetic */ NotificationMenuRowPlugin.MenuItem val$menuItem;
        public /* synthetic */ ExpandableNotificationRow val$row;
        public /* synthetic */ int val$x;
        public /* synthetic */ int val$y;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.val$row.getWindowToken() == null) {
                Log.e("NotificationGutsManager", "Trying to show notification guts in post(), but not attached to window");
                return;
            }
            int i = 0;
            this.val$guts.setVisibility(0);
            boolean z = this.this$0.mStatusBarStateController.getState() == 1 && !this.this$0.mAccessibilityManager.isTouchExplorationEnabled();
            NotificationGuts notificationGuts = this.val$guts;
            int i2 = this.val$x;
            int i3 = this.val$y;
            ExpandableNotificationRow expandableNotificationRow = this.val$row;
            Objects.requireNonNull(expandableNotificationRow);
            NotificationGutsManager$1$$ExternalSyntheticLambda0 notificationGutsManager$1$$ExternalSyntheticLambda0 = new NotificationGutsManager$1$$ExternalSyntheticLambda0();
            notificationGutsManager$1$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            if (notificationGuts.isAttachedToWindow()) {
                float fHypot = (float) Math.hypot(Math.max(notificationGuts.getWidth() - i2, i2), Math.max(notificationGuts.getHeight() - i3, i3));
                notificationGuts.setAlpha(1.0f);
                Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(notificationGuts, i2, i3, 0.0f, fHypot);
                animatorCreateCircularReveal.setDuration(360L);
                animatorCreateCircularReveal.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
                NotificationGuts.AnimateOpenListener animateOpenListener = new NotificationGuts.AnimateOpenListener();
                animateOpenListener.mOnAnimationEnd = notificationGutsManager$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                animatorCreateCircularReveal.addListener(animateOpenListener);
                animatorCreateCircularReveal.start();
            } else {
                Log.w("NotificationGuts", "Failed to animate guts open");
            }
            notificationGuts.setExposed(true, z);
            GutsCoordinator$mGutsListener$1 gutsCoordinator$mGutsListener$1 = this.this$0.mGutsListener;
            if (gutsCoordinator$mGutsListener$1 != null) {
                EntryAdapter entryAdapter = this.val$row.mEntryAdapter;
                NotificationGuts notificationGuts2 = this.val$guts;
                GutsCoordinator gutsCoordinator = gutsCoordinator$mGutsListener$1.this$0;
                GutsCoordinatorLogger gutsCoordinatorLogger = gutsCoordinator.logger;
                String key = entryAdapter.getKey();
                LogBuffer logBuffer = gutsCoordinatorLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("GutsCoordinator", LogLevel.DEBUG, new GutsCoordinatorLogger$$ExternalSyntheticLambda0(i), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = key;
                logMessageImpl.str2 = Reflection.getOrCreateKotlinClass(notificationGuts2.mGutsContent.getClass()).getSimpleName();
                NotificationGuts.GutsContent gutsContent = notificationGuts2.mGutsContent;
                logMessageImpl.bool1 = gutsContent != null && gutsContent.isLeavebehind();
                logBuffer.commit(logMessageObtain);
                NotificationGuts.GutsContent gutsContent2 = notificationGuts2.mGutsContent;
                if (gutsContent2 == null || !gutsContent2.isLeavebehind()) {
                    gutsCoordinator.notifsWithOpenGuts.add(entryAdapter.getKey());
                } else {
                    gutsCoordinator.notifsWithOpenGuts.remove(entryAdapter.getKey());
                    if (gutsCoordinator.notifsExtendingLifetime.remove(entryAdapter.getKey())) {
                        entryAdapter.endLifetimeExtension(gutsCoordinator.onEndLifetimeExtensionCallback, gutsCoordinator.mLifetimeExtender);
                    }
                }
            }
            for (NotificationContentView notificationContentView : this.val$row.mLayouts) {
                notificationContentView.getClass();
                RemoteInputView remoteInputView = notificationContentView.mExpandedRemoteInput;
                if (remoteInputView != null) {
                    RemoteInputView.RemoteEditText remoteEditText = remoteInputView.mEditText;
                    int i4 = RemoteInputView.RemoteEditText.$r8$clinit;
                    remoteEditText.defocusIfNeeded(false);
                }
            }
            ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.this$0.mListContainer).onHeightChanged(this.val$row, true);
            this.this$0.mGutsMenuItem = this.val$menuItem;
            this.val$row.mEntryAdapter.setInlineControlsShown(true);
        }
    }

    public NotificationGutsManager(Context context, Handler handler, Handler handler2, JavaAdapter javaAdapter, AccessibilityManager accessibilityManager, HighPriorityProvider highPriorityProvider, INotificationManager iNotificationManager, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, UserManager userManager, PeopleSpaceWidgetManager peopleSpaceWidgetManager, LauncherApps launcherApps, ShortcutManager shortcutManager, ChannelEditorDialogController channelEditorDialogController, PackageDemotionInteractor packageDemotionInteractor, UserContextProvider userContextProvider, AssistantFeedbackController assistantFeedbackController, Optional optional, UiEventLogger uiEventLogger, OnUserInteractionCallbackImpl onUserInteractionCallbackImpl, ShadeController shadeController, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, StatusBarStateController statusBarStateController, IStatusBarService iStatusBarService, DeviceProvisionedController deviceProvisionedController, MetricsLogger metricsLogger, HeadsUpManager headsUpManager, ActivityStarter activityStarter, ActivityManagerWrapper activityManagerWrapper) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mBgHandler = handler2;
        this.mJavaAdapter = javaAdapter;
        this.mAccessibilityManager = accessibilityManager;
        this.mNotificationManager = iNotificationManager;
        this.mAppIconProvider = appIconProvider;
        this.mIconStyleProvider = notificationIconStyleProvider;
        this.mUserManager = userManager;
        this.mPeopleSpaceWidgetManager = peopleSpaceWidgetManager;
        this.mLauncherApps = launcherApps;
        this.mShortcutManager = shortcutManager;
        this.mContextTracker = userContextProvider;
        this.mChannelEditorDialogController = channelEditorDialogController;
        this.mPackageDemotionInteractor = packageDemotionInteractor;
        this.mAssistantFeedbackController = assistantFeedbackController;
        this.mBubblesManagerOptional = optional;
        this.mUiEventLogger = uiEventLogger;
        this.mOnUserInteractionCallback = onUserInteractionCallbackImpl;
        this.mShadeController = shadeController;
        this.mWindowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mStatusBarStateController = statusBarStateController;
        this.mStatusBarService = iStatusBarService;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mMetricsLogger = metricsLogger;
        this.mActivityStarter = activityStarter;
        this.mActivityManagerWrapper = activityManagerWrapper;
    }

    public boolean bindGuts(ExpandableNotificationRow expandableNotificationRow, NotificationMenuRowPlugin.MenuItem menuItem) {
        StatusBarNotification sbn = expandableNotificationRow.mEntryAdapter.getSbn();
        NotificationListenerService.Ranking ranking = expandableNotificationRow.mEntryAdapter.getRanking();
        if ((sbn == null || ranking == null) && !expandableNotificationRow.mIsBundle) {
            return false;
        }
        if (expandableNotificationRow.mGuts != null) {
            Object gutsContent = menuItem.getGutsContent();
            if (gutsContent instanceof NotificationGuts.GutsContent) {
                NotificationGuts.GutsContent gutsContent2 = (NotificationGuts.GutsContent) gutsContent;
                NotificationGuts notificationGuts = expandableNotificationRow.mGuts;
                notificationGuts.getClass();
                gutsContent2.setGutsParent(notificationGuts);
                if (!(gutsContent2 instanceof BundleHeaderGutsContent)) {
                    gutsContent2.getContentView().setAccessibilityDelegate(notificationGuts.mGutsContentAccessibilityDelegate);
                }
                notificationGuts.mGutsContent = gutsContent2;
                notificationGuts.removeAllViews();
                notificationGuts.addView(notificationGuts.mGutsContent.getContentView());
            }
        }
        if (sbn != null) {
            expandableNotificationRow.setTag(sbn.getPackageName());
        }
        NotificationGuts notificationGuts2 = expandableNotificationRow.mGuts;
        NotificationGutsManager$$ExternalSyntheticLambda0 notificationGutsManager$$ExternalSyntheticLambda0 = new NotificationGutsManager$$ExternalSyntheticLambda0();
        notificationGutsManager$$ExternalSyntheticLambda0.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        notificationGuts2.mClosedListener = notificationGutsManager$$ExternalSyntheticLambda0;
        Object gutsContent3 = menuItem.getGutsContent();
        try {
            if (gutsContent3 instanceof NotificationSnooze) {
                initializeSnoozeView(expandableNotificationRow, sbn, ranking, (NotificationSnooze) gutsContent3);
                return true;
            }
            if (gutsContent3 instanceof NotificationInfo) {
                initializeNotificationInfo(expandableNotificationRow, sbn, ranking, (NotificationInfo) gutsContent3);
                return true;
            }
            if (gutsContent3 instanceof NotificationConversationInfo) {
                initializeConversationNotificationInfo(expandableNotificationRow, sbn, ranking, (NotificationConversationInfo) gutsContent3);
                return true;
            }
            if (gutsContent3 instanceof PartialConversationInfo) {
                initializePartialConversationNotificationInfo(expandableNotificationRow, sbn, ranking, (PartialConversationInfo) gutsContent3);
                return true;
            }
            if (gutsContent3 instanceof FeedbackInfo) {
                FeedbackInfo feedbackInfo = (FeedbackInfo) gutsContent3;
                AssistantFeedbackController assistantFeedbackController = this.mAssistantFeedbackController;
                if (((FeedbackIcon) assistantFeedbackController.mIcons.get(assistantFeedbackController.getFeedbackStatus(ranking))) == null) {
                    return true;
                }
                UserHandle user = sbn.getUser();
                feedbackInfo.bindGuts(CentralSurfaces.getPackageManagerForUser(user.getIdentifier(), this.mContext), sbn, ranking, expandableNotificationRow, this.mAssistantFeedbackController, this.mStatusBarService, this);
                return true;
            }
            if (!(gutsContent3 instanceof PromotedPermissionGutsContent)) {
                if (!(gutsContent3 instanceof BundledNotificationInfo)) {
                    return true;
                }
                initializeBundledNotificationInfo(expandableNotificationRow, sbn, ranking, (BundledNotificationInfo) gutsContent3);
                return true;
            }
            NotificationGutsManager$$ExternalSyntheticLambda10 notificationGutsManager$$ExternalSyntheticLambda10 = new NotificationGutsManager$$ExternalSyntheticLambda10();
            notificationGutsManager$$ExternalSyntheticLambda10.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda10.f$1 = sbn;
            VarHandle.storeStoreFence();
            ((PromotedPermissionGutsContent) gutsContent3).mDemoteAction = notificationGutsManager$$ExternalSyntheticLambda10;
            return true;
        } catch (Exception e) {
            Log.e("NotificationGutsManager", "error binding guts", e);
            return false;
        }
    }

    public final void closeAndSaveGuts(boolean z, boolean z2, boolean z3, boolean z4) {
        NotificationListContainer notificationListContainer;
        NotificationGuts notificationGuts = this.mNotificationGutsExposed;
        if (notificationGuts != null) {
            notificationGuts.removeCallbacks(this.mOpenRunnable);
            NotificationGuts notificationGuts2 = this.mNotificationGutsExposed;
            NotificationGuts.GutsContent gutsContent = notificationGuts2.mGutsContent;
            if (gutsContent != null && ((gutsContent.isLeavebehind() && z) || (!notificationGuts2.mGutsContent.isLeavebehind() && z3))) {
                notificationGuts2.closeControls(-1, -1, notificationGuts2.mGutsContent.shouldBeSavedOnClose(), z2);
            }
        }
        if (!z4 || (notificationListContainer = this.mListContainer) == null) {
            return;
        }
        ((NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationListContainer).this$0.mSwipeHelper.resetExposedMenuView(false, true);
    }

    public void initializeBundledNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationInfo notificationInfo) throws Exception {
        NotificationGuts notificationGuts = expandableNotificationRow.mGuts;
        String packageName = statusBarNotification.getPackageName();
        PackageManager packageManagerForUser = CentralSurfaces.getPackageManagerForUser(statusBarNotification.getUser().getIdentifier(), this.mContext);
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2 = new NotificationGutsManager$$ExternalSyntheticLambda2(3);
        notificationGutsManager$$ExternalSyntheticLambda2.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda2.f$1 = notificationGuts;
        notificationGutsManager$$ExternalSyntheticLambda2.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda2.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda22 = new NotificationGutsManager$$ExternalSyntheticLambda2(1);
        notificationGutsManager$$ExternalSyntheticLambda22.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda22.f$1 = notificationGuts;
        notificationGutsManager$$ExternalSyntheticLambda22.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda22.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        notificationInfo.bindNotification(packageManagerForUser, this.mNotificationManager, this.mAppIconProvider, this.mIconStyleProvider, this.mOnUserInteractionCallback, this.mChannelEditorDialogController, this.mPackageDemotionInteractor, packageName, ranking, statusBarNotification, expandableNotificationRow.mEntryAdapter, notificationGutsManager$$ExternalSyntheticLambda2, null, notificationGutsManager$$ExternalSyntheticLambda22, this.mUiEventLogger, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).deviceProvisioned.get(), !expandableNotificationRow.mEntryAdapter.isBlockable(), expandableNotificationRow.canViewBeDismissed(), expandableNotificationRow.mEntryAdapter.isHighPriority(), this.mAssistantFeedbackController, this.mMetricsLogger, expandableNotificationRow.getDismissButtonOnClickListener());
    }

    public void initializeConversationNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationConversationInfo notificationConversationInfo) throws Exception {
        NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda1;
        NotificationGuts notificationGuts = expandableNotificationRow.mGuts;
        String packageName = statusBarNotification.getPackageName();
        UserHandle user = statusBarNotification.getUser();
        PackageManager packageManagerForUser = CentralSurfaces.getPackageManagerForUser(user.getIdentifier(), this.mContext);
        int i = 0;
        if (!user.equals(UserHandle.ALL) || ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).mCurrentUserId == 0) {
            NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda12 = new NotificationGutsManager$$ExternalSyntheticLambda1(i);
            notificationGutsManager$$ExternalSyntheticLambda12.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda12.f$1 = notificationGuts;
            notificationGutsManager$$ExternalSyntheticLambda12.f$2 = statusBarNotification;
            notificationGutsManager$$ExternalSyntheticLambda12.f$3 = packageName;
            notificationGutsManager$$ExternalSyntheticLambda12.f$4 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            notificationGutsManager$$ExternalSyntheticLambda1 = notificationGutsManager$$ExternalSyntheticLambda12;
        } else {
            notificationGutsManager$$ExternalSyntheticLambda1 = null;
        }
        Context context = this.mContext;
        LauncherApps launcherApps = this.mLauncherApps;
        IconDrawableFactory.newInstance(context, false);
        ConversationIconFactory conversationIconFactory = new ConversationIconFactory(context.getResources().getConfiguration().densityDpi, this.mContext.getResources().getDimensionPixelSize(R.dimen.notification_guts_conversation_icon_size), context);
        conversationIconFactory.mLauncherApps = launcherApps;
        conversationIconFactory.mPackageManager = packageManagerForUser;
        context.getResources().getColor(R.color.important_conversation, null);
        VarHandle.storeStoreFence();
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2 = new NotificationGutsManager$$ExternalSyntheticLambda2(i);
        notificationGutsManager$$ExternalSyntheticLambda2.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda2.f$1 = notificationGuts;
        notificationGutsManager$$ExternalSyntheticLambda2.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda2.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        UserManager userManager = this.mUserManager;
        INotificationManager iNotificationManager = this.mNotificationManager;
        EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
        ((UserTrackerImpl) this.mContextTracker).getUserContext();
        notificationConversationInfo.bindNotification(packageManagerForUser, userManager, this.mPeopleSpaceWidgetManager, iNotificationManager, this.mOnUserInteractionCallback, packageName, entryAdapter, ranking, statusBarNotification, notificationGutsManager$$ExternalSyntheticLambda1, notificationGutsManager$$ExternalSyntheticLambda2, conversationIconFactory, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).deviceProvisioned.get(), this.mMainHandler, this.mBgHandler, this.mBubblesManagerOptional, this.mShadeController, expandableNotificationRow.canViewBeDismissed(), expandableNotificationRow.getDismissButtonOnClickListener());
    }

    public void initializeNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationInfo notificationInfo) throws Exception {
        NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda1;
        NotificationGuts notificationGuts = expandableNotificationRow.mGuts;
        String packageName = statusBarNotification.getPackageName();
        UserHandle user = statusBarNotification.getUser();
        PackageManager packageManagerForUser = CentralSurfaces.getPackageManagerForUser(user.getIdentifier(), this.mContext);
        NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3 = new NotificationGutsManager$$ExternalSyntheticLambda3();
        VarHandle.storeStoreFence();
        int i = 1;
        if (!user.equals(UserHandle.ALL) || ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).mCurrentUserId == 0) {
            notificationGutsManager$$ExternalSyntheticLambda1 = new NotificationGutsManager$$ExternalSyntheticLambda1(i);
            notificationGutsManager$$ExternalSyntheticLambda1.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda1.f$1 = notificationGuts;
            notificationGutsManager$$ExternalSyntheticLambda1.f$2 = statusBarNotification;
            notificationGutsManager$$ExternalSyntheticLambda1.f$3 = packageName;
            notificationGutsManager$$ExternalSyntheticLambda1.f$4 = expandableNotificationRow;
            VarHandle.storeStoreFence();
        } else {
            notificationGutsManager$$ExternalSyntheticLambda1 = null;
        }
        NotificationInfo.OnSettingsClickListener onSettingsClickListener = notificationGutsManager$$ExternalSyntheticLambda1;
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2 = new NotificationGutsManager$$ExternalSyntheticLambda2(2);
        notificationGutsManager$$ExternalSyntheticLambda2.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda2.f$1 = notificationGuts;
        notificationGutsManager$$ExternalSyntheticLambda2.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda2.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        notificationInfo.bindNotification(packageManagerForUser, this.mNotificationManager, this.mAppIconProvider, this.mIconStyleProvider, this.mOnUserInteractionCallback, this.mChannelEditorDialogController, this.mPackageDemotionInteractor, packageName, ranking, statusBarNotification, expandableNotificationRow.mEntryAdapter, onSettingsClickListener, notificationGutsManager$$ExternalSyntheticLambda3, notificationGutsManager$$ExternalSyntheticLambda2, this.mUiEventLogger, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).deviceProvisioned.get(), !expandableNotificationRow.mEntryAdapter.isBlockable(), expandableNotificationRow.canViewBeDismissed(), expandableNotificationRow.mEntryAdapter.isHighPriority(), this.mAssistantFeedbackController, this.mMetricsLogger, expandableNotificationRow.getDismissButtonOnClickListener());
    }

    public void initializePartialConversationNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, PartialConversationInfo partialConversationInfo) throws Exception {
        NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda1;
        NotificationGuts notificationGuts = expandableNotificationRow.mGuts;
        String packageName = statusBarNotification.getPackageName();
        UserHandle user = statusBarNotification.getUser();
        PackageManager packageManagerForUser = CentralSurfaces.getPackageManagerForUser(user.getIdentifier(), this.mContext);
        PartialConversationInfo$$ExternalSyntheticLambda3 partialConversationInfo$$ExternalSyntheticLambda3 = null;
        if (!user.equals(UserHandle.ALL) || ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).mCurrentUserId == 0) {
            notificationGutsManager$$ExternalSyntheticLambda1 = new NotificationGutsManager$$ExternalSyntheticLambda1(2);
            notificationGutsManager$$ExternalSyntheticLambda1.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda1.f$1 = notificationGuts;
            notificationGutsManager$$ExternalSyntheticLambda1.f$2 = statusBarNotification;
            notificationGutsManager$$ExternalSyntheticLambda1.f$3 = packageName;
            notificationGutsManager$$ExternalSyntheticLambda1.f$4 = expandableNotificationRow;
            VarHandle.storeStoreFence();
        } else {
            notificationGutsManager$$ExternalSyntheticLambda1 = null;
        }
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2 = new NotificationGutsManager$$ExternalSyntheticLambda2(4);
        notificationGutsManager$$ExternalSyntheticLambda2.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda2.f$1 = notificationGuts;
        notificationGutsManager$$ExternalSyntheticLambda2.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda2.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        INotificationManager iNotificationManager = this.mNotificationManager;
        boolean z = ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).deviceProvisioned.get();
        int i = 1;
        boolean z2 = !expandableNotificationRow.mEntryAdapter.isBlockable();
        partialConversationInfo.mINotificationManager = iNotificationManager;
        partialConversationInfo.mPackageName = packageName;
        partialConversationInfo.mSbn = statusBarNotification;
        partialConversationInfo.mPm = packageManagerForUser;
        partialConversationInfo.mAppName = packageName;
        partialConversationInfo.mOnSettingsClickListener = notificationGutsManager$$ExternalSyntheticLambda1;
        partialConversationInfo.mRanking = ranking;
        partialConversationInfo.mNotificationChannel = ranking.getChannel();
        partialConversationInfo.mAppUid = partialConversationInfo.mSbn.getUid();
        partialConversationInfo.mDelegatePkg = partialConversationInfo.mSbn.getOpPkg();
        partialConversationInfo.mIsDeviceProvisioned = z;
        partialConversationInfo.mIsNonBlockable = z2;
        partialConversationInfo.mChannelEditorDialogController = this.mChannelEditorDialogController;
        partialConversationInfo.mFeedbackClickListener = notificationGutsManager$$ExternalSyntheticLambda2;
        try {
            ApplicationInfo applicationInfo = partialConversationInfo.mPm.getApplicationInfo(partialConversationInfo.mPackageName, 795136);
            if (applicationInfo != null) {
                partialConversationInfo.mAppName = String.valueOf(partialConversationInfo.mPm.getApplicationLabel(applicationInfo));
                partialConversationInfo.mPkgIcon = partialConversationInfo.mPm.getApplicationIcon(applicationInfo);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            partialConversationInfo.mPkgIcon = partialConversationInfo.mPm.getDefaultActivityIcon();
        }
        ((TextView) partialConversationInfo.findViewById(R.id.name)).setText(partialConversationInfo.mAppName);
        ((ImageView) partialConversationInfo.findViewById(R.id.icon)).setImageDrawable(partialConversationInfo.mPkgIcon);
        TextView textView = (TextView) partialConversationInfo.findViewById(R.id.delegate_name);
        int i2 = 8;
        if (TextUtils.equals(partialConversationInfo.mPackageName, partialConversationInfo.mDelegatePkg)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        int i3 = partialConversationInfo.mAppUid;
        if (i3 >= 0 && partialConversationInfo.mOnSettingsClickListener != null && partialConversationInfo.mIsDeviceProvisioned) {
            partialConversationInfo$$ExternalSyntheticLambda3 = new PartialConversationInfo$$ExternalSyntheticLambda3();
            partialConversationInfo$$ExternalSyntheticLambda3.f$0 = partialConversationInfo;
            partialConversationInfo$$ExternalSyntheticLambda3.f$1 = i3;
            VarHandle.storeStoreFence();
        }
        View viewFindViewById = partialConversationInfo.findViewById(R.id.info);
        viewFindViewById.setOnClickListener(partialConversationInfo$$ExternalSyntheticLambda3);
        viewFindViewById.setVisibility(viewFindViewById.hasOnClickListeners() ? 0 : 8);
        partialConversationInfo.findViewById(R.id.settings_link).setOnClickListener(partialConversationInfo$$ExternalSyntheticLambda3);
        View viewFindViewById2 = partialConversationInfo.findViewById(R.id.feedback);
        Intent assistantFeedbackIntent = NotificationInfo.getAssistantFeedbackIntent(partialConversationInfo.mINotificationManager, partialConversationInfo.mPm, partialConversationInfo.mSbn.getKey(), partialConversationInfo.mRanking);
        if (assistantFeedbackIntent == null) {
            viewFindViewById2.setVisibility(8);
        } else {
            viewFindViewById2.setVisibility(0);
            PartialConversationInfo$$ExternalSyntheticLambda1 partialConversationInfo$$ExternalSyntheticLambda1 = new PartialConversationInfo$$ExternalSyntheticLambda1();
            partialConversationInfo$$ExternalSyntheticLambda1.f$0 = partialConversationInfo;
            partialConversationInfo$$ExternalSyntheticLambda1.f$1 = assistantFeedbackIntent;
            VarHandle.storeStoreFence();
            viewFindViewById2.setOnClickListener(partialConversationInfo$$ExternalSyntheticLambda1);
        }
        ((TextView) partialConversationInfo.findViewById(R.id.non_configurable_text)).setText(partialConversationInfo.getResources().getString(R.string.no_shortcut, partialConversationInfo.mAppName));
        View viewFindViewById3 = partialConversationInfo.findViewById(R.id.turn_off_notifications);
        PartialConversationInfo$$ExternalSyntheticLambda0 partialConversationInfo$$ExternalSyntheticLambda0 = new PartialConversationInfo$$ExternalSyntheticLambda0(i);
        partialConversationInfo$$ExternalSyntheticLambda0.f$0 = partialConversationInfo;
        VarHandle.storeStoreFence();
        viewFindViewById3.setOnClickListener(partialConversationInfo$$ExternalSyntheticLambda0);
        if (viewFindViewById3.hasOnClickListeners() && !partialConversationInfo.mIsNonBlockable) {
            i2 = 0;
        }
        viewFindViewById3.setVisibility(i2);
        View viewFindViewById4 = partialConversationInfo.findViewById(R.id.done);
        viewFindViewById4.setOnClickListener(partialConversationInfo.mOnDone);
        viewFindViewById4.setAccessibilityDelegate(partialConversationInfo.mGutsContainer.getAccessibilityDelegate());
    }

    public final void initializeSnoozeView(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationSnooze notificationSnooze) {
        NotificationGuts notificationGuts = expandableNotificationRow.mGuts;
        notificationSnooze.mSnoozeListener = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.mListContainer).this$0.mSwipeHelper;
        notificationSnooze.mSbn = statusBarNotification;
        List snoozeCriteria = ranking.getSnoozeCriteria();
        if (snoozeCriteria != null) {
            notificationSnooze.mSnoozeOptions.clear();
            notificationSnooze.mSnoozeOptions = notificationSnooze.getDefaultSnoozeOptions();
            int iMin = Math.min(1, snoozeCriteria.size());
            for (int i = 0; i < iMin; i++) {
                SnoozeCriterion snoozeCriterion = (SnoozeCriterion) snoozeCriteria.get(i);
                notificationSnooze.mSnoozeOptions.add(new NotificationSnooze.NotificationSnoozeOption(snoozeCriterion, 0, snoozeCriterion.getExplanation(), snoozeCriterion.getConfirmation(), new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snooze_assistant_suggestion_1, snoozeCriterion.getExplanation())));
            }
            notificationSnooze.createOptionViews();
        }
        NotificationGutsManager$$ExternalSyntheticLambda0 notificationGutsManager$$ExternalSyntheticLambda0 = new NotificationGutsManager$$ExternalSyntheticLambda0();
        notificationGutsManager$$ExternalSyntheticLambda0.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        notificationGuts.mHeightListener = notificationGutsManager$$ExternalSyntheticLambda0;
    }

    public final boolean openGuts(View view, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
        Object gutsContent = menuItem.getGutsContent();
        if (!(gutsContent instanceof NotificationGuts.GutsContent) || !((NotificationGuts.GutsContent) gutsContent).needsFalsingProtection()) {
            return openGutsInternal(view, i, i2, menuItem);
        }
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        if (statusBarStateController instanceof StatusBarStateControllerImpl) {
            ((StatusBarStateControllerImpl) statusBarStateController).mLeaveOpenOnKeyguardHide = true;
        }
        NotificationGutsManager$$ExternalSyntheticLambda13 notificationGutsManager$$ExternalSyntheticLambda13 = new NotificationGutsManager$$ExternalSyntheticLambda13(0);
        notificationGutsManager$$ExternalSyntheticLambda13.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda13.f$1 = view;
        notificationGutsManager$$ExternalSyntheticLambda13.f$2 = i;
        notificationGutsManager$$ExternalSyntheticLambda13.f$3 = i2;
        notificationGutsManager$$ExternalSyntheticLambda13.f$4 = menuItem;
        VarHandle.storeStoreFence();
        view.setPressed(false);
        this.mActivityStarter.executeRunnableDismissingKeyguard(notificationGutsManager$$ExternalSyntheticLambda13, null, false, true, true);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean openGutsInternal(android.view.View r6, int r7, int r8, com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem r9) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            r1 = 0
            if (r0 != 0) goto L7
            goto L91
        L7:
            android.os.IBinder r0 = r6.getWindowToken()
            if (r0 != 0) goto L15
            java.lang.String r5 = "NotificationGutsManager"
            java.lang.String r6 = "Trying to show notification guts, but not attached to window"
            android.util.Log.e(r5, r6)
            return r1
        L15:
            com.android.systemui.shared.system.ActivityManagerWrapper r0 = r5.mActivityManagerWrapper
            r0.getClass()
            r0 = 1
            android.app.IActivityTaskManager r2 = android.app.ActivityTaskManager.getService()     // Catch: android.os.RemoteException -> L27
            int r2 = r2.getLockTaskModeState()     // Catch: android.os.RemoteException -> L27
            if (r2 != r0) goto L27
            goto L91
        L27:
            r2 = r6
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r2 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r2
            com.android.systemui.statusbar.notification.collection.EntryAdapter r3 = r2.mEntryAdapter
            boolean r4 = r3 instanceof com.android.systemui.statusbar.notification.collection.BundleEntryAdapter
            if (r4 == 0) goto L31
            goto L4c
        L31:
            android.service.notification.StatusBarNotification r3 = r3.getSbn()
            int r3 = r3.getNormalizedUserId()
            android.os.UserManager r4 = r5.mUserManager
            boolean r4 = r4.isManagedProfile(r3)
            if (r4 == 0) goto L4c
            com.android.systemui.statusbar.NotificationLockscreenUserManager r4 = r5.mLockscreenUserManager
            com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r4 = (com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl) r4
            boolean r3 = r4.isLockscreenPublicMode(r3)
            if (r3 == 0) goto L4c
            goto L91
        L4c:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$$ExternalSyntheticLambda0 r3 = r2.mLongPressListener
            if (r3 != 0) goto L52
            r3 = r1
            goto L6c
        L52:
            boolean r3 = r2.areGutsExposed()
            if (r3 != 0) goto L5a
            r3 = r0
            goto L6c
        L5a:
            com.android.systemui.statusbar.notification.row.NotificationGuts r3 = r2.mGuts
            if (r3 == 0) goto L6a
            com.android.systemui.statusbar.notification.row.NotificationGuts$GutsContent r3 = r3.mGutsContent
            if (r3 == 0) goto L6a
            boolean r3 = r3.isLeavebehind()
            if (r3 == 0) goto L6a
            r3 = r0
            goto L6b
        L6a:
            r3 = r1
        L6b:
            r3 = r3 ^ r0
        L6c:
            if (r3 == 0) goto L71
            r6.performHapticFeedback(r1)
        L71:
            boolean r6 = r2.areGutsExposed()
            if (r6 == 0) goto L7b
            r5.closeAndSaveGuts(r1, r1, r0, r0)
            return r1
        L7b:
            com.android.systemui.statusbar.notification.row.NotificationGuts r6 = r2.mGuts
            if (r6 != 0) goto L84
            android.view.ViewStub r6 = r2.mGutsStub
            r6.inflate()
        L84:
            com.android.systemui.statusbar.notification.row.NotificationGuts r6 = r2.mGuts
            r5.mNotificationGutsExposed = r6
            boolean r3 = r5.bindGuts(r2, r9)
            if (r3 != 0) goto L8f
            goto L91
        L8f:
            if (r6 != 0) goto L92
        L91:
            return r1
        L92:
            r1 = 4
            r6.setVisibility(r1)
            com.android.systemui.statusbar.notification.row.NotificationGutsManager$1 r1 = new com.android.systemui.statusbar.notification.row.NotificationGutsManager$1
            r1.<init>()
            r1.this$0 = r5
            r1.val$row = r2
            r1.val$guts = r6
            r1.val$x = r7
            r1.val$y = r8
            r1.val$menuItem = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.mOpenRunnable = r1
            r6.post(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationGutsManager.openGutsInternal(android.view.View, int, int, com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin$MenuItem):boolean");
    }

    public void setExposedGuts(NotificationGuts notificationGuts) {
        this.mNotificationGutsExposed = notificationGuts;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ReadonlyStateFlow readonlyStateFlow = this.mWindowRootViewVisibilityInteractor.isLockscreenOrShadeVisible;
        NotificationGutsManager$$ExternalSyntheticLambda12 notificationGutsManager$$ExternalSyntheticLambda12 = new NotificationGutsManager$$ExternalSyntheticLambda12();
        notificationGutsManager$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(readonlyStateFlow, notificationGutsManager$$ExternalSyntheticLambda12);
    }

    public final void startAppNotificationSettingsActivity(String str, int i, NotificationChannel notificationChannel, ExpandableNotificationRow expandableNotificationRow) {
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", str);
        intent.putExtra("app_uid", i);
        if (notificationChannel != null) {
            Bundle bundle = new Bundle();
            intent.putExtra(":settings:fragment_args_key", notificationChannel.getId());
            bundle.putString(":settings:fragment_args_key", notificationChannel.getId());
            intent.putExtra(":settings:show_fragment_args", bundle);
        }
        ((StatusBarNotificationActivityStarter) this.mNotificationActivityStarter).startNotificationGutsIntent(intent, i, expandableNotificationRow);
    }
}
