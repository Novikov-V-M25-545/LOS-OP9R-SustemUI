package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import com.android.internal.widget.NotificationRowIconView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowIconViewInflaterFactory$createIconProvider$2 implements NotificationRowIconView.NotificationIconProvider {
    public /* synthetic */ Context $context;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ StatusBarNotification $sbn;
    public /* synthetic */ NotificationRowIconViewInflaterFactory this$0;

    public final Drawable getAppIcon() {
        return this.this$0.appIconProvider.getOrFetchAppIcon(this.$context.getUser(), this.$sbn.getPackageName(), "LEGACY");
    }

    public final boolean shouldShowAppIcon() {
        boolean zShouldShowAppIcon = this.this$0.iconStyleProvider.shouldShowAppIcon(this.$context, this.$sbn);
        this.$row.mIsShowingAppIcon = zShouldShowAppIcon;
        return zShouldShowAppIcon;
    }
}
