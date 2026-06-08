package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.service.vr.IVrManager;
import android.service.vr.IVrStateCallbacks;
import android.util.ArrayMap;
import android.util.Slog;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.InitController;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationsQuickSettingsContainer;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.notification.AboveShelfObserver;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator$setRemoteInputController$1;
import com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinator;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationAlertsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputUriController;
import com.android.wm.shell.R;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarNotificationPresenter_Factory implements Provider {
    /* JADX WARN: Type inference failed for: r3v2, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$4] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$4] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$6] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$4] */
    public static StatusBarNotificationPresenter newInstance(Context context, PanelExpansionInteractor panelExpansionInteractor, QuickSettingsController quickSettingsController, HeadsUpManager headsUpManager, NotificationShadeWindowView notificationShadeWindowView, ActivityStarter activityStarter, NotificationStackScrollLayoutController notificationStackScrollLayoutController, DozeScrimController dozeScrimController, NotificationShadeWindowController notificationShadeWindowController, DynamicPrivacyController dynamicPrivacyController, KeyguardStateController keyguardStateController, NotificationAlertsInteractor notificationAlertsInteractor, LockscreenShadeTransitionController lockscreenShadeTransitionController, PowerInteractor powerInteractor, CommandQueue commandQueue, NotificationLockscreenUserManager notificationLockscreenUserManager, StatusBarStateControllerImpl statusBarStateControllerImpl, ShadeEventCoordinator shadeEventCoordinator, NotificationMediaManager notificationMediaManager, NotificationGutsManager notificationGutsManager, InitController initController, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider, NotificationRemoteInputManager notificationRemoteInputManager, StatusBarRemoteInputCallback statusBarRemoteInputCallback, NotificationListContainer notificationListContainer, DeviceUnlockedInteractor deviceUnlockedInteractor) {
        final StatusBarNotificationPresenter statusBarNotificationPresenter = new StatusBarNotificationPresenter();
        IVrStateCallbacks iVrStateCallbacks = new IVrStateCallbacks.Stub() { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.1
            public AnonymousClass1() {
            }

            public final void onVrStateChanged(boolean z) {
                StatusBarNotificationPresenter.this.mVrMode = z;
            }
        };
        statusBarNotificationPresenter.mVrStateCallbacks = iVrStateCallbacks;
        StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = new StatusBarNotificationPresenter.AnonymousClass2();
        anonymousClass2.this$0 = statusBarNotificationPresenter;
        VarHandle.storeStoreFence();
        statusBarNotificationPresenter.mOnSettingsClickListener = anonymousClass2;
        StatusBarNotificationPresenter.AnonymousClass3 anonymousClass3 = new StatusBarNotificationPresenter.AnonymousClass3();
        anonymousClass3.this$0 = statusBarNotificationPresenter;
        VarHandle.storeStoreFence();
        statusBarNotificationPresenter.mInterruptSuppressor = anonymousClass3;
        VisualInterruptionType visualInterruptionType = VisualInterruptionType.PEEK;
        VisualInterruptionType visualInterruptionType2 = VisualInterruptionType.PULSE;
        VisualInterruptionType visualInterruptionType3 = VisualInterruptionType.BUBBLE;
        statusBarNotificationPresenter.mAlertsDisabledCondition = new VisualInterruptionCondition(statusBarNotificationPresenter, Set.of(visualInterruptionType, visualInterruptionType2, visualInterruptionType3), 0) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ StatusBarNotificationPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(final StatusBarNotificationPresenter statusBarNotificationPresenter2, Set set, int i) {
                super(set, "notification alerts disabled");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = statusBarNotificationPresenter2;
                        super(set, "device is in VR mode");
                        break;
                    case 2:
                        this.this$0 = statusBarNotificationPresenter2;
                        super(set, "disabled panel");
                        break;
                    default:
                        this.this$0 = statusBarNotificationPresenter2;
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
            public final boolean shouldSuppress() {
                switch (this.$r8$classId) {
                    case 0:
                        return !((((DisableFlagsModel) this.this$0.mNotificationAlertsInteractor.disableFlagsInteractor.disableFlags.$$delegate_0.getValue()).disable1 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) == 0);
                    case 1:
                        return this.this$0.mVrMode;
                    default:
                        return !this.this$0.mCommandQueue.panelsEnabled();
                }
            }
        };
        statusBarNotificationPresenter2.mVrModeCondition = new VisualInterruptionCondition(statusBarNotificationPresenter2, Set.of(visualInterruptionType, visualInterruptionType3), 1) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ StatusBarNotificationPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(final StatusBarNotificationPresenter statusBarNotificationPresenter2, Set set, int i) {
                super(set, "notification alerts disabled");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = statusBarNotificationPresenter2;
                        super(set, "device is in VR mode");
                        break;
                    case 2:
                        this.this$0 = statusBarNotificationPresenter2;
                        super(set, "disabled panel");
                        break;
                    default:
                        this.this$0 = statusBarNotificationPresenter2;
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
            public final boolean shouldSuppress() {
                switch (this.$r8$classId) {
                    case 0:
                        return !((((DisableFlagsModel) this.this$0.mNotificationAlertsInteractor.disableFlagsInteractor.disableFlags.$$delegate_0.getValue()).disable1 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) == 0);
                    case 1:
                        return this.this$0.mVrMode;
                    default:
                        return !this.this$0.mCommandQueue.panelsEnabled();
                }
            }
        };
        statusBarNotificationPresenter2.mNeedsRedactionFilter = new VisualInterruptionFilter(Set.of(visualInterruptionType)) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.6
            public AnonymousClass6(Set set) {
                super(set, "needs redaction on public lockscreen");
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
            public final boolean shouldSuppress(NotificationEntry notificationEntry) {
                StatusBarNotificationPresenter statusBarNotificationPresenter2 = StatusBarNotificationPresenter.this;
                if (!((KeyguardStateControllerImpl) statusBarNotificationPresenter2.mKeyguardStateController).mOccluded || ((NotificationLockscreenUserManagerImpl) statusBarNotificationPresenter2.mLockscreenUserManager).getRedactionType(notificationEntry) == 0) {
                    return false;
                }
                NotificationLockscreenUserManager notificationLockscreenUserManager2 = statusBarNotificationPresenter2.mLockscreenUserManager;
                return ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager2).isLockscreenPublicMode(((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager2).mCurrentUserId) || ((NotificationLockscreenUserManagerImpl) statusBarNotificationPresenter2.mLockscreenUserManager).isLockscreenPublicMode(notificationEntry.mSbn.getUserId());
            }
        };
        statusBarNotificationPresenter2.mPanelsDisabledCondition = new VisualInterruptionCondition(statusBarNotificationPresenter2, Set.of(visualInterruptionType), 2) { // from class: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ StatusBarNotificationPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(final StatusBarNotificationPresenter statusBarNotificationPresenter2, Set set, int i) {
                super(set, "notification alerts disabled");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = statusBarNotificationPresenter2;
                        super(set, "device is in VR mode");
                        break;
                    case 2:
                        this.this$0 = statusBarNotificationPresenter2;
                        super(set, "disabled panel");
                        break;
                    default:
                        this.this$0 = statusBarNotificationPresenter2;
                        break;
                }
            }

            @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
            public final boolean shouldSuppress() {
                switch (this.$r8$classId) {
                    case 0:
                        return !((((DisableFlagsModel) this.this$0.mNotificationAlertsInteractor.disableFlagsInteractor.disableFlags.$$delegate_0.getValue()).disable1 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) == 0);
                    case 1:
                        return this.this$0.mVrMode;
                    default:
                        return !this.this$0.mCommandQueue.panelsEnabled();
                }
            }
        };
        statusBarNotificationPresenter2.mActivityStarter = activityStarter;
        statusBarNotificationPresenter2.mKeyguardStateController = keyguardStateController;
        statusBarNotificationPresenter2.mPanelExpansionInteractor = panelExpansionInteractor;
        statusBarNotificationPresenter2.mQsController = quickSettingsController;
        statusBarNotificationPresenter2.mHeadsUpManager = headsUpManager;
        statusBarNotificationPresenter2.mDynamicPrivacyController = dynamicPrivacyController;
        statusBarNotificationPresenter2.mNotificationAlertsInteractor = notificationAlertsInteractor;
        statusBarNotificationPresenter2.mNsslController = notificationStackScrollLayoutController;
        statusBarNotificationPresenter2.mShadeTransitionController = lockscreenShadeTransitionController;
        statusBarNotificationPresenter2.mPowerInteractor = powerInteractor;
        statusBarNotificationPresenter2.mCommandQueue = commandQueue;
        statusBarNotificationPresenter2.mLockscreenUserManager = notificationLockscreenUserManager;
        statusBarNotificationPresenter2.mStatusBarStateController = statusBarStateControllerImpl;
        statusBarNotificationPresenter2.mNotifShadeEventSource = shadeEventCoordinator;
        statusBarNotificationPresenter2.mMediaManager = notificationMediaManager;
        statusBarNotificationPresenter2.mGutsManager = notificationGutsManager;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        AboveShelfObserver aboveShelfObserver = new AboveShelfObserver();
        aboveShelfObserver.mHasViewsAboveShelf = false;
        aboveShelfObserver.mHostLayout = notificationStackScrollLayout;
        VarHandle.storeStoreFence();
        statusBarNotificationPresenter2.mAboveShelfObserver = aboveShelfObserver;
        statusBarNotificationPresenter2.mNotificationShadeWindowController = notificationShadeWindowController;
        aboveShelfObserver.mListener = (NotificationsQuickSettingsContainer) notificationShadeWindowView.findViewById(R.id.notification_container_parent);
        statusBarNotificationPresenter2.mDozeScrimController = dozeScrimController;
        statusBarNotificationPresenter2.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar"));
        statusBarNotificationPresenter2.mNotifListContainer = notificationListContainer;
        IVrManager iVrManagerAsInterface = IVrManager.Stub.asInterface(ServiceManager.getService("vrmanager"));
        if (iVrManagerAsInterface != null) {
            try {
                iVrManagerAsInterface.registerListener(iVrStateCallbacks);
            } catch (RemoteException e) {
                Slog.e("StatusBarNotificationPresenter", "Failed to register VR mode state listener: " + e);
            }
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = statusBarNotificationPresenter2.mNsslController;
        notificationStackScrollLayoutController2.getClass();
        NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass8 = new NotificationStackScrollLayoutController.AnonymousClass8();
        anonymousClass8.this$0 = notificationStackScrollLayoutController2;
        VarHandle.storeStoreFence();
        notificationRemoteInputManager.mCallback = statusBarRemoteInputCallback;
        RemoteInputUriController remoteInputUriController = notificationRemoteInputManager.mRemoteInputUriController;
        RemoteInputControllerLogger remoteInputControllerLogger = notificationRemoteInputManager.mRemoteInputControllerLogger;
        RemoteInputController remoteInputController = new RemoteInputController();
        remoteInputController.mOpen = new ArrayList();
        remoteInputController.mSpinning = new ArrayMap();
        remoteInputController.mCallbacks = new ArrayList(3);
        remoteInputController.mLastAppliedRemoteInputActive = null;
        remoteInputController.mDelegate = anonymousClass8;
        remoteInputController.mRemoteInputUriController = remoteInputUriController;
        remoteInputController.mLogger = remoteInputControllerLogger;
        VarHandle.storeStoreFence();
        notificationRemoteInputManager.mRemoteInputController = remoteInputController;
        RemoteInputCoordinator remoteInputCoordinator = notificationRemoteInputManager.mRemoteInputListener;
        if (remoteInputCoordinator != null) {
            SmartReplyController smartReplyController = remoteInputCoordinator.mSmartReplyController;
            RemoteInputCoordinator$setRemoteInputController$1 remoteInputCoordinator$setRemoteInputController$1 = new RemoteInputCoordinator$setRemoteInputController$1();
            remoteInputCoordinator$setRemoteInputController$1.$tmp0 = remoteInputCoordinator;
            VarHandle.storeStoreFence();
            smartReplyController.mCallback = remoteInputCoordinator$setRemoteInputController$1;
        }
        for (RemoteInputController.Callback callback : notificationRemoteInputManager.mControllerCallbacks) {
            RemoteInputController remoteInputController2 = notificationRemoteInputManager.mRemoteInputController;
            remoteInputController2.getClass();
            Objects.requireNonNull(callback);
            remoteInputController2.mCallbacks.add(callback);
        }
        notificationRemoteInputManager.mControllerCallbacks.clear();
        RemoteInputController remoteInputController3 = notificationRemoteInputManager.mRemoteInputController;
        NotificationRemoteInputManager.AnonymousClass2 anonymousClass22 = new NotificationRemoteInputManager.AnonymousClass2();
        anonymousClass22.this$0 = notificationRemoteInputManager;
        VarHandle.storeStoreFence();
        remoteInputController3.getClass();
        remoteInputController3.mCallbacks.add(anonymousClass22);
        StatusBarNotificationPresenter$$ExternalSyntheticLambda0 statusBarNotificationPresenter$$ExternalSyntheticLambda0 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda0();
        statusBarNotificationPresenter$$ExternalSyntheticLambda0.f$0 = statusBarNotificationPresenter2;
        statusBarNotificationPresenter$$ExternalSyntheticLambda0.f$1 = visualInterruptionDecisionProvider;
        VarHandle.storeStoreFence();
        initController.addPostInitTask(statusBarNotificationPresenter$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return statusBarNotificationPresenter2;
    }
}
