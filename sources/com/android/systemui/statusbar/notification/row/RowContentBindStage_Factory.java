package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RowContentBindStage_Factory implements Provider {
    public static RowContentBindStage newInstance(NotificationRowContentBinder notificationRowContentBinder, NotifInflationErrorManager notifInflationErrorManager, RowContentBindStageLogger rowContentBindStageLogger) {
        RowContentBindStage rowContentBindStage = new RowContentBindStage();
        rowContentBindStage.mContentParams = new ArrayMap();
        rowContentBindStage.mBinder = notificationRowContentBinder;
        rowContentBindStage.mNotifInflationErrorManager = notifInflationErrorManager;
        rowContentBindStage.mLogger = rowContentBindStageLogger;
        VarHandle.storeStoreFence();
        return rowContentBindStage;
    }
}
