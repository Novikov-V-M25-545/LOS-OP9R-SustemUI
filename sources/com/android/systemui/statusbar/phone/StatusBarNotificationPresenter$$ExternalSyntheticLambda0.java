package com.android.systemui.statusbar.phone;

import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.NotificationMediaManager$$ExternalSyntheticLambda5;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationPresenter$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationPresenter f$0;
    public /* synthetic */ VisualInterruptionDecisionProvider f$1;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationPresenter statusBarNotificationPresenter = this.f$0;
        VisualInterruptionDecisionProvider visualInterruptionDecisionProvider = this.f$1;
        ShadeEventCoordinator shadeEventCoordinator = statusBarNotificationPresenter.mNotifShadeEventSource;
        StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda1 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda1(0);
        statusBarNotificationPresenter$$ExternalSyntheticLambda1.f$0 = statusBarNotificationPresenter;
        VarHandle.storeStoreFence();
        if (shadeEventCoordinator.mShadeEmptiedCallback != null) {
            throw new IllegalStateException("mShadeEmptiedCallback already set");
        }
        shadeEventCoordinator.mShadeEmptiedCallback = statusBarNotificationPresenter$$ExternalSyntheticLambda1;
        StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda12 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda1(1);
        statusBarNotificationPresenter$$ExternalSyntheticLambda12.f$0 = statusBarNotificationPresenter;
        VarHandle.storeStoreFence();
        if (shadeEventCoordinator.mNotifRemovedByUserCallback != null) {
            throw new IllegalStateException("mNotifRemovedByUserCallback already set");
        }
        shadeEventCoordinator.mNotifRemovedByUserCallback = statusBarNotificationPresenter$$ExternalSyntheticLambda12;
        VisualInterruptionDecisionProviderImpl visualInterruptionDecisionProviderImpl = (VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider;
        visualInterruptionDecisionProviderImpl.addCondition(statusBarNotificationPresenter.mAlertsDisabledCondition);
        visualInterruptionDecisionProviderImpl.addCondition(statusBarNotificationPresenter.mVrModeCondition);
        visualInterruptionDecisionProviderImpl.addFilter(statusBarNotificationPresenter.mNeedsRedactionFilter);
        visualInterruptionDecisionProviderImpl.addCondition(statusBarNotificationPresenter.mPanelsDisabledCondition);
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) statusBarNotificationPresenter.mLockscreenUserManager;
        notificationLockscreenUserManagerImpl.mPresenter = statusBarNotificationPresenter;
        NotificationGutsManager notificationGutsManager = statusBarNotificationPresenter.mGutsManager;
        NotificationListContainer notificationListContainer = statusBarNotificationPresenter.mNotifListContainer;
        StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = statusBarNotificationPresenter.mOnSettingsClickListener;
        notificationGutsManager.mPresenter = statusBarNotificationPresenter;
        notificationGutsManager.mListContainer = notificationListContainer;
        notificationGutsManager.mOnSettingsClickListener = anonymousClass2;
        ((HeadsUpManagerImpl) statusBarNotificationPresenter.mHeadsUpManager).mUser = notificationLockscreenUserManagerImpl.mCurrentUserId;
        statusBarNotificationPresenter.mCommandQueue.animateCollapsePanels();
        NotificationMediaManager notificationMediaManager = statusBarNotificationPresenter.mMediaManager;
        Executor executor = notificationMediaManager.mBackgroundExecutor;
        NotificationMediaManager$$ExternalSyntheticLambda5 notificationMediaManager$$ExternalSyntheticLambda5 = new NotificationMediaManager$$ExternalSyntheticLambda5();
        notificationMediaManager$$ExternalSyntheticLambda5.f$0 = notificationMediaManager;
        VarHandle.storeStoreFence();
        executor.execute(notificationMediaManager$$ExternalSyntheticLambda5);
    }
}
