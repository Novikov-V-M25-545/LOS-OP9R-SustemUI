package com.android.systemui.statusbar.notification.collection.coalescer;

import android.app.NotificationChannel;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.util.Assert;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GroupCoalescer implements Dumpable, PipelineDumpable {
    public Map mBatches;
    public SystemClock mClock;
    public Map mCoalescedEvents;
    public GroupCoalescer$$ExternalSyntheticLambda0 mEventComparator;
    public NotifCollection.AnonymousClass1 mHandler;
    public AnonymousClass1 mListener;
    public GroupCoalescerLogger mLogger;
    public DelayableExecutor mMainExecutor;
    public long mMaxGroupLingerDuration;
    public long mMinGroupLingerDuration;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotificationListener.NotificationHandler {
        public /* synthetic */ GroupCoalescer this$0;

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            this.this$0.mHandler.onNotificationChannelModified(str, userHandle, notificationChannel, i);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            GroupCoalescer groupCoalescer = this.this$0;
            GroupCoalescer.m2573$$Nest$mmaybeEmitBatch(groupCoalescer, statusBarNotification);
            GroupCoalescer.m2572$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            if (((ArrayMap) groupCoalescer.mCoalescedEvents).containsKey(statusBarNotification.getKey())) {
                throw new IllegalStateException("Notification has already been coalesced: " + statusBarNotification.getKey());
            }
            if (!statusBarNotification.isGroup()) {
                groupCoalescer.mHandler.onNotificationPosted(statusBarNotification, rankingMap);
                return;
            }
            String groupKey = statusBarNotification.getGroupKey();
            EventBatch eventBatch = (EventBatch) ((ArrayMap) groupCoalescer.mBatches).get(groupKey);
            if (eventBatch == null) {
                ((SystemClockImpl) groupCoalescer.mClock).getClass();
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                eventBatch = new EventBatch();
                eventBatch.mMembers = new ArrayList();
                eventBatch.mCreatedTimestamp = jElapsedRealtime;
                eventBatch.mGroupKey = groupKey;
                VarHandle.storeStoreFence();
                ((ArrayMap) groupCoalescer.mBatches).put(groupKey, eventBatch);
            }
            String key = statusBarNotification.getKey();
            int size = ((ArrayList) eventBatch.mMembers).size();
            String key2 = statusBarNotification.getKey();
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            if (!rankingMap.getRanking(key2, ranking)) {
                throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ranking map does not contain key ", key2));
            }
            CoalescedEvent coalescedEvent = new CoalescedEvent();
            coalescedEvent.key = key;
            coalescedEvent.position = size;
            coalescedEvent.sbn = statusBarNotification;
            coalescedEvent.ranking = ranking;
            coalescedEvent.batch = eventBatch;
            VarHandle.storeStoreFence();
            ((ArrayMap) groupCoalescer.mCoalescedEvents).put(key, coalescedEvent);
            eventBatch.mMembers.add(coalescedEvent);
            ExecutorImpl.ExecutionToken executionToken = eventBatch.mCancelShortTimeout;
            if (executionToken != null) {
                executionToken.run();
            }
            DelayableExecutor delayableExecutor = groupCoalescer.mMainExecutor;
            GroupCoalescer$$ExternalSyntheticLambda1 groupCoalescer$$ExternalSyntheticLambda1 = new GroupCoalescer$$ExternalSyntheticLambda1();
            groupCoalescer$$ExternalSyntheticLambda1.f$0 = groupCoalescer;
            groupCoalescer$$ExternalSyntheticLambda1.f$1 = eventBatch;
            VarHandle.storeStoreFence();
            eventBatch.mCancelShortTimeout = delayableExecutor.executeDelayed(groupCoalescer$$ExternalSyntheticLambda1, groupCoalescer.mMinGroupLingerDuration);
            GroupCoalescerLogger groupCoalescerLogger = groupCoalescer.mLogger;
            String key3 = statusBarNotification.getKey();
            LogBuffer logBuffer = groupCoalescerLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", LogLevel.INFO, new GroupCoalescerLogger$$ExternalSyntheticLambda0(3), null);
            ((LogMessageImpl) logMessageObtain).str1 = key3;
            logBuffer.commit(logMessageObtain);
            groupCoalescer.mHandler.onNotificationRankingUpdate(rankingMap);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            GroupCoalescer groupCoalescer = this.this$0;
            GroupCoalescer.m2572$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            groupCoalescer.mHandler.onNotificationRankingUpdate(rankingMap);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
            GroupCoalescer groupCoalescer = this.this$0;
            GroupCoalescer.m2573$$Nest$mmaybeEmitBatch(groupCoalescer, statusBarNotification);
            GroupCoalescer.m2572$$Nest$mapplyRanking(groupCoalescer, rankingMap);
            groupCoalescer.mHandler.onNotificationRemoved(statusBarNotification, rankingMap, i);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationsInitialized() {
            this.this$0.mHandler.onNotificationsInitialized();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mapplyRanking, reason: not valid java name */
    public static void m2572$$Nest$mapplyRanking(GroupCoalescer groupCoalescer, NotificationListenerService.RankingMap rankingMap) {
        for (CoalescedEvent coalescedEvent : ((ArrayMap) groupCoalescer.mCoalescedEvents).values()) {
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            if (rankingMap.getRanking(coalescedEvent.key, ranking)) {
                coalescedEvent.ranking = ranking;
            } else {
                GroupCoalescerLogger groupCoalescerLogger = groupCoalescer.mLogger;
                String str = coalescedEvent.key;
                LogBuffer logBuffer = groupCoalescerLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", LogLevel.WARNING, new GroupCoalescerLogger$$ExternalSyntheticLambda0(2), null);
                ((LogMessageImpl) logMessageObtain).str1 = str;
                logBuffer.commit(logMessageObtain);
            }
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mmaybeEmitBatch, reason: not valid java name */
    public static void m2573$$Nest$mmaybeEmitBatch(GroupCoalescer groupCoalescer, StatusBarNotification statusBarNotification) {
        GroupCoalescerLogger groupCoalescerLogger = groupCoalescer.mLogger;
        CoalescedEvent coalescedEvent = (CoalescedEvent) ((ArrayMap) groupCoalescer.mCoalescedEvents).get(statusBarNotification.getKey());
        EventBatch eventBatch = (EventBatch) ((ArrayMap) groupCoalescer.mBatches).get(statusBarNotification.getGroupKey());
        ((SystemClockImpl) groupCoalescer.mClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (coalescedEvent == null) {
            if (eventBatch == null || jElapsedRealtime - eventBatch.mCreatedTimestamp < groupCoalescer.mMaxGroupLingerDuration) {
                return;
            }
            String key = statusBarNotification.getKey();
            String str = eventBatch.mGroupKey;
            LogBuffer logBuffer = groupCoalescerLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", LogLevel.INFO, new GroupCoalescerLogger$$ExternalSyntheticLambda0(4), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = key;
            logMessageImpl.str2 = str;
            logBuffer.commit(logMessageObtain);
            groupCoalescer.emitBatch(eventBatch);
            return;
        }
        String key2 = statusBarNotification.getKey();
        EventBatch eventBatch2 = coalescedEvent.batch;
        Objects.requireNonNull(eventBatch2);
        String str2 = eventBatch2.mGroupKey;
        LogBuffer logBuffer2 = groupCoalescerLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("GroupCoalescer", LogLevel.DEBUG, new GroupCoalescerLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.str1 = key2;
        logMessageImpl2.str2 = str2;
        logBuffer2.commit(logMessageObtain2);
        EventBatch eventBatch3 = coalescedEvent.batch;
        Objects.requireNonNull(eventBatch3);
        groupCoalescer.emitBatch(eventBatch3);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ((SystemClockImpl) this.mClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        printWriter.println();
        printWriter.println("Coalesced notifications:");
        int i = 0;
        for (EventBatch eventBatch : ((ArrayMap) this.mBatches).values()) {
            printWriter.println("   Batch " + eventBatch.mGroupKey + ":");
            printWriter.println("       Created " + (jElapsedRealtime - eventBatch.mCreatedTimestamp) + "ms ago");
            Iterator it = eventBatch.mMembers.iterator();
            while (it.hasNext()) {
                printWriter.println("       " + ((CoalescedEvent) it.next()).key);
                i++;
            }
        }
        if (i != ((ArrayMap) this.mCoalescedEvents).size()) {
            printWriter.println("    ERROR: batches contain " + ((ArrayMap) this.mCoalescedEvents).size() + " events but am tracking " + ((ArrayMap) this.mCoalescedEvents).size() + " total events");
            printWriter.println("    All tracked events:");
            Iterator it2 = ((ArrayMap) this.mCoalescedEvents).values().iterator();
            while (it2.hasNext()) {
                printWriter.println("        " + ((CoalescedEvent) it2.next()).key);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(this.mHandler, "handler");
    }

    public final void emitBatch(EventBatch eventBatch) {
        Map map = this.mBatches;
        String str = eventBatch.mGroupKey;
        if (eventBatch != ((ArrayMap) map).get(str)) {
            throw new IllegalStateException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Cannot emit out-of-date batch ", str));
        }
        if (eventBatch.mMembers.isEmpty()) {
            throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Batch ", str, " cannot be empty"));
        }
        ExecutorImpl.ExecutionToken executionToken = eventBatch.mCancelShortTimeout;
        if (executionToken != null) {
            executionToken.run();
            eventBatch.mCancelShortTimeout = null;
        }
        ((ArrayMap) this.mBatches).remove(str);
        ArrayList arrayList = new ArrayList(eventBatch.mMembers);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            CoalescedEvent coalescedEvent = (CoalescedEvent) obj;
            ((ArrayMap) this.mCoalescedEvents).remove(coalescedEvent.key);
            coalescedEvent.batch = null;
        }
        arrayList.sort(this.mEventComparator);
        ((SystemClockImpl) this.mClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - eventBatch.mCreatedTimestamp;
        GroupCoalescerLogger groupCoalescerLogger = this.mLogger;
        int size2 = ((ArrayList) eventBatch.mMembers).size();
        LogBuffer logBuffer = groupCoalescerLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("GroupCoalescer", LogLevel.DEBUG, new GroupCoalescerLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = size2;
        logMessageImpl.long1 = jElapsedRealtime;
        logBuffer.commit(logMessageObtain);
        NotifCollection notifCollection = this.mHandler.this$0;
        Assert.isMainThread();
        NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
        String groupKey = ((CoalescedEvent) arrayList.get(0)).sbn.getGroupKey();
        int size3 = arrayList.size();
        LogBuffer logBuffer2 = notifCollectionLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(17), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.str1 = NotificationUtils.logKey(groupKey);
        logMessageImpl2.int1 = size3;
        logBuffer2.commit(logMessageObtain2);
        int size4 = arrayList.size();
        while (i < size4) {
            Object obj2 = arrayList.get(i);
            i++;
            CoalescedEvent coalescedEvent2 = (CoalescedEvent) obj2;
            notifCollection.postNotification(coalescedEvent2.ranking, coalescedEvent2.sbn);
        }
        notifCollection.dispatchEventsAndRebuildList("onNotificationGroupPosted");
    }
}
