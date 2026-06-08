package com.android.wm.shell.bubbles;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleResizabilityChecker {
    public static boolean isResizableActivity(Intent intent, PackageManager packageManager, String str) {
        if (intent == null) {
            Log.w("BubbleResizeChecker", "Unable to send as bubble: " + str + " null intent");
            return false;
        }
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(packageManager, 0);
        if (activityInfoResolveActivityInfo == null) {
            Log.w("BubbleResizeChecker", "Unable to send as bubble: " + str + " couldn't find activity info for intent: " + intent);
            return false;
        }
        if (ActivityInfo.isResizeableMode(activityInfoResolveActivityInfo.resizeMode)) {
            return true;
        }
        Log.w("BubbleResizeChecker", "Unable to send as bubble: " + str + " activity is not resizable for intent: " + intent);
        return false;
    }
}
