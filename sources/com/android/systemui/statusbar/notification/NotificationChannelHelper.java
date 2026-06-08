package com.android.systemui.statusbar.notification;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Slog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationChannelHelper {
    public static NotificationChannel createConversationChannelIfNeeded(Context context, INotificationManager iNotificationManager, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, NotificationChannel notificationChannel) {
        if (!NotificationChannel.SYSTEM_RESERVED_IDS.contains(notificationChannel.getId()) && TextUtils.isEmpty(notificationChannel.getConversationId())) {
            String shortcutId = statusBarNotification.getShortcutId();
            String packageName = statusBarNotification.getPackageName();
            int uid = statusBarNotification.getUid();
            if (!TextUtils.isEmpty(shortcutId) && !TextUtils.isEmpty(packageName) && ranking.getConversationShortcutInfo() != null) {
                try {
                    notificationChannel.setName(getName(ranking, statusBarNotification));
                    iNotificationManager.createConversationNotificationChannelForPackage(packageName, uid, notificationChannel, shortcutId);
                    return iNotificationManager.getConversationNotificationChannel(context.getOpPackageName(), UserHandle.getUserId(uid), packageName, notificationChannel.getId(), false, shortcutId);
                } catch (RemoteException e) {
                    Slog.e("NotificationChannelHelper", "Could not create conversation channel", e);
                }
            }
        }
        return notificationChannel;
    }

    public static CharSequence getName(NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification) {
        if (ranking.getConversationShortcutInfo().getLabel() != null) {
            return ranking.getConversationShortcutInfo().getLabel().toString();
        }
        Bundle bundle = statusBarNotification.getNotification().extras;
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = bundle.getCharSequence("android.title");
        }
        return TextUtils.isEmpty(charSequence) ? "fallback" : charSequence;
    }
}
