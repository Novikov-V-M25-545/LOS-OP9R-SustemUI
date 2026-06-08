package com.android.wm.shell.dagger;

import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.SyncTransactionQueue;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideLaunchAdjacentControllerFactory implements Provider {
    public static LaunchAdjacentController provideLaunchAdjacentController(SyncTransactionQueue syncTransactionQueue) {
        LaunchAdjacentController launchAdjacentController = new LaunchAdjacentController();
        launchAdjacentController.syncQueue = syncTransactionQueue;
        launchAdjacentController.launchAdjacentEnabled = true;
        VarHandle.storeStoreFence();
        return launchAdjacentController;
    }
}
