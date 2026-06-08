package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.dump.DumpManager;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationRoundnessManager_Factory implements Provider {
    public static NotificationRoundnessManager newInstance(DumpManager dumpManager) {
        NotificationRoundnessManager notificationRoundnessManager = new NotificationRoundnessManager();
        dumpManager.registerDumpable("NotificationRoundnessManager", notificationRoundnessManager);
        notificationRoundnessManager.mCurrentRoundables = new ArrayList();
        VarHandle.storeStoreFence();
        return notificationRoundnessManager;
    }
}
