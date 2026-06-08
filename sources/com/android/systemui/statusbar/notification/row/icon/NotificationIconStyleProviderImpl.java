package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import com.android.systemui.statusbar.notification.collection.NotifCollectionCache$$ExternalSyntheticLambda0;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconStyleProviderImpl implements NotificationIconStyleProvider, Dumpable {
    public final NotifCollectionCache cache;

    public NotificationIconStyleProviderImpl(DumpManager dumpManager, SystemClock systemClock) {
        dumpManager.registerNormalDumpable("NotificationIconStyleProviderImpl", this);
        this.cache = new NotifCollectionCache(systemClock);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.println("cache information:");
        printWriterAsIndenting.increaseIndent();
        try {
            this.cache.dump(printWriterAsIndenting, strArr);
        } finally {
            printWriterAsIndenting.decreaseIndent();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider
    public final void purgeCache(Collection collection) {
        NotifCollectionCache notifCollectionCache = this.cache;
        notifCollectionCache.getClass();
        NotifCollectionCache$$ExternalSyntheticLambda0 notifCollectionCache$$ExternalSyntheticLambda0 = new NotifCollectionCache$$ExternalSyntheticLambda0();
        notifCollectionCache$$ExternalSyntheticLambda0.f$0 = collection;
        VarHandle.storeStoreFence();
        notifCollectionCache.purgeUnless(notifCollectionCache$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider
    public final boolean shouldShowAppIcon(Context context, StatusBarNotification statusBarNotification) {
        if (statusBarNotification.getNotification().extras.getBoolean("android.app.preferSmallIcon")) {
            return false;
        }
        String packageName = statusBarNotification.getPackageName();
        NotificationIconStyleProviderImpl$$ExternalSyntheticLambda0 notificationIconStyleProviderImpl$$ExternalSyntheticLambda0 = new NotificationIconStyleProviderImpl$$ExternalSyntheticLambda0();
        notificationIconStyleProviderImpl$$ExternalSyntheticLambda0.f$0 = statusBarNotification;
        notificationIconStyleProviderImpl$$ExternalSyntheticLambda0.f$1 = context;
        notificationIconStyleProviderImpl$$ExternalSyntheticLambda0.f$2 = this;
        VarHandle.storeStoreFence();
        return ((Boolean) this.cache.getOrFetch(packageName, notificationIconStyleProviderImpl$$ExternalSyntheticLambda0)).booleanValue();
    }
}
