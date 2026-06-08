package com.android.systemui.statusbar.notification.promoted;

import android.app.Notification;
import android.content.Context;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.RowImageInflaterImpl$useForContentModel$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PromotedNotificationContentExtractor {
    PromotedNotificationContentModels extractContent(NotificationEntry notificationEntry, Notification.Builder builder, int i, RowImageInflaterImpl$useForContentModel$1 rowImageInflaterImpl$useForContentModel$1, Context context, Context context2);
}
