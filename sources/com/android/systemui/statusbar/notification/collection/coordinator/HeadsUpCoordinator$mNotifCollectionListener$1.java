package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$mNotifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        SystemClock systemClock = headsUpCoordinator.mSystemClock;
        VisualInterruptionDecisionProvider visualInterruptionDecisionProvider = headsUpCoordinator.mVisualInterruptionDecisionProvider;
        VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision = ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).makeUnloggedFullScreenIntentDecision(notificationEntry);
        ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).logFullScreenIntentDecision(fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision);
        VisualInterruptionDecisionProviderImpl.FullScreenIntentDecisionImpl fullScreenIntentDecisionImpl = (VisualInterruptionDecisionProviderImpl.FullScreenIntentDecisionImpl) fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision;
        if (fullScreenIntentDecisionImpl.getShouldInterrupt()) {
            headsUpCoordinator.mLaunchFullScreenIntentProvider.launchFullScreenIntent(notificationEntry);
        } else if (fullScreenIntentDecisionImpl.getWouldInterruptWithoutDnd()) {
            ((SystemClockImpl) systemClock).getClass();
            headsUpCoordinator.addForFSIReconsideration(notificationEntry, System.currentTimeMillis());
        }
        headsUpCoordinator.mPostedEntries.put(notificationEntry.key, new HeadsUpCoordinator.PostedEntry(notificationEntry, true, false, ((VisualInterruptionDecisionProviderImpl.DecisionImpl) ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).makeAndLogHeadsUpDecision(notificationEntry)).shouldInterrupt, true, false, false, false));
        ((SystemClockImpl) systemClock).getClass();
        headsUpCoordinator.setUpdateTime(notificationEntry, System.currentTimeMillis());
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryCleanUp(NotificationEntry notificationEntry) {
        this.this$0.mHeadsUpViewBinder.abortBindCallback(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        headsUpCoordinator.mPostedEntries.remove(notificationEntry.key);
        ArrayMap arrayMap = headsUpCoordinator.mEntriesUpdateTimes;
        String str = notificationEntry.key;
        arrayMap.remove(str);
        headsUpCoordinator.cancelHeadsUpBind(notificationEntry);
        HeadsUpManager headsUpManager = headsUpCoordinator.mHeadsUpManager;
        if (((HeadsUpManagerImpl) headsUpManager).isHeadsUpEntry(str)) {
            RemoteInputController remoteInputController = headsUpCoordinator.mRemoteInputManager.mRemoteInputController;
            ((HeadsUpManagerImpl) headsUpManager).removeNotification(str, SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "onEntryRemoved, reason: "), (remoteInputController == null || !remoteInputController.mSpinning.containsKey(str) || NotificationRemoteInputManager.FORCE_REMOTE_INPUT_HISTORY) ? false : true);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        boolean z = ((VisualInterruptionDecisionProviderImpl.DecisionImpl) ((VisualInterruptionDecisionProviderImpl) headsUpCoordinator.mVisualInterruptionDecisionProvider).makeAndLogHeadsUpDecision(notificationEntry)).shouldInterrupt;
        boolean z2 = notificationEntry.interruption;
        String str = notificationEntry.key;
        boolean z3 = !z2 || (notificationEntry.mSbn.getNotification().flags & 8) == 0;
        boolean zIsHeadsUpEntry = ((HeadsUpManagerImpl) headsUpCoordinator.mHeadsUpManager).isHeadsUpEntry(str);
        boolean zIsEntryBinding = headsUpCoordinator.isEntryBinding(notificationEntry);
        LinkedHashMap linkedHashMap = headsUpCoordinator.mPostedEntries;
        HeadsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1 headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1 = new HeadsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1();
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$entry = notificationEntry;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$shouldHeadsUpEver = z;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$shouldHeadsUpAgain = z3;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$isHeadsUpEntry = zIsHeadsUpEntry;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$isBinding = zIsEntryBinding;
        VarHandle.storeStoreFence();
        HeadsUpCoordinator.PostedEntry postedEntry = (HeadsUpCoordinator.PostedEntry) linkedHashMap.compute(str, headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1);
        if (postedEntry != null && !postedEntry.shouldHeadsUpEver && !postedEntry.isHeadsUpEntry && postedEntry.isBinding) {
            headsUpCoordinator.cancelHeadsUpBind(postedEntry.entry);
        }
        ((SystemClockImpl) headsUpCoordinator.mSystemClock).getClass();
        headsUpCoordinator.setUpdateTime(notificationEntry, System.currentTimeMillis());
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onRankingApplied() {
        Long l;
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        SystemClock systemClock = headsUpCoordinator.mSystemClock;
        HeadsUpCoordinatorLogger headsUpCoordinatorLogger = headsUpCoordinator.mLogger;
        VisualInterruptionDecisionProvider visualInterruptionDecisionProvider = headsUpCoordinator.mVisualInterruptionDecisionProvider;
        NotifPipeline notifPipeline = headsUpCoordinator.mNotifPipeline;
        if (notifPipeline == null) {
            notifPipeline = null;
        }
        for (NotificationEntry notificationEntry : notifPipeline.getAllNotifs()) {
            ArrayMap arrayMap = headsUpCoordinator.mEntriesUpdateTimes;
            String str = notificationEntry.key;
            if (arrayMap.containsKey(str) && (l = (Long) headsUpCoordinator.mEntriesUpdateTimes.get(str)) != null) {
                long jLongValue = l.longValue();
                ((SystemClockImpl) systemClock).getClass();
                if (System.currentTimeMillis() - jLongValue <= 2000 && !notificationEntry.interruption) {
                    Long l2 = (Long) headsUpCoordinator.mFSIUpdateCandidates.get(str);
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        ((SystemClockImpl) systemClock).getClass();
                        if (System.currentTimeMillis() - jLongValue2 <= 2000) {
                            VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision = ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).makeUnloggedFullScreenIntentDecision(notificationEntry);
                            VisualInterruptionDecisionProviderImpl.FullScreenIntentDecisionImpl fullScreenIntentDecisionImpl = (VisualInterruptionDecisionProviderImpl.FullScreenIntentDecisionImpl) fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision;
                            if (fullScreenIntentDecisionImpl.getShouldInterrupt()) {
                                String logReason = fullScreenIntentDecisionImpl.getLogReason();
                                LogBuffer logBuffer = headsUpCoordinatorLogger.buffer;
                                LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", LogLevel.DEBUG, new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(2), null);
                                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                                logMessageImpl.str1 = str;
                                logMessageImpl.str2 = logReason;
                                logBuffer.commit(logMessageObtain);
                                ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).logFullScreenIntentDecision(fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision);
                                headsUpCoordinator.mLaunchFullScreenIntentProvider.launchFullScreenIntent(notificationEntry);
                                headsUpCoordinator.mFSIUpdateCandidates.remove(str);
                            } else if (!fullScreenIntentDecisionImpl.getWouldInterruptWithoutDnd()) {
                                String logReason2 = fullScreenIntentDecisionImpl.getLogReason();
                                LogBuffer logBuffer2 = headsUpCoordinatorLogger.buffer;
                                LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpCoordinator", LogLevel.DEBUG, new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(0), null);
                                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                                logMessageImpl2.str1 = str;
                                logMessageImpl2.str2 = logReason2;
                                logBuffer2.commit(logMessageObtain2);
                                ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).logFullScreenIntentDecision(fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision);
                                headsUpCoordinator.mFSIUpdateCandidates.remove(str);
                            }
                        }
                    }
                    VisualInterruptionDecisionProvider.Decision decisionMakeUnloggedHeadsUpDecision = ((VisualInterruptionDecisionProviderImpl) visualInterruptionDecisionProvider).makeUnloggedHeadsUpDecision(notificationEntry);
                    boolean z = ((VisualInterruptionDecisionProviderImpl.DecisionImpl) decisionMakeUnloggedHeadsUpDecision).shouldInterrupt;
                    HeadsUpCoordinator.PostedEntry postedEntry = (HeadsUpCoordinator.PostedEntry) headsUpCoordinator.mPostedEntries.get(str);
                    if ((postedEntry != null ? postedEntry.shouldHeadsUpEver : false) != z) {
                        String str2 = ((VisualInterruptionDecisionProviderImpl.DecisionImpl) decisionMakeUnloggedHeadsUpDecision).logReason;
                        LogBuffer logBuffer3 = headsUpCoordinatorLogger.buffer;
                        LogMessage logMessageObtain3 = logBuffer3.obtain("HeadsUpCoordinator", LogLevel.DEBUG, new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(1), null);
                        LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
                        logMessageImpl3.str1 = str;
                        logMessageImpl3.bool1 = z;
                        logMessageImpl3.str2 = str2;
                        logBuffer3.commit(logMessageObtain3);
                        onEntryUpdated(notificationEntry);
                    }
                }
            }
        }
    }
}
