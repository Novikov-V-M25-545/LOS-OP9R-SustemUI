package com.android.systemui.statusbar.notification.row;

import android.content.Intent;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMenuRow$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationMenuRow f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationMenuRow notificationMenuRow = this.f$0;
        notificationMenuRow.mParent.mGuts.resetFalsingCheck();
        ExpandableNotificationRow expandableNotificationRow = notificationMenuRow.mParent;
        ((StatusBarNotificationActivityStarter) notificationMenuRow.mNotificationActivityStarter).startNotificationGutsIntent(new Intent("android.settings.NOTIFICATION_BUNDLES"), 0, expandableNotificationRow);
        return Unit.INSTANCE;
    }
}
