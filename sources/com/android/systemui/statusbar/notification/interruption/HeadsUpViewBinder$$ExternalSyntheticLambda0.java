package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpViewBinder$$ExternalSyntheticLambda0 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ HeadsUpViewBinder f$0;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.f$0.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", LogLevel.INFO, new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(3), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
    }
}
