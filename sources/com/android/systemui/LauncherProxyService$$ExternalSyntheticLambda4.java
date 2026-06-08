package com.android.systemui;

import android.os.Handler;
import android.os.IBinder;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$$ExternalSyntheticLambda4 implements IBinder.DeathRecipient {
    public /* synthetic */ LauncherProxyService f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        LauncherProxyService launcherProxyService = this.f$0;
        if (launcherProxyService.mInputFocusTransferStarted) {
            Handler handler = launcherProxyService.mHandler;
            LauncherProxyService$$ExternalSyntheticLambda0 launcherProxyService$$ExternalSyntheticLambda0 = new LauncherProxyService$$ExternalSyntheticLambda0(3);
            launcherProxyService$$ExternalSyntheticLambda0.f$0 = launcherProxyService;
            VarHandle.storeStoreFence();
            handler.post(launcherProxyService$$ExternalSyntheticLambda0);
        }
        launcherProxyService.mIsPrevServiceCleanedUp = true;
        launcherProxyService.startConnectionToCurrentUser();
    }
}
