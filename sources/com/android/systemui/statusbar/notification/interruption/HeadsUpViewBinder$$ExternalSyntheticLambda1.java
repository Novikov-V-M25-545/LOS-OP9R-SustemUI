package com.android.systemui.statusbar.notification.interruption;

import android.util.ArrayMap;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl$$ExternalSyntheticLambda5;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpViewBinder$$ExternalSyntheticLambda1 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ HeadsUpViewBinder f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ HeadsUpCoordinator.C07891 f$2;
    public /* synthetic */ boolean f$3;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        HeadsUpViewBinder headsUpViewBinder = this.f$0;
        NotificationEntry notificationEntry2 = this.f$1;
        HeadsUpCoordinator.C07891 c07891 = this.f$2;
        boolean z = this.f$3;
        LogBuffer logBuffer = headsUpViewBinder.mLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", logLevel, new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(4), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry2);
        logBuffer.commit(logMessageObtain);
        ((ArrayMap) headsUpViewBinder.mOngoingBindCallbacks).remove(notificationEntry2);
        HeadsUpCoordinator headsUpCoordinator = c07891.$tmp0;
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) headsUpCoordinator.mHeadsUpManager;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntryCreateHeadsUpEntry = headsUpManagerImpl.createHeadsUpEntry(notificationEntry);
        LogBuffer logBuffer2 = headsUpManagerImpl.mLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpManager", logLevel, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(20), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.bool1 = z;
        logBuffer2.commit(logMessageObtain2);
        PinnedStatus pinnedStatus = z ? PinnedStatus.PinnedByUser : PinnedStatus.PinnedBySystem;
        headsUpEntryCreateHeadsUpEntry.mRequestedPinnedStatus = pinnedStatus;
        HeadsUpManagerImpl$$ExternalSyntheticLambda5 headsUpManagerImpl$$ExternalSyntheticLambda5 = new HeadsUpManagerImpl$$ExternalSyntheticLambda5(1);
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$0 = headsUpManagerImpl;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$1 = notificationEntry;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$3 = z;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$4 = headsUpEntryCreateHeadsUpEntry;
        headsUpManagerImpl$$ExternalSyntheticLambda5.f$2 = pinnedStatus;
        VarHandle.storeStoreFence();
        headsUpManagerImpl.mAvalancheController.update(headsUpEntryCreateHeadsUpEntry, headsUpManagerImpl$$ExternalSyntheticLambda5, "showNotification");
        headsUpCoordinator.mEntriesBindingUntil.remove(notificationEntry.key);
    }
}
