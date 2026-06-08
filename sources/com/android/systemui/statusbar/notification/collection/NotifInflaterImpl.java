package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinatorLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManager$Listener;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotifInflationErrorManager;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ExceptionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifInflaterImpl implements NotifInflater {
    public final NotifInflaterLogger mLogger;
    public final NotifInflationErrorManager mNotifErrorManager;
    public NotificationRowBinderImpl mNotificationRowBinder;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.NotifInflaterImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotificationRowContentBinder.InflationCallback {
        public /* synthetic */ NotifInflaterImpl this$0;
        public /* synthetic */ PreparationCoordinator$$ExternalSyntheticLambda3 val$callback;
        public /* synthetic */ NotificationEntry val$entry;

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException(Exception exc) {
            handleInflationException$1(exc);
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException$1(Exception exc) {
            this.this$0.mNotifErrorManager.setInflationError(this.val$entry, exc);
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished() {
            NotifInflationErrorManager notifInflationErrorManager = this.this$0.mNotifErrorManager;
            NotificationEntry notificationEntry = this.val$entry;
            notifInflationErrorManager.clearInflationError(notificationEntry);
            PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda3 = this.val$callback;
            if (preparationCoordinator$$ExternalSyntheticLambda3 != null) {
                ExpandableNotificationRowController expandableNotificationRowController = notificationEntry.mRowController;
                PreparationCoordinator preparationCoordinator = preparationCoordinator$$ExternalSyntheticLambda3.f$0;
                LogBuffer logBuffer = preparationCoordinator.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("PreparationCoordinator", LogLevel.DEBUG, new PreparationCoordinatorLogger$$ExternalSyntheticLambda0(5), null);
                ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
                logBuffer.commit(logMessageObtain);
                preparationCoordinator.mInflatingNotifs.remove(notificationEntry);
                preparationCoordinator.mViewBarn.rowMap.put(notificationEntry.key, expandableNotificationRowController);
                preparationCoordinator.mInflationStates.put(notificationEntry, 1);
                Iterator it = preparationCoordinator.mBindEventManager.listeners.listeners.iterator();
                while (it.hasNext()) {
                    ((BindEventManager$Listener) it.next()).onViewBound(notificationEntry);
                }
                preparationCoordinator.mNotifInflatingFilter.invalidateList("onInflationFinished for " + NotificationUtils.logKey(notificationEntry));
            }
        }
    }

    public NotifInflaterImpl(NotifInflationErrorManager notifInflationErrorManager, NotifInflaterLogger notifInflaterLogger) {
        this.mNotifErrorManager = notifInflationErrorManager;
        this.mLogger = notifInflaterLogger;
    }

    public final void inflateViewsImpl(NotificationEntry notificationEntry, NotifInflater.Params params, PreparationCoordinator$$ExternalSyntheticLambda3 preparationCoordinator$$ExternalSyntheticLambda3) {
        try {
            NotificationRowBinderImpl notificationRowBinderImpl = this.mNotificationRowBinder;
            if (notificationRowBinderImpl == null) {
                throw new RuntimeException("NotificationRowBinder must be attached before using NotifInflaterImpl.");
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$entry = notificationEntry;
            anonymousClass1.val$callback = preparationCoordinator$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            notificationRowBinderImpl.inflateViews(notificationEntry, params, anonymousClass1);
        } catch (InflationException e) {
            LogBuffer logBuffer = this.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifInflater", LogLevel.WARNING, new NotifInflaterLogger$$ExternalSyntheticLambda0(2), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.str2 = ExceptionsKt.stackTraceToString(e);
            logBuffer.commit(logMessageObtain);
            this.mNotifErrorManager.setInflationError(notificationEntry, e);
        }
    }
}
