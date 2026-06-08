package com.android.systemui.statusbar.phone;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AutoHideControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AutoHideControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AutoHideControllerImpl autoHideControllerImpl = this.f$0;
        switch (i) {
            case 0:
                if (autoHideControllerImpl.isAnyTransientBarShown()) {
                    try {
                        autoHideControllerImpl.mWindowManagerService.hideTransientBars(autoHideControllerImpl.mDisplayId);
                    } catch (RemoteException unused) {
                        Log.w("AutoHideController", "Cannot get WindowManager");
                        return;
                    }
                }
                break;
            case 1:
                autoHideControllerImpl.mStatusBar.synchronizeState();
                break;
            default:
                autoHideControllerImpl.mNavigationBar.synchronizeState();
                break;
        }
    }
}
