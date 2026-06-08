package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.graphics.drawable.Icon;
import com.android.systemui.statusbar.notification.icon.domain.interactor.ActiveNotificationIconModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationIconsViewDataKt {
    public static final IconGroupInfo access$getGroupInfo(NotificationIconInfo notificationIconInfo) {
        Icon icon = notificationIconInfo.sourceIcon;
        String str = notificationIconInfo.groupKey;
        IconGroupInfo iconGroupInfo = new IconGroupInfo();
        iconGroupInfo.sourceIcon = icon;
        iconGroupInfo.groupKey = str;
        VarHandle.storeStoreFence();
        return iconGroupInfo;
    }

    public static final NotificationIconInfo toIconInfo(ActiveNotificationIconModel activeNotificationIconModel, Icon icon) {
        if (icon == null) {
            return null;
        }
        String str = activeNotificationIconModel.notifKey;
        String str2 = activeNotificationIconModel.groupKey;
        NotificationIconInfo notificationIconInfo = new NotificationIconInfo();
        notificationIconInfo.sourceIcon = icon;
        notificationIconInfo.notifKey = str;
        notificationIconInfo.groupKey = str2;
        VarHandle.storeStoreFence();
        return notificationIconInfo;
    }
}
