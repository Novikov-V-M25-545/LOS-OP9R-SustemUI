package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcast$1$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ LocalBluetoothLeBroadcast.AnonymousClass1 f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.f$0.this$0;
        localBluetoothLeBroadcast.registerServiceCallBack((Executor) obj2, (BluetoothLeBroadcast.Callback) obj);
    }
}
