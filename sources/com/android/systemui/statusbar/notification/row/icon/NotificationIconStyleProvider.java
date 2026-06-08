package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import java.util.Collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface NotificationIconStyleProvider {
    void purgeCache(Collection collection);

    boolean shouldShowAppIcon(Context context, StatusBarNotification statusBarNotification);
}
