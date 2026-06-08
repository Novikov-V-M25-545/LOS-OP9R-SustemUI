package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.service.notification.StatusBarNotification;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconStyleProviderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ StatusBarNotification f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ NotificationIconStyleProviderImpl f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarNotification statusBarNotification = this.f$0;
        Context context = this.f$1;
        NotificationIconStyleProviderImpl notificationIconStyleProviderImpl = this.f$2;
        Context packageContext = statusBarNotification.getPackageContext(context);
        packageContext.getClass();
        notificationIconStyleProviderImpl.getClass();
        ApplicationInfo applicationInfo = packageContext.getApplicationInfo();
        boolean z = false;
        if (applicationInfo != null && (applicationInfo.flags & 1) != 0 && packageContext.getPackageManager().getLaunchIntentForPackage(applicationInfo.packageName, true) == null) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }
}
