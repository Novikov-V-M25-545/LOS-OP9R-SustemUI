package com.android.systemui.statusbar.phone;

import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.AboveShelfObserver;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinator;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationAlertsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.interruption.NotificationInterruptSuppressor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.KeyguardStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarNotificationPresenter implements CommandQueue.Callbacks, ExpandableNotificationRow.OnExpandClickListener {
    public AboveShelfObserver mAboveShelfObserver;
    public ActivityStarter mActivityStarter;
    public AnonymousClass4 mAlertsDisabledCondition;
    public IStatusBarService mBarService;
    public CommandQueue mCommandQueue;
    public DozeScrimController mDozeScrimController;
    public DynamicPrivacyController mDynamicPrivacyController;
    public NotificationGutsManager mGutsManager;
    public HeadsUpManager mHeadsUpManager;
    public AnonymousClass3 mInterruptSuppressor;
    public KeyguardStateController mKeyguardStateController;
    public NotificationLockscreenUserManager mLockscreenUserManager;
    public NotificationMediaManager mMediaManager;
    public AnonymousClass6 mNeedsRedactionFilter;
    public NotificationListContainer mNotifListContainer;
    public ShadeEventCoordinator mNotifShadeEventSource;
    public NotificationAlertsInteractor mNotificationAlertsInteractor;
    public NotificationShadeWindowController mNotificationShadeWindowController;
    public NotificationStackScrollLayoutController mNsslController;
    public AnonymousClass2 mOnSettingsClickListener;
    public PanelExpansionInteractor mPanelExpansionInteractor;
    public AnonymousClass4 mPanelsDisabledCondition;
    public PowerInteractor mPowerInteractor;
    public QuickSettingsController mQsController;
    public LockscreenShadeTransitionController mShadeTransitionController;
    public StatusBarStateControllerImpl mStatusBarStateController;
    public boolean mVrMode;
    public AnonymousClass4 mVrModeCondition;
    public AnonymousClass1 mVrStateCallbacks;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public /* synthetic */ StatusBarNotificationPresenter this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements NotificationInterruptSuppressor {
        public /* synthetic */ StatusBarNotificationPresenter this$0;
    }

    public final boolean isCollapsing() {
        return this.mPanelExpansionInteractor.isCollapsing() || ((NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController).mCurrentState.launchingActivityFromNotification;
    }

    public final void onExpandClicked(ExpandableNotificationRow expandableNotificationRow, EntryAdapter entryAdapter, boolean z) {
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = ((HeadsUpManagerImpl) this.mHeadsUpManager).getHeadsUpEntry(entryAdapter.getKey());
        if (headsUpEntry != null && expandableNotificationRow.mPinnedStatus.isPinned() && headsUpEntry.mExpanded != z) {
            headsUpEntry.mExpanded = z;
            if (z) {
                headsUpEntry.cancelAutoRemovalCallbacks("setExpanded(true)");
            } else {
                headsUpEntry.updateEntry("setExpanded(false)", false);
            }
        }
        this.mPowerInteractor.wakeUpIfDozing(4, "NOTIFICATION_CLICK");
        if (z) {
            if (statusBarStateControllerImpl.mState == 1) {
                this.mShadeTransitionController.goToLockedShade(expandableNotificationRow, true);
            } else if (((Boolean) entryAdapter.isSensitive().getValue()).booleanValue() && this.mDynamicPrivacyController.isInLockedDownShade()) {
                statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = true;
                this.mActivityStarter.dismissKeyguardThenExecute(new StatusBarNotificationPresenter$$ExternalSyntheticLambda3(), null, false);
            }
        }
    }
}
