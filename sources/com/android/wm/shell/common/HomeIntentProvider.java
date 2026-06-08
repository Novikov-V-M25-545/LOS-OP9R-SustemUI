package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeIntentProvider {
    public Context context;

    public final void addLaunchHomePendingIntent(WindowContainerTransaction windowContainerTransaction, int i, Integer num) {
        if (i == -1) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "HomeIntentProvider: attempted to add launch home intent for invalid display", new Object[0]);
            return;
        }
        UserHandle userHandleOf = UserHandle.of(num != null ? num.intValue() : ActivityManager.getCurrentUser());
        Intent intent = new Intent("android.intent.action.MAIN");
        if (i != 0) {
            intent.addCategory("android.intent.category.SECONDARY_HOME");
        } else {
            intent.addCategory("android.intent.category.HOME");
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(1);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        if (DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) {
            activityOptionsMakeBasic.setLaunchDisplayId(i);
        }
        windowContainerTransaction.sendPendingIntent(PendingIntent.getActivityAsUser(this.context, 0, intent, 67108864, null, userHandleOf), intent, activityOptionsMakeBasic.toBundle());
    }
}
