package com.android.systemui;

import android.util.Log;
import com.android.systemui.shade.ShadeViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        LauncherProxyService launcherProxyService = this.f$0;
        switch (i) {
            case 0:
                launcherProxyService.internalConnectToCurrentUser("runnable: startConnectionToCurrentUser");
                break;
            case 1:
                launcherProxyService.getClass();
                Log.w("LauncherProxyService", "Binder supposed established connection but actual connection to service timed out, trying again");
                launcherProxyService.retryConnectionWithBackoff();
                break;
            case 2:
                launcherProxyService.getClass();
                Log.w("LauncherProxyService", "Timed out waiting for previous service to clean up, binding to new one");
                launcherProxyService.mIsPrevServiceCleanedUp = true;
                launcherProxyService.maybeBindService();
                break;
            default:
                launcherProxyService.mInputFocusTransferStarted = false;
                ((ShadeViewController) launcherProxyService.mShadeViewControllerLazy.get()).cancelInputFocusTransfer();
                break;
        }
    }
}
