package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface AppToWebRepository {
    Object getAppToWebIntent(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Continuation continuation);

    Object isBrowserSessionAvailable(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation);

    boolean isCapturedLinkAvailable(int i);

    void onCapturedLinkUsed(int i);

    void setCapturedLink(int i, Uri uri, long j);

    boolean updateAppToWebEducationRequestTimestamp(int i, long j);
}
