package com.android.systemui.controls.controller;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsControllerImpl$restoreFinishedReceiver$1$onReceive$1 implements Runnable {
    public /* synthetic */ ControlsControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Log.d("ControlsControllerImpl", "Restore finished, storing auxiliary favorites");
        this.this$0.auxiliaryPersistenceWrapper.initialize();
        ControlsControllerImpl controlsControllerImpl = this.this$0;
        controlsControllerImpl.persistenceWrapper.storeFavorites(controlsControllerImpl.auxiliaryPersistenceWrapper.favorites);
        this.this$0.resetFavorites();
    }
}
