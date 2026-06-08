package com.android.systemui.statusbar.notification.icon;

import android.content.Context;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconBuilder {
    public Context context;

    public static StatusBarIconView createIconView(NotificationEntry notificationEntry, Context context) {
        return new StatusBarIconView(context, AbstractResolvableFuture$$ExternalSyntheticOutline0.m(notificationEntry.mSbn.getPackageName(), "/0x", Integer.toHexString(notificationEntry.mSbn.getId())), notificationEntry.mSbn, false);
    }

    public static StatusBarIconView createIconView(Context context, BundleEntry bundleEntry) {
        StatusBarIconView statusBarIconView = new StatusBarIconView(context, bundleEntry.key, null, false);
        statusBarIconView.mBundleEntry = bundleEntry;
        return statusBarIconView;
    }
}
