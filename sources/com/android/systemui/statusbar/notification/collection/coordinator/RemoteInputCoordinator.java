package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Handler;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.ArraySet;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.RemoteInputNotificationRebuilder;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputCoordinator implements Coordinator, Dumpable {
    public RemoteInputCoordinator$mCollectionListener$1 mCollectionListener;
    public Handler mMainHandler;
    public NotifCollection$$ExternalSyntheticLambda12 mNotifUpdater;
    public NotificationRemoteInputManager mNotificationRemoteInputManager;
    public RemoteInputNotificationRebuilder mRebuilder;
    public RemoteInputActiveExtender mRemoteInputActiveExtender;
    public List mRemoteInputLifetimeExtenders;
    public SmartReplyController mSmartReplyController;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoteInputActiveExtender extends SelfTrackingLifetimeExtender {
        public RemoteInputActiveExtender() {
            super(RemoteInputCoordinator.this.mMainHandler, "RemoteInputActive", ((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue());
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public final boolean queryShouldExtendLifetime(NotificationEntry notificationEntry) {
            RemoteInputController remoteInputController = RemoteInputCoordinator.this.mNotificationRemoteInputManager.mRemoteInputController;
            return remoteInputController != null && remoteInputController.pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoteInputHistoryExtender extends SelfTrackingLifetimeExtender {
        public RemoteInputHistoryExtender() {
            super(RemoteInputCoordinator.this.mMainHandler, "RemoteInputHistory", ((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue());
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public final void onStartedLifetimeExtension(NotificationEntry notificationEntry) {
            RemoteInputCoordinator remoteInputCoordinator = RemoteInputCoordinator.this;
            RemoteInputNotificationRebuilder remoteInputNotificationRebuilder = remoteInputCoordinator.mRebuilder;
            remoteInputNotificationRebuilder.getClass();
            CharSequence charSequence = notificationEntry.remoteInputText;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notificationEntry.remoteInputTextWhenReset;
            }
            StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted = remoteInputNotificationRebuilder.rebuildWithRemoteInputInserted(notificationEntry, charSequence, false, notificationEntry.remoteInputMimeType, notificationEntry.remoteInputUri);
            notificationEntry.lastRemoteInputSent = -2000L;
            notificationEntry.remoteInputTextWhenReset = null;
            NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = remoteInputCoordinator.mNotifUpdater;
            (notifCollection$$ExternalSyntheticLambda12 != null ? notifCollection$$ExternalSyntheticLambda12 : null).onInternalNotificationUpdate(statusBarNotificationRebuildWithRemoteInputInserted, "Extending lifetime of notification with remote input");
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public final boolean queryShouldExtendLifetime(NotificationEntry notificationEntry) {
            NotificationRemoteInputManager notificationRemoteInputManager = RemoteInputCoordinator.this.mNotificationRemoteInputManager;
            notificationRemoteInputManager.getClass();
            if (!NotificationRemoteInputManager.FORCE_REMOTE_INPUT_HISTORY) {
                return false;
            }
            String str = notificationEntry.key;
            RemoteInputController remoteInputController = notificationRemoteInputManager.mRemoteInputController;
            return (remoteInputController != null && remoteInputController.mSpinning.containsKey(str)) || SystemClock.elapsedRealtime() < notificationEntry.lastRemoteInputSent + 500;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SmartReplyHistoryExtender extends SelfTrackingLifetimeExtender {
        public SmartReplyHistoryExtender() {
            super(RemoteInputCoordinator.this.mMainHandler, "SmartReplyHistory", ((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue());
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public final void onCanceledLifetimeExtension(NotificationEntry notificationEntry) {
            RemoteInputCoordinator.this.mSmartReplyController.stopSending(notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public final void onStartedLifetimeExtension(NotificationEntry notificationEntry) {
            RemoteInputCoordinator remoteInputCoordinator = RemoteInputCoordinator.this;
            StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted = remoteInputCoordinator.mRebuilder.rebuildWithRemoteInputInserted(notificationEntry, null, false, null, null);
            remoteInputCoordinator.mSmartReplyController.stopSending(notificationEntry);
            NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = remoteInputCoordinator.mNotifUpdater;
            if (notifCollection$$ExternalSyntheticLambda12 == null) {
                notifCollection$$ExternalSyntheticLambda12 = null;
            }
            notifCollection$$ExternalSyntheticLambda12.onInternalNotificationUpdate(statusBarNotificationRebuildWithRemoteInputInserted, "Extending lifetime of notification with smart reply");
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public final boolean queryShouldExtendLifetime(NotificationEntry notificationEntry) {
            NotificationRemoteInputManager notificationRemoteInputManager = RemoteInputCoordinator.this.mNotificationRemoteInputManager;
            if (!NotificationRemoteInputManager.FORCE_REMOTE_INPUT_HISTORY) {
                notificationRemoteInputManager.getClass();
                return false;
            }
            SmartReplyController smartReplyController = notificationRemoteInputManager.mSmartReplyController;
            return ((ArraySet) smartReplyController.mSendingKeys).contains(notificationEntry.key);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        NotificationRemoteInputManager notificationRemoteInputManager = this.mNotificationRemoteInputManager;
        if (notificationRemoteInputManager.mRemoteInputListener != null) {
            throw new IllegalStateException("mRemoteInputListener is already set");
        }
        notificationRemoteInputManager.mRemoteInputListener = this;
        if (notificationRemoteInputManager.mRemoteInputController != null) {
            SmartReplyController smartReplyController = this.mSmartReplyController;
            RemoteInputCoordinator$setRemoteInputController$1 remoteInputCoordinator$setRemoteInputController$1 = new RemoteInputCoordinator$setRemoteInputController$1();
            remoteInputCoordinator$setRemoteInputController$1.$tmp0 = this;
            VarHandle.storeStoreFence();
            smartReplyController.mCallback = remoteInputCoordinator$setRemoteInputController$1;
        }
        notifPipeline.addNotificationLifetimeExtender(this.mRemoteInputActiveExtender);
        NotifCollection notifCollection = notifPipeline.mNotifCollection;
        notifCollection.getClass();
        NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = new NotifCollection$$ExternalSyntheticLambda12();
        notifCollection$$ExternalSyntheticLambda12.f$0 = notifCollection;
        VarHandle.storeStoreFence();
        this.mNotifUpdater = notifCollection$$ExternalSyntheticLambda12;
        notifPipeline.addCollectionListener(this.mCollectionListener);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Iterator it = this.mRemoteInputLifetimeExtenders.iterator();
        while (it.hasNext()) {
            ((SelfTrackingLifetimeExtender) it.next()).dump(printWriter, strArr);
        }
    }

    public static /* synthetic */ void getMRemoteInputActiveExtender$annotations() {
    }

    public static /* synthetic */ void getMRemoteInputHistoryExtender$annotations() {
    }

    public static /* synthetic */ void getMSmartReplyHistoryExtender$annotations() {
    }
}
