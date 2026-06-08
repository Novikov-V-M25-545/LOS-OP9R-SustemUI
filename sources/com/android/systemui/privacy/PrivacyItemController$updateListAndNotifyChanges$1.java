package com.android.systemui.privacy;

import android.content.pm.UserInfo;
import android.os.SystemClock;
import android.os.UserHandle;
import com.android.systemui.appops.AppOpItem;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.privacy.logging.PrivacyLoggerKt;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyItemController$updateListAndNotifyChanges$1 implements Runnable {
    public /* synthetic */ DelayableExecutor $uiExecutor;
    public /* synthetic */ PrivacyItemController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        PrivacyLogger privacyLogger;
        ArrayList arrayList;
        PrivacyItemController privacyItemController = this.this$0;
        ExecutorImpl.ExecutionToken executionToken = privacyItemController.holdingRunnableCanceler;
        if (executionToken != null) {
            executionToken.run();
            privacyItemController.holdingRunnableCanceler = null;
        }
        if (privacyItemController.listening) {
            Set<AppOpsPrivacyItemMonitor> set = privacyItemController.privacyItemMonitors;
            ArrayList arrayList2 = new ArrayList();
            for (AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor : set) {
                List activeAppOps = ((AppOpsControllerImpl) appOpsPrivacyItemMonitor.appOpsController).getActiveAppOps(true);
                List userProfiles = ((UserTrackerImpl) appOpsPrivacyItemMonitor.userTracker).getUserProfiles();
                Assert.isNotMainThread();
                synchronized (appOpsPrivacyItemMonitor.lock) {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : activeAppOps) {
                            AppOpItem appOpItem = (AppOpItem) obj;
                            if (userProfiles == null || !userProfiles.isEmpty()) {
                                Iterator it = userProfiles.iterator();
                                while (it.hasNext()) {
                                    if (((UserInfo) it.next()).id == UserHandle.getUserId(appOpItem.mUid)) {
                                        break;
                                    }
                                }
                            }
                            if (ArraysKt.contains(appOpItem.mCode, AppOpsPrivacyItemMonitor.USER_INDEPENDENT_OPS)) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList3.size();
                        int i = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList3.get(i2);
                            i2++;
                            ((AppOpItem) obj2).getClass();
                            arrayList4.add(obj2);
                        }
                        arrayList = new ArrayList();
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            AppOpItem appOpItem2 = (AppOpItem) obj3;
                            appOpItem2.getClass();
                            PrivacyItem privacyItemLocked = appOpsPrivacyItemMonitor.toPrivacyItemLocked(appOpItem2);
                            if (privacyItemLocked != null) {
                                arrayList.add(privacyItemLocked);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                CollectionsKt__MutableCollectionsKt.addAll(CollectionsKt.distinct(arrayList), arrayList2);
            }
            List<PrivacyItem> listDistinct = CollectionsKt.distinct(arrayList2);
            PrivacyLogger privacyLogger2 = privacyItemController.logger;
            LogLevel logLevel = LogLevel.INFO;
            PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(2);
            LogBuffer logBuffer = privacyLogger2.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null);
            ((LogMessageImpl) logMessageObtain).str1 = PrivacyLogger.listToString(listDistinct);
            logBuffer.commit(logMessageObtain);
            ((SystemClockImpl) privacyItemController.systemClock).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - 5000;
            List privacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core = privacyItemController.getPrivacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : privacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core) {
                PrivacyItem privacyItem = (PrivacyItem) obj4;
                if (privacyItem.timeStampElapsed <= jElapsedRealtime) {
                    privacyLogger = privacyLogger2;
                } else if (listDistinct == null || !listDistinct.isEmpty()) {
                    for (PrivacyItem privacyItem2 : listDistinct) {
                        if (privacyItem2.privacyType == privacyItem.privacyType && privacyItem2.application.equals(privacyItem.application)) {
                            privacyLogger = privacyLogger2;
                            if (privacyItem2.timeStampElapsed == privacyItem.timeStampElapsed) {
                                break;
                            }
                        } else {
                            privacyLogger = privacyLogger2;
                        }
                        privacyLogger2 = privacyLogger;
                    }
                    privacyLogger = privacyLogger2;
                    arrayList5.add(obj4);
                } else {
                    privacyLogger = privacyLogger2;
                    arrayList5.add(obj4);
                }
                privacyLogger2 = privacyLogger;
            }
            PrivacyLogger privacyLogger3 = privacyLogger2;
            if (!arrayList5.isEmpty()) {
                LogLevel logLevel2 = LogLevel.DEBUG;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda02 = new PrivacyLogger$$ExternalSyntheticLambda0(14);
                LogBuffer logBuffer2 = privacyLogger3.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("PrivacyLog", logLevel2, privacyLogger$$ExternalSyntheticLambda02, null);
                ((LogMessageImpl) logMessageObtain2).str1 = PrivacyLogger.listToString(arrayList5);
                logBuffer2.commit(logMessageObtain2);
                Iterator it2 = arrayList5.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        long j = ((PrivacyItem) next).timeStampElapsed;
                        do {
                            Object next2 = it2.next();
                            long j2 = ((PrivacyItem) next2).timeStampElapsed;
                            if (j > j2) {
                                next = next2;
                                j = j2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                next.getClass();
                long j3 = ((PrivacyItem) next).timeStampElapsed - jElapsedRealtime;
                LogLevel logLevel3 = LogLevel.INFO;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda03 = new PrivacyLogger$$ExternalSyntheticLambda0(13);
                LogBuffer logBuffer3 = privacyLogger3.buffer;
                LogMessage logMessageObtain3 = logBuffer3.obtain("PrivacyLog", logLevel3, privacyLogger$$ExternalSyntheticLambda03, null);
                ((LogMessageImpl) logMessageObtain3).str1 = PrivacyLoggerKt.DATE_FORMAT.format(Long.valueOf(System.currentTimeMillis() + j3));
                logBuffer3.commit(logMessageObtain3);
                privacyItemController.holdingRunnableCanceler = privacyItemController.bgExecutor.executeDelayed(privacyItemController.updateListAndNotifyChanges, j3);
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : listDistinct) {
                if (!((PrivacyItem) obj5).paused) {
                    arrayList6.add(obj5);
                }
            }
            privacyItemController.privacyList = CollectionsKt.plus((Iterable) arrayList5, (Collection) arrayList6);
        } else {
            privacyItemController.privacyList = EmptyList.INSTANCE;
        }
        ((ExecutorImpl) this.$uiExecutor).execute(this.this$0.notifyChanges);
    }
}
