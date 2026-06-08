package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeListBuilderLogger {
    public LogBuffer buffer;
    public boolean logRankInFinalList;

    public final void logGroupEntry(GroupEntry groupEntry, String str) {
        boolean z = this.logRankInFinalList;
        LogBuffer logBuffer = this.buffer;
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (notificationEntry != null) {
            LogLevel logLevel = LogLevel.DEBUG;
            ShadeListBuilderLogger$$ExternalSyntheticLambda17 shadeListBuilderLogger$$ExternalSyntheticLambda17 = new ShadeListBuilderLogger$$ExternalSyntheticLambda17(1);
            shadeListBuilderLogger$$ExternalSyntheticLambda17.f$0 = str;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda17, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.bool1 = z;
            logMessageImpl.int2 = notificationEntry.mRanking.getRank();
            logBuffer.commit(logMessageObtain);
        }
        int size = groupEntry.mUnmodifiableChildren.size();
        for (int i = 0; i < size; i++) {
            NotificationEntry notificationEntry2 = (NotificationEntry) groupEntry.mUnmodifiableChildren.get(i);
            LogLevel logLevel2 = LogLevel.DEBUG;
            ShadeListBuilderLogger$$ExternalSyntheticLambda17 shadeListBuilderLogger$$ExternalSyntheticLambda172 = new ShadeListBuilderLogger$$ExternalSyntheticLambda17(2);
            shadeListBuilderLogger$$ExternalSyntheticLambda172.f$0 = str;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain2 = logBuffer.obtain("ShadeListBuilder", logLevel2, shadeListBuilderLogger$$ExternalSyntheticLambda172, null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.int1 = i;
            notificationEntry2.getClass();
            logMessageImpl2.str1 = NotificationUtils.logKey(notificationEntry2);
            logMessageImpl2.bool1 = z;
            logMessageImpl2.int2 = notificationEntry2.mRanking.getRank();
            logBuffer.commit(logMessageObtain2);
        }
    }

    public final void logPipelineEntry(PipelineEntry pipelineEntry, int i, String str) {
        String strValueOf;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeListBuilderLogger$$ExternalSyntheticLambda17 shadeListBuilderLogger$$ExternalSyntheticLambda17 = new ShadeListBuilderLogger$$ExternalSyntheticLambda17(0);
        shadeListBuilderLogger$$ExternalSyntheticLambda17.f$0 = str;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda17, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = NotificationUtils.logKey(pipelineEntry);
        logMessageImpl.bool1 = this.logRankInFinalList;
        if (pipelineEntry instanceof BundleEntry) {
            String str2 = pipelineEntry.key;
            ListEntry listEntry = (ListEntry) CollectionsKt.getOrNull(0, ((BundleEntry) pipelineEntry).children);
            NotificationEntry representativeEntry = listEntry != null ? listEntry.getRepresentativeEntry() : null;
            representativeEntry.getClass();
            strValueOf = str2 + ":" + representativeEntry.mRanking.getRank();
        } else {
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            listEntryAsListEntry.getClass();
            NotificationEntry representativeEntry2 = listEntryAsListEntry.getRepresentativeEntry();
            representativeEntry2.getClass();
            strValueOf = String.valueOf(representativeEntry2.mRanking.getRank());
        }
        logMessageImpl.str2 = strValueOf;
        logBuffer.commit(logMessageObtain);
    }

    public final void logPluggableInvalidated(String str, Pluggable pluggable, int i, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", LogLevel.DEBUG, new ShadeListBuilderLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = pluggable.mName;
        logMessageImpl.int1 = i;
        logMessageImpl.str3 = str2;
        logBuffer.commit(logMessageObtain);
    }
}
