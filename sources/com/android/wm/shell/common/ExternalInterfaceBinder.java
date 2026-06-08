package com.android.wm.shell.common;

import android.os.IBinder;
import android.util.Slog;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ExternalInterfaceBinder {
    static void executeRemoteCallWithTaskPermission(RemoteCallable remoteCallable, String str, Consumer consumer, boolean z) {
        if (remoteCallable == null) {
            return;
        }
        remoteCallable.getContext().enforceCallingPermission("android.permission.MANAGE_ACTIVITY_TASKS", str);
        if (!z) {
            ShellExecutor remoteCallExecutor = remoteCallable.getRemoteCallExecutor();
            ExternalInterfaceBinder$$ExternalSyntheticLambda0 externalInterfaceBinder$$ExternalSyntheticLambda0 = new ExternalInterfaceBinder$$ExternalSyntheticLambda0(1);
            externalInterfaceBinder$$ExternalSyntheticLambda0.f$0 = consumer;
            externalInterfaceBinder$$ExternalSyntheticLambda0.f$1 = remoteCallable;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) remoteCallExecutor).execute(externalInterfaceBinder$$ExternalSyntheticLambda0);
            return;
        }
        try {
            ShellExecutor remoteCallExecutor2 = remoteCallable.getRemoteCallExecutor();
            ExternalInterfaceBinder$$ExternalSyntheticLambda0 externalInterfaceBinder$$ExternalSyntheticLambda02 = new ExternalInterfaceBinder$$ExternalSyntheticLambda0(0);
            externalInterfaceBinder$$ExternalSyntheticLambda02.f$0 = consumer;
            externalInterfaceBinder$$ExternalSyntheticLambda02.f$1 = remoteCallable;
            VarHandle.storeStoreFence();
            remoteCallExecutor2.executeBlocking(externalInterfaceBinder$$ExternalSyntheticLambda02);
        } catch (InterruptedException e) {
            Slog.e("ExternalInterfaceBinder", "Remote call failed", e);
        }
    }

    IBinder asBinder();

    void invalidate();
}
