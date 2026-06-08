package com.android.systemui.unfold.system;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.systemui.unfold.updates.FoldProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceStateManagerFoldProvider implements FoldProvider {
    public ConcurrentHashMap callbacks;
    public Context context;
    public DeviceStateManager deviceStateManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FoldStateListener extends DeviceStateManager.FoldStateListener {

        /* JADX INFO: renamed from: com.android.systemui.unfold.system.DeviceStateManagerFoldProvider$FoldStateListener$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Consumer {
            public /* synthetic */ FoldProvider.FoldCallback $listener;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                FoldProvider.FoldCallback foldCallback = this.$listener;
                bool.getClass();
                foldCallback.onFoldUpdated(bool.booleanValue());
            }
        }
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider
    public final void registerCallback(FoldProvider.FoldCallback foldCallback, Executor executor) {
        Context context = this.context;
        FoldStateListener.AnonymousClass1 anonymousClass1 = new FoldStateListener.AnonymousClass1();
        anonymousClass1.$listener = foldCallback;
        VarHandle.storeStoreFence();
        FoldStateListener foldStateListener = new FoldStateListener(context, anonymousClass1);
        this.deviceStateManager.registerCallback(executor, foldStateListener);
        this.callbacks.put(foldCallback, foldStateListener);
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider
    public final void unregisterCallback(FoldProvider.FoldCallback foldCallback) {
        DeviceStateManager.DeviceStateCallback deviceStateCallback = (DeviceStateManager.DeviceStateCallback) this.callbacks.remove(foldCallback);
        if (deviceStateCallback != null) {
            this.deviceStateManager.unregisterCallback(deviceStateCallback);
        }
    }
}
