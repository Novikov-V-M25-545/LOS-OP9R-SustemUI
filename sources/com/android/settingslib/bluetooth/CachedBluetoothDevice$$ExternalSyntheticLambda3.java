package com.android.settingslib.bluetooth;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda3 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        CachedBluetoothDevice.Callback callback = (CachedBluetoothDevice.Callback) obj;
        Objects.requireNonNull(callback);
        CachedBluetoothDevice$$ExternalSyntheticLambda8 cachedBluetoothDevice$$ExternalSyntheticLambda8 = new CachedBluetoothDevice$$ExternalSyntheticLambda8();
        cachedBluetoothDevice$$ExternalSyntheticLambda8.f$0 = callback;
        VarHandle.storeStoreFence();
        ((Executor) obj2).execute(cachedBluetoothDevice$$ExternalSyntheticLambda8);
    }
}
