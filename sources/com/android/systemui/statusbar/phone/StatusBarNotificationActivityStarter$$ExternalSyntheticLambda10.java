package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda10 {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ PendingIntent f$3;
    public /* synthetic */ Intent f$4;
    public /* synthetic */ NotificationEntry f$5;

    public final int startPendingIntent(RemoteAnimationAdapter remoteAnimationAdapter) {
        Bundle activityOptions;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        int i = this.f$2;
        PendingIntent pendingIntent = this.f$3;
        Intent intent = this.f$4;
        NotificationEntry notificationEntry = this.f$5;
        statusBarNotificationActivityStarter.getClass();
        long j = expandableNotificationRow.mLastActionUpTime;
        expandableNotificationRow.mLastActionUpTime = 0L;
        if (j > 0) {
            boolean z = ((KeyguardStateControllerImpl) statusBarNotificationActivityStarter.mKeyguardStateController).mShowing;
            ActivityOptions defaultActivityOptions = CentralSurfaces.getDefaultActivityOptions(remoteAnimationAdapter);
            defaultActivityOptions.setSourceInfo(z ? 3 : 2, j);
            defaultActivityOptions.setLaunchDisplayId(i);
            defaultActivityOptions.setCallerDisplayId(i);
            defaultActivityOptions.setPendingIntentBackgroundActivityLaunchAllowed(true);
            activityOptions = defaultActivityOptions.toBundle();
        } else {
            activityOptions = CentralSurfaces.getActivityOptions(i, remoteAnimationAdapter);
        }
        int iSendAndReturnResult = pendingIntent.sendAndReturnResult(statusBarNotificationActivityStarter.mContext, 0, intent, null, null, null, activityOptions);
        LogBuffer logBuffer = statusBarNotificationActivityStarter.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifActivityStarter", LogLevel.INFO, new StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0(9), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        Intent intent2 = pendingIntent.getIntent();
        logMessageImpl.str2 = intent2 != null ? intent2.toString() : null;
        logMessageImpl.int1 = iSendAndReturnResult;
        logBuffer.commit(logMessageObtain);
        return iSendAndReturnResult;
    }
}
