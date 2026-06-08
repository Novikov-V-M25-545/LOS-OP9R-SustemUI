package com.android.systemui.statusbar.phone;

import android.os.RemoteException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
        statusBarNotificationActivityStarter.getClass();
        try {
            statusBarNotificationActivityStarter.mDreamManager.awaken();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
