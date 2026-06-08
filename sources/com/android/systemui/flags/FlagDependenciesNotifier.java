package com.android.systemui.flags;

import android.app.NotificationManager;
import android.content.Context;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlagDependenciesNotifier {
    public final Context context;
    public final NotificationManager notifManager;

    public FlagDependenciesNotifier(Context context, NotificationManager notificationManager) {
        this.context = context;
        this.notifManager = notificationManager;
    }
}
