package com.android.wm.shell.common;

import android.os.RemoteException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayChangeController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DisplayChangeController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayChangeController displayChangeController = this.f$0;
        try {
            displayChangeController.mWmService.setDisplayChangeWindowController(displayChangeController.mControllerImpl);
        } catch (RemoteException unused) {
            throw new RuntimeException("Unable to register rotation controller");
        }
    }
}
