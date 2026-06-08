package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.service.notification.NotificationListenerService;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifCollectionInconsistencyTracker {
    public boolean attached;
    public NotifCollection$$ExternalSyntheticLambda3 coalescedKeySetAccessor;
    public NotifCollection$$ExternalSyntheticLambda3 collectedKeySetAccessor;
    public NotifCollectionLogger logger;
    public Set missingNotifications;
    public Set notificationsWithoutRankings;

    public final void maybeLogInconsistentRankings(Set set, Map map, NotificationListenerService.RankingMap rankingMap) {
        LogBuffer logBuffer = this.logger.buffer;
        if ((set.isEmpty() && map.isEmpty()) || set.equals(map.keySet())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            String str2 = ArraysKt.contains(rankingMap.getOrderedKeys(), str) ? !map.containsKey(str) ? str : null : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        List listSorted = CollectionsKt.sorted(arrayList);
        if (!listSorted.isEmpty()) {
            int size = map.size();
            LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(15), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = size;
            logMessageImpl.int1 = listSorted.size();
            logMessageImpl.str1 = CollectionsKt.joinToString$default(listSorted, null, null, null, new NotifCollectionLogger$$ExternalSyntheticLambda3(16), 31);
            logBuffer.commit(logMessageObtain);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            NotificationEntry notificationEntry = (NotificationEntry) entry.getValue();
            if (set.contains(str3)) {
                notificationEntry = null;
            }
            if (notificationEntry != null) {
                arrayList2.add(notificationEntry);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new NotifCollectionInconsistencyTracker$maybeLogInconsistentRankings$$inlined$sortedBy$1());
        if (listSortedWith.isEmpty()) {
            return;
        }
        int size2 = map.size();
        LogMessage logMessageObtain2 = logBuffer.obtain("NotifCollection", LogLevel.WARNING, new NotifCollectionLogger$$ExternalSyntheticLambda3(12), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.int1 = size2;
        logMessageImpl2.int2 = listSortedWith.size();
        logMessageImpl2.str1 = CollectionsKt.joinToString$default(listSortedWith, null, null, null, new NotifCollectionLogger$$ExternalSyntheticLambda3(13), 31);
        logBuffer.commit(logMessageObtain2);
        LogMessage logMessageObtain3 = logBuffer.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda3(14), null);
        String[] orderedKeys = rankingMap.getOrderedKeys();
        ArrayList arrayList3 = new ArrayList(orderedKeys.length);
        for (String str4 : orderedKeys) {
            String strLogKey = NotificationUtils.logKey(str4);
            if (strLogKey == null) {
                strLogKey = "null";
            }
            arrayList3.add(strLogKey);
        }
        ((LogMessageImpl) logMessageObtain3).str1 = arrayList3.toString();
        logBuffer.commit(logMessageObtain3);
    }

    public final void maybeLogMissingNotifications(Set set, Set set2) {
        LogBuffer logBuffer = this.logger.buffer;
        if ((set.isEmpty() && set2.isEmpty()) || set.equals(set2)) {
            return;
        }
        List listSorted = CollectionsKt.sorted(SetsKt.minus(set, (Iterable) set2));
        if (!listSorted.isEmpty()) {
            int size = set2.size();
            LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(17), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = size;
            logMessageImpl.int2 = listSorted.size();
            logMessageImpl.str1 = CollectionsKt.joinToString$default(listSorted, null, null, null, new NotifCollectionLogger$$ExternalSyntheticLambda0(1), 31);
            logBuffer.commit(logMessageObtain);
        }
        List listSorted2 = CollectionsKt.sorted(SetsKt.minus(set2, (Iterable) set));
        if (listSorted2.isEmpty()) {
            return;
        }
        int size2 = set2.size();
        LogMessage logMessageObtain2 = logBuffer.obtain("NotifCollection", LogLevel.WARNING, new NotifCollectionLogger$$ExternalSyntheticLambda0(22), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.int1 = size2;
        logMessageImpl2.int2 = listSorted2.size();
        logMessageImpl2.str1 = CollectionsKt.joinToString$default(listSorted2, null, null, null, new NotifCollectionLogger$$ExternalSyntheticLambda3(0), 31);
        logBuffer.commit(logMessageObtain2);
    }
}
