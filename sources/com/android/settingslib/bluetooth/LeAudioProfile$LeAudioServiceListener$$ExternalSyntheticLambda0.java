package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeAudio;
import android.util.Log;
import com.android.settingslib.bluetooth.LeAudioProfile;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LeAudioProfile$LeAudioServiceListener$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ LeAudioProfile.LeAudioServiceListener f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        BluetoothLeAudio.Callback callback = (BluetoothLeAudio.Callback) obj;
        Executor executor = (Executor) obj2;
        LeAudioProfile leAudioProfile = this.f$0.this$0;
        BluetoothLeAudio bluetoothLeAudio = leAudioProfile.mService;
        if (bluetoothLeAudio != null) {
            bluetoothLeAudio.registerCallback(executor, callback);
        } else {
            Log.w("LeAudioProfile", "Proxy not attached to service. Cannot register callback.");
            leAudioProfile.mCachedCallbackExecutorMap.putIfAbsent(callback, executor);
        }
    }
}
