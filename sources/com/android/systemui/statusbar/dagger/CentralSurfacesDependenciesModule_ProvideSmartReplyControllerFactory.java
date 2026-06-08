package com.android.systemui.statusbar.dagger;

import android.util.ArraySet;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CentralSurfacesDependenciesModule_ProvideSmartReplyControllerFactory implements Provider {
    public static SmartReplyController provideSmartReplyController(DumpManager dumpManager, NotificationVisibilityProvider notificationVisibilityProvider, IStatusBarService iStatusBarService, NotificationClickNotifier notificationClickNotifier) {
        SmartReplyController smartReplyController = new SmartReplyController();
        smartReplyController.mSendingKeys = new ArraySet();
        smartReplyController.mBarService = iStatusBarService;
        smartReplyController.mVisibilityProvider = notificationVisibilityProvider;
        smartReplyController.mClickNotifier = notificationClickNotifier;
        dumpManager.registerDumpable(smartReplyController);
        VarHandle.storeStoreFence();
        return smartReplyController;
    }
}
