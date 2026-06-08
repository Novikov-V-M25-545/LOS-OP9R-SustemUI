package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.util.AttributeSet;
import android.view.View;
import com.android.internal.widget.NotificationRowIconView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowIconViewInflaterFactory implements NotifRemoteViewsFactory {
    public AppIconProvider appIconProvider;
    public NotificationIconStyleProvider iconStyleProvider;

    @Override // com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory
    public final View instantiate(ExpandableNotificationRow expandableNotificationRow, int i, String str, Context context, AttributeSet attributeSet) {
        NotificationRowIconView.NotificationIconProvider notificationRowIconViewInflaterFactory$createIconProvider$1;
        if (!Intrinsics.areEqual(str, NotificationRowIconView.class.getName())) {
            return null;
        }
        NotificationRowIconView notificationRowIconView = new NotificationRowIconView(context, attributeSet);
        StatusBarNotification sbn = expandableNotificationRow.mEntryAdapter.getSbn();
        if (sbn == null) {
            notificationRowIconViewInflaterFactory$createIconProvider$1 = new NotificationRowIconViewInflaterFactory$createIconProvider$1();
        } else {
            NotificationRowIconViewInflaterFactory$createIconProvider$2 notificationRowIconViewInflaterFactory$createIconProvider$2 = new NotificationRowIconViewInflaterFactory$createIconProvider$2();
            notificationRowIconViewInflaterFactory$createIconProvider$2.this$0 = this;
            notificationRowIconViewInflaterFactory$createIconProvider$2.$sbn = sbn;
            notificationRowIconViewInflaterFactory$createIconProvider$2.$context = context;
            notificationRowIconViewInflaterFactory$createIconProvider$2.$row = expandableNotificationRow;
            VarHandle.storeStoreFence();
            notificationRowIconViewInflaterFactory$createIconProvider$1 = notificationRowIconViewInflaterFactory$createIconProvider$2;
        }
        notificationRowIconView.setIconProvider(notificationRowIconViewInflaterFactory$createIconProvider$1);
        return notificationRowIconView;
    }
}
