package com.android.systemui.statusbar.policy;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SmartReplyStateInflaterKt {
    public static final ThreadPoolExecutor iconTaskThreadPool = new ThreadPoolExecutor(0, 25, 1, TimeUnit.MINUTES, new SynchronousQueue());
    public static final boolean DEBUG = Log.isLoggable("SmartReplyViewInflater", 3);

    public static final boolean shouldShowSmartReplyView(StatusBarNotification statusBarNotification, InflatedSmartReplyState inflatedSmartReplyState) {
        if (statusBarNotification == null) {
            return false;
        }
        if ((inflatedSmartReplyState.smartReplies == null && inflatedSmartReplyState.smartActions == null) || statusBarNotification.getNotification().extras.getBoolean("android.remoteInputSpinner", false)) {
            return false;
        }
        return !statusBarNotification.getNotification().extras.getBoolean("android.hideSmartReplies", false);
    }
}
