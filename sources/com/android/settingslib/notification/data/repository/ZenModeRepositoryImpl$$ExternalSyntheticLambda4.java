package com.android.settingslib.notification.data.repository;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ZenModeRepositoryImpl$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenModeRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Bundle extras;
        NotificationManager.Policy policy;
        int i = this.$r8$classId;
        ZenModeRepositoryImpl zenModeRepositoryImpl = this.f$0;
        Intent intent = (Intent) obj;
        switch (i) {
            case 0:
                return Integer.valueOf(zenModeRepositoryImpl.notificationManager.getZenMode());
            default:
                return (intent == null || (extras = intent.getExtras()) == null || (policy = (NotificationManager.Policy) extras.getParcelable("android.app.extra.NOTIFICATION_POLICY", NotificationManager.Policy.class)) == null) ? zenModeRepositoryImpl.notificationManager.getConsolidatedNotificationPolicy() : policy;
        }
    }
}
