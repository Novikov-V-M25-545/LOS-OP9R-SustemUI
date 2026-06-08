package com.android.systemui.privacy;

import android.app.ActivityManager;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.settings.UserTrackerImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppOpsPrivacyItemMonitor$appOpsCallback$1 implements AppOpsController.Callback {
    public /* synthetic */ AppOpsPrivacyItemMonitor this$0;

    @Override // com.android.systemui.appops.AppOpsController.Callback
    public final void onActiveStateChanged(int i, int i2, String str, boolean z) {
        Object next;
        boolean z2;
        AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor = this.this$0;
        synchronized (appOpsPrivacyItemMonitor.lock) {
            AppOpsPrivacyItemMonitor.Companion.getClass();
            if (!ArraysKt.contains(i, AppOpsPrivacyItemMonitor.OPS_MIC_CAMERA) || appOpsPrivacyItemMonitor.micCameraAvailable) {
                if (ArraysKt.contains(i, AppOpsPrivacyItemMonitor.OPS_LOCATION)) {
                    return;
                }
                List userProfiles = ((UserTrackerImpl) appOpsPrivacyItemMonitor.userTracker).getUserProfiles();
                if (userProfiles == null || !userProfiles.isEmpty()) {
                    Iterator it = userProfiles.iterator();
                    while (it.hasNext()) {
                        if (((UserInfo) it.next()).id == UserHandle.getUserId(i2)) {
                            break;
                        }
                    }
                }
                AppOpsPrivacyItemMonitor.Companion.getClass();
                if (ArraysKt.contains(i, AppOpsPrivacyItemMonitor.USER_INDEPENDENT_OPS)) {
                    PrivacyLogger privacyLogger = appOpsPrivacyItemMonitor.logger;
                    LogLevel logLevel = LogLevel.INFO;
                    PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(7);
                    LogBuffer logBuffer = privacyLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null);
                    ((LogMessageImpl) logMessageObtain).int1 = i;
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.int2 = i2;
                    logMessageImpl.str1 = str;
                    logMessageImpl.bool1 = z;
                    logBuffer.commit(logMessageObtain);
                    AppOpsPrivacyItemMonitor.Companion.getClass();
                    if (ArraysKt.contains(i, AppOpsPrivacyItemMonitor.OPS_LOCATION)) {
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = appOpsPrivacyItemMonitor.activityManager.getRunningAppProcesses();
                        if (runningAppProcesses == null) {
                            runningAppProcesses = EmptyList.INSTANCE;
                        }
                        Iterator<T> it2 = runningAppProcesses.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it2.next();
                                if (((ActivityManager.RunningAppProcessInfo) next).uid == i2) {
                                    break;
                                }
                            }
                        }
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                        int i3 = runningAppProcessInfo != null ? runningAppProcessInfo.importance : -1;
                        PrivacyLogger privacyLogger2 = appOpsPrivacyItemMonitor.logger;
                        Iterator<ActivityManager.RunningAppProcessInfo> it3 = appOpsPrivacyItemMonitor.activityManager.getRunningAppProcesses().iterator();
                        while (true) {
                            z2 = false;
                            if (!it3.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next2 = it3.next();
                            if (next2.uid == i2) {
                                if (next2.importance > 125) {
                                    z2 = true;
                                }
                            }
                        }
                        boolean z3 = !z2;
                        boolean zIsSystemApp = appOpsPrivacyItemMonitor.isSystemApp(i, str, i2);
                        LogLevel logLevel2 = LogLevel.INFO;
                        PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda02 = new PrivacyLogger$$ExternalSyntheticLambda0(6);
                        LogBuffer logBuffer2 = privacyLogger2.buffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("PrivacyLog", logLevel2, privacyLogger$$ExternalSyntheticLambda02, null);
                        ((LogMessageImpl) logMessageObtain2).int1 = i2;
                        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                        logMessageImpl2.int2 = i3;
                        logMessageImpl2.str1 = str;
                        logMessageImpl2.bool1 = z3;
                        logMessageImpl2.bool2 = zIsSystemApp;
                        logBuffer2.commit(logMessageObtain2);
                    }
                    appOpsPrivacyItemMonitor.dispatchOnPrivacyItemsChanged();
                }
            }
        }
    }
}
