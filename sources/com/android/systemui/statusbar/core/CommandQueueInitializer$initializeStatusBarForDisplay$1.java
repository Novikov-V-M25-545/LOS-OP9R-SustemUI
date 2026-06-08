package com.android.systemui.statusbar.core;

import android.os.Binder;
import android.os.RemoteException;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommandQueueInitializer$initializeStatusBarForDisplay$1 implements Runnable {
    public /* synthetic */ int $disabledFlags1;
    public /* synthetic */ int $disabledFlags2;
    public /* synthetic */ int $displayId;
    public /* synthetic */ CommandQueueInitializer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.commandQueue.disable(this.$displayId, this.$disabledFlags1, this.$disabledFlags2, false);
        try {
            Binder binder = new Binder();
            CommandQueueInitializer commandQueueInitializer = this.this$0;
            commandQueueInitializer.barService.disable(LineageHardwareManager.FEATURE_ANTI_FLICKER, binder, commandQueueInitializer.context.getPackageName());
            CommandQueueInitializer commandQueueInitializer2 = this.this$0;
            commandQueueInitializer2.barService.disable(0, binder, commandQueueInitializer2.context.getPackageName());
        } catch (RemoteException e) {
            e.rethrowFromSystemServer().getClass();
        }
    }
}
