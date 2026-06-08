package com.android.systemui.shade;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.WindowManagerGlobal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WindowManagerGlobal.getWindowManagerService().onNotificationShadeExpanded(this.f$0, this.f$1.booleanValue());
        } catch (RemoteException e) {
            Log.e("NotificationShadeWindowController", "Failed to call onNotificationShadeExpanded", e);
        }
    }
}
