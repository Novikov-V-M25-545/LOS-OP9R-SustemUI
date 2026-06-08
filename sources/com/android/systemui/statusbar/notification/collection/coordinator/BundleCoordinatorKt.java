package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.UserHandle;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.data.model.AppData;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BundleCoordinatorKt {
    public static final AppData access$toAppData(NotificationEntry notificationEntry) {
        String packageName = notificationEntry.mSbn.getPackageName();
        UserHandle userHandleOf = UserHandle.of(notificationEntry.mSbn.getNormalizedUserId());
        long jLongValue = ((Number) notificationEntry.timeAddedToBundle.second).longValue();
        AppData appData = new AppData();
        appData.packageName = packageName;
        appData.user = userHandleOf;
        appData.timeAddedToBundle = jLongValue;
        VarHandle.storeStoreFence();
        return appData;
    }
}
