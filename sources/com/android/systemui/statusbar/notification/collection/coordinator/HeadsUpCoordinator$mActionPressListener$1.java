package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinderLogger;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinderLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$mActionPressListener$1 implements Consumer {
    public /* synthetic */ HeadsUpCoordinator this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$mActionPressListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotificationEntry $entry;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HeadsUpCoordinator this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    HeadsUpCoordinator headsUpCoordinator = this.this$0;
                    NotificationEntry notificationEntry = this.$entry;
                    notificationEntry.getClass();
                    HeadsUpCoordinator.access$endNotifLifetimeExtensionIfExtended(headsUpCoordinator, notificationEntry);
                    break;
                case 1:
                    invalidateList("headsUpAnimatingAwayEnded: " + NotificationUtils.logKey(this.$entry));
                    break;
                default:
                    invalidateList("headsUpEnded: " + NotificationUtils.logKey(this.$entry));
                    HeadsUpViewBinder headsUpViewBinder = this.this$0.mHeadsUpViewBinder;
                    NotificationEntry notificationEntry2 = this.$entry;
                    HeadsUpViewBinderLogger headsUpViewBinderLogger = headsUpViewBinder.mLogger;
                    headsUpViewBinder.abortBindCallback(notificationEntry2);
                    RowContentBindStage rowContentBindStage = headsUpViewBinder.mStage;
                    RowContentBindParams rowContentBindParams = (RowContentBindParams) ((ArrayMap) rowContentBindStage.mContentParams).get(notificationEntry2);
                    if (rowContentBindParams == null) {
                        LogBuffer logBuffer = headsUpViewBinderLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", LogLevel.INFO, new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(1), null);
                        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry2);
                        logBuffer.commit(logMessageObtain);
                    } else {
                        rowContentBindParams.markContentViewsFreeable(4);
                        LogBuffer logBuffer2 = headsUpViewBinderLogger.buffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpViewBinder", LogLevel.INFO, new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(2), null);
                        ((LogMessageImpl) logMessageObtain2).str1 = NotificationUtils.logKey(notificationEntry2);
                        logBuffer2.commit(logMessageObtain2);
                        HeadsUpViewBinder$$ExternalSyntheticLambda0 headsUpViewBinder$$ExternalSyntheticLambda0 = new HeadsUpViewBinder$$ExternalSyntheticLambda0();
                        headsUpViewBinder$$ExternalSyntheticLambda0.f$0 = headsUpViewBinder;
                        VarHandle.storeStoreFence();
                        rowContentBindStage.requestRebind(notificationEntry2, headsUpViewBinder$$ExternalSyntheticLambda0);
                    }
                    HeadsUpCoordinator.access$endNotifLifetimeExtensionIfExtended(this.this$0, this.$entry);
                    break;
            }
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = ((HeadsUpManagerImpl) this.this$0.mHeadsUpManager).getHeadsUpEntry(notificationEntry.key);
        if (headsUpEntry != null) {
            headsUpEntry.mUserActionMayIndirectlyRemove = true;
        }
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = headsUpCoordinator;
        anonymousClass1.$entry = notificationEntry;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
